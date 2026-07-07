# 📧 Spring Boot Bulk Email Sender

A simple and efficient **Spring Boot** web application that allows users to send personalized emails in bulk using **Gmail SMTP**. The application reads recruiter email addresses from a CSV file, attaches a resume automatically, and sends individual emails with a configurable subject and message.

---

## 🚀 Features

- 📂 Upload recruiter email list using a CSV file
- 📧 Send **individual emails** (No CC/BCC)
- 📎 Automatically attach resume (PDF)
- ✍️ Editable email subject and message
- 📨 Gmail SMTP integration
- ⏳ Configurable delay between emails to reduce spam detection
- ✅ Email validation
- 📊 Success & failure summary
- 📝 Success and failure log generation
- 🎨 Simple Bootstrap + Thymeleaf user interface

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot 3
- Spring MVC
- Spring Mail (JavaMailSender)
- Thymeleaf
- Bootstrap 5
- OpenCSV
- Maven

---

## 📂 Project Structure

```text
bulk-email-sender
│
├── src
│   ├── main
│   │
│   ├── java
│   │     └── com.saurabh.bulkemail
│   │
│   │          ├── controller
│   │          ├── service
│   │          ├── model
│   │          ├── util
│   │          └── BulkEmailSenderApplication.java
│   │
│   └── resources
│         ├── templates
│         ├── static
│         ├── resume
│         └── application.properties
│
├── logs
│
└── pom.xml
```

---

## 📋 Application Workflow

```text
Start Application
        │
        ▼
Open Home Page
        │
        ▼
Upload CSV File
(Recruiter Emails)
        │
        ▼
Edit Subject & Message
(Optional)
        │
        ▼
Click "Send Emails"
        │
        ▼
Application Reads CSV
        │
        ▼
Validate Email Addresses
        │
        ▼
Attach Resume
        │
        ▼
Send Individual Email
        │
        ▼
Wait Configured Delay
        │
        ▼
Repeat Until Complete
        │
        ▼
Display Success / Failure Summary
```

---

## 📄 Supported CSV Format

Example:

```csv
Email
hr@company.com
jobs@company.com
career@company.com
```

---

## ⚙️ Configuration

Update the following values in `application.properties` before running the project.

```properties
spring.mail.username=YOUR_GMAIL@gmail.com
spring.mail.password=YOUR_GMAIL_APP_PASSWORD

email.subject=Application for Software Engineer | Java Backend Developer | Spring Boot
```

Place your resume inside:

```text
src/main/resources/resume/
```

---

## ▶️ How to Run

### 1. Clone Repository

```bash
git clone https://github.com/YOUR_USERNAME/spring-boot-bulk-email-sender.git
```

### 2. Open in IDE

- IntelliJ IDEA
- Eclipse / STS

### 3. Configure Gmail

- Enable 2-Step Verification
- Generate a Gmail App Password
- Update `application.properties`

### 4. Place Resume

Copy your resume PDF into:

```text
src/main/resources/resume/
```

### 5. Run Application

Run:

```
BulkEmailSenderApplication.java
```

Open:

```
http://localhost:8080
```

---

## 📸 Screenshots

### Home Page

<img width="1846" height="966" alt="Screenshot 2026-07-07 124801" src="https://github.com/user-attachments/assets/ab1fda5a-a43a-46f1-9851-7b20b10b1572" />


### Result Page

<img width="1919" height="802" alt="Screenshot 2026-07-07 181438" src="https://github.com/user-attachments/assets/63693be8-d1e8-42ee-bf7e-eddf1c3a376a" />


---

## 💡 Use Case

This project is useful for:

- Job application automation
- Recruiter outreach
- Sending personalized emails
- Learning Spring Boot Mail Integration
- Learning File Upload in Spring Boot

---

## 🔮 Future Enhancements

- Excel (.xlsx) support
- HTML email templates
- Personalized emails using recruiter names
- Multiple attachments
- Email scheduling
- Email templates management
- Progress bar while sending
- Downloadable logs

---

## 👨‍💻 Author

**Saurabh Mapari**

📧 Email: saurabhmapari9922@gmail.com

🔗 LinkedIn: https://linkedin.com/in/saurabhmapari

💻 GitHub: https://github.com/Saurabh9922

---

## ⭐ If you found this project useful

Please consider giving this repository a **Star ⭐**.
