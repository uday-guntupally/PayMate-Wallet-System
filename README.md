PayMate - Java Console-Based Digital Wallet Application

Overview

PayMate is a Java console-based digital wallet application developed using Object-Oriented Programming (OOP) principles. The application provides a secure platform for users to register, manage their wallet, transfer money, view transaction history, and book movie tickets and hotel rooms through a command-line interface.

⸻

Features

* User Registration and Login
* OTP-Based Email Verification
* Digital Wallet Management
* Add Money to Wallet
* Money Transfer Between Users
* Transaction History
* Movie Ticket Booking
* Hotel Room Booking
* User Profile Management
* Exception Handling and Input Validation
* Modular Object-Oriented Design

⸻

Technologies Used

* Java
* Object-Oriented Programming (OOP)
* File Handling
* Jakarta Mail API
* IntelliJ IDEA
* Git & GitHub

⸻

Project Structure

PayMate
│
├── src/
│   └── p1/
│       ├── WalletMenu.java
│       ├── Wallet.java
│       ├── Registration.java
│       ├── Login.java
│       ├── Sendotp.java
│       ├── MoneyTransfer.java
│       ├── Transaction.java
│       ├── MovieBooking.java
│       ├── HotelBooking.java
│       ├── Profile.java
│       └── ...
│
├── README.md
├── requirements.txt
└── .gitignore

⸻

Installation

Clone the Repository

git clone https://github.com/uday-guntupally/PayMate-Wallet-System.git

Open the Project

Open the project using IntelliJ IDEA or Eclipse.

Configure Dependencies

* Install Java JDK 8 or later.
* Add the Jakarta Mail API library to the project.

Run the Application

Compile and run the main Java class to start the application.

⸻

Email Configuration

The OTP verification feature uses the Jakarta Mail API to send verification emails.

For security reasons, the sender email address and App Password have been removed from the Sendotp.java file before publishing this project.

To enable OTP functionality:

1. Replace the placeholder email address with your own email.
2. Generate an App Password for your email account.
3. Replace the placeholder App Password in Sendotp.java.
4. Build and run the project.

Security Note: Never upload your personal email credentials or App Password to GitHub. Keep them private.

⸻

Future Enhancements

* Graphical User Interface (GUI)
* MySQL Database Integration
* QR Code Payments
* UPI Payment Support
* Online Payment Gateway Integration
* Admin Dashboard
* Transaction Analytics
* Mobile Application Version

⸻

Author

Uday Guntupally

GitHub: https://github.com/uday-guntupally

⸻

License

This project is developed for educational and learning purposes. Feel free to use, modify, and enhance it for personal or academic use.