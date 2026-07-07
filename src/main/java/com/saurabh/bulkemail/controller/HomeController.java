package com.saurabh.bulkemail.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.saurabh.bulkemail.model.EmailResult;
import com.saurabh.bulkemail.service.CsvService;
import com.saurabh.bulkemail.service.EmailService;

@Controller
public class HomeController {

    @Autowired
    private CsvService csvService;

    @Autowired
    private EmailService emailService;

    @Value("${email.subject}")
    private String defaultSubject;

    @Value("${email.message}")
    private String defaultMessage;

    /**
     * Opens Home Page
     */
    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("subject", defaultSubject);
        model.addAttribute("message", defaultMessage);

        return "index";
    }

    /**
     * Handles Send Email Button
     */
    @PostMapping("/send")
    public String sendEmails(

            @RequestParam("csvFile") MultipartFile csvFile,
            @RequestParam("subject") String subject,
            @RequestParam("message") String message,
            Model model) {

        // Check if CSV is selected
        if (csvFile.isEmpty()) {

            model.addAttribute("error", "Please select a CSV file.");

            model.addAttribute("subject", defaultSubject);
            model.addAttribute("message", defaultMessage);

            return "index";
        }

        try {

            // Read all email addresses
            List<String> emailList = csvService.readEmails(csvFile);

            if (emailList.isEmpty()) {

                model.addAttribute("error", "No valid email addresses found in the CSV.");

                model.addAttribute("subject", defaultSubject);
                model.addAttribute("message", defaultMessage);

                return "index";
            }

            // Send Emails
            EmailResult result = emailService.sendBulkEmails(
                    emailList,
                    subject,
                    message);

            model.addAttribute("result", result);

            return "result";

        } catch (Exception e) {

            model.addAttribute("error", "Error : " + e.getMessage());

            model.addAttribute("subject", defaultSubject);
            model.addAttribute("message", defaultMessage);

            return "index";
        }

    }

}