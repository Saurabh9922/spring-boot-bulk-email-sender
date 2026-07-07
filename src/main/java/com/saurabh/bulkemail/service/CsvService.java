package com.saurabh.bulkemail.service;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import com.saurabh.bulkemail.util.EmailValidator;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
public class CsvService {

    // Byte-order-mark that Excel sometimes prepends to UTF-8 CSV exports.
    // If not stripped, it silently attaches itself to the first header
    // name (e.g. "\uFEFFEmail"), which breaks the "email" column match.
    private static final String BOM = "\uFEFF";

    /**
     * Reads and returns the list of valid, de-duplicated email addresses
     * found in the uploaded CSV. Supports both:
     *   Format 1: Email
     *   Format 2: Name,Company,Email
     * by auto-detecting whichever column is named "email" (case-insensitive).
     *
     * Throws RuntimeException with a clear message on real parsing problems
     * (e.g. missing "email" column) instead of silently swallowing them.
     */
    public List<String> readEmails(MultipartFile csvFile) {

        List<String> emailList = new ArrayList<>();

        try (CSVReader csvReader = new CSVReader(
                new InputStreamReader(csvFile.getInputStream(), StandardCharsets.UTF_8))) {

            // Read header row
            String[] header = csvReader.readNext();

            if (header == null || header.length == 0) {
                throw new RuntimeException("The CSV file appears to be empty.");
            }

            int emailColumnIndex = -1;

            for (int i = 0; i < header.length; i++) {

                String columnName = header[i] == null ? "" : header[i].trim();

                // Strip a leading BOM character that may be glued onto
                // the very first header cell.
                if (columnName.startsWith(BOM)) {
                    columnName = columnName.substring(1);
                }

                if (columnName.equalsIgnoreCase("email")) {
                    emailColumnIndex = i;
                    break;
                }
            }

            if (emailColumnIndex == -1) {
                throw new RuntimeException(
                        "Could not find an \"Email\" column in the CSV. " +
                        "Please make sure one of the columns is named \"Email\".");
            }

            // Read remaining rows
            String[] row;
            while ((row = csvReader.readNext()) != null) {

                // Ignore blank rows (opencsv returns a single empty-string
                // element for a genuinely blank line).
                if (row.length == 0 || (row.length == 1 && row[0].trim().isEmpty())) {
                    continue;
                }

                if (row.length <= emailColumnIndex) {
                    continue;
                }

                String email = row[emailColumnIndex] == null ? "" : row[emailColumnIndex].trim();

                if (EmailValidator.isValidEmail(email)) {
                    emailList.add(email);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Could not read the uploaded CSV file: " + e.getMessage(), e);
        } catch (CsvValidationException e) {
            throw new RuntimeException("The CSV file is malformed: " + e.getMessage(), e);
        }

        // Remove duplicates while preserving the original order.
        Set<String> uniqueEmails = new LinkedHashSet<>(emailList);

        return new ArrayList<>(uniqueEmails);
    }
}
