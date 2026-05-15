# ATM Interface System - Project Documentation

## Project Abstract
The ATM Interface System is a console-based Java application developed to simulate fundamental automated teller machine functionalities. Built purely using Core Java and Object-Oriented Programming (OOP) principles, the system allows users to securely log into an account, view transaction history, and perform banking operations such as cash withdrawal, deposits, and inter-account transfers. The primary goal of this project is to implement a robust, modular, and beginner-friendly codebase that emphasizes the importance of encapsulation, logical flow control, and data management using Java collections.

## Features List
1. **Secure Login System:** User authentication with ID and PIN validation, capped at a maximum of 3 failed attempts.
2. **Transaction History:** Records and timestamps every financial activity (Deposit, Withdrawal, Transfer) using `ArrayList`.
3. **Cash Withdrawal:** Prompts for withdrawal amount, verifies sufficient balance, and updates the account securely.
4. **Cash Deposit:** Validates positive input amounts and updates the account balance accordingly.
5. **Money Transfer:** Allows transferring funds to a target account number with comprehensive balance checks.
6. **Balance Inquiry:** Displays the current available balance for the authenticated user.
7. **Interactive Menu:** A continuously running console loop for easy navigation until the user explicitly chooses to quit.

## Step-by-Step Program Flow
1. **Start:** The application execution begins from the `Main` class.
2. **Initialization:** A dummy `UserAccount` object is created with pre-defined credentials (`user123` and `1234`) and an initial balance of $1000.
3. **Authentication:** The `Scanner` class captures user input for User ID and PIN. If credentials match, the user is logged in. If they fail 3 times, the system exits.
4. **Menu Prompting:** On successful login, `BankOperations` and `ATM` objects are initialized. The `start()` method inside `ATM` is invoked.
5. **Operation Selection:** A `while` loop continuously asks the user to pick an option (1-6) using a `switch` statement.
6. **Execution:** Selected methods from `BankOperations` are invoked, and the `UserAccount` state (balance, transaction list) is modified.
7. **Exit:** Choosing option 6 breaks the `while` loop, and the program terminates gracefully.

## Class Explanations
1. **`Main.java`**: The main entry point. Sets up the mock user, handles the 3-attempt login loop, and initiates the ATM menu.
2. **`UserAccount.java`**: Represents a user. Encapsulates properties like `userId`, `pin`, `balance`, and an `ArrayList` of `Transaction` objects.
3. **`Transaction.java`**: A blueprint for a single financial activity. Automatically captures the current system date and time using `LocalDateTime` when a transaction is instantiated.
4. **`BankOperations.java`**: Contains all business logic. Methods like `withdraw()`, `deposit()`, and `transfer()` check balances and record transactions securely.
5. **`ATM.java`**: The presentation layer. Captures user input using the `Scanner` class and maps it to the respective functions in `BankOperations`.

## Advantages
- **Clean Architecture:** Strict adherence to OOP principles (Separation of Concerns). Business logic is separated from UI.
- **Easy to Understand:** Uses basic Java components (`Scanner`, `ArrayList`, `switch`, `while`), making it ideal for beginners.
- **Robustness:** Handles common edge cases like negative deposit amounts, insufficient balances, and string inputs in integer menus (using `try-catch`).

## Limitations
- Data is not persistent; all data resets when the application is closed.
- Only supports a single hardcoded mock user out-of-the-box.
- Console-based; lacks a Graphical User Interface (GUI).

## Future Enhancements
- **File Handling / Database Integration:** Saving accounts and transaction histories to a `.txt`, `.csv`, or a SQL database to retain data between sessions.
- **Multi-user Support:** Using an `ArrayList<UserAccount>` or HashMap to allow multiple users to log in.
- **Change PIN Functionality:** Allowing the user to update their PIN from the main menu.

## Conclusion
This ATM Interface System serves as an excellent foundation for understanding Core Java development. It actively demonstrates how objects interact with one another, how collections manage runtime data, and how to structure a program to handle user input securely and cleanly.

---

## How to Run the Project (IntelliJ IDEA / NetBeans)

**In IntelliJ IDEA:**
1. Open IntelliJ IDEA and click **File > Open**, then select your `ATM Interface` folder.
2. Ensure the `src` folder is marked as the "Sources Root" (Right-click `src` > Mark Directory as > Sources Root).
3. Open `src/com/atm/Main.java`.
4. Click the green "Play" button next to `public static void main` to run the project. The console will appear at the bottom.

**In NetBeans:**
1. Click **File > New Project > Java with Ant > Java Application**.
2. Name the project `ATMInterface` and uncheck "Create Main Class".
3. Copy the `com` folder from this project and paste it into the `src` folder of your new NetBeans project.
4. Right-click `Main.java` inside the `com.atm` package and select **Run File**.

---

## Sample Output

```text
===================================
  Welcome to the ATM System  
===================================
Enter User ID: user123
Enter PIN: 1234

Login successful! Welcome, user123.

--- ATM Main Menu ---
1. Transaction History
2. Withdraw
3. Deposit
4. Transfer
5. Check Balance
6. Quit
Choose an option: 5
Current Balance: $1000.0

--- ATM Main Menu ---
Choose an option: 2
Enter amount to withdraw: $200
Successfully withdrawn: $200.0
Current Balance: $800.0

--- ATM Main Menu ---
Choose an option: 4
Enter receiver account number: 987654321
Enter amount to transfer: $100
Successfully transferred $100.0 to account 987654321
Current Balance: $700.0

--- ATM Main Menu ---
Choose an option: 1

--- Transaction History ---
[2023-10-24 15:30:12] Withdrawal: $200.0
[2023-10-24 15:30:45] Transfer to Account 987654321: $100.0
---------------------------

--- ATM Main Menu ---
Choose an option: 6
Thank you for using the ATM System. Have a great day!
```

---

## Viva Questions & Answers

**Q1: What are the OOP concepts used in this project?**
**A1:** The main concepts used are **Encapsulation** (variables are private in `UserAccount` and accessed via getters/setters) and **Abstraction** (the `ATM` class hides the complex logic of `BankOperations` from the main loop). We also used objects and classes to model real-world entities.

**Q2: How did you implement the Transaction History?**
**A2:** I used an `ArrayList` of `Transaction` objects. Every time a deposit, withdrawal, or transfer is made, a new `Transaction` object is instantiated (which records the current timestamp) and is added to the `ArrayList` inside the user's account.

**Q3: How are invalid inputs handled?**
**A3:** Edge cases like trying to deposit a negative amount or withdrawing more money than the current balance are prevented using conditional statements (`if-else`). Also, non-integer inputs on the menu are caught using `try-catch` blocks for `NumberFormatException`.

**Q4: Why did you separate `BankOperations` from `ATM` and `UserAccount`?**
**A4:** To follow the "Single Responsibility Principle". `UserAccount` just holds data. `BankOperations` handles the mathematical logic of banking. `ATM` handles user interaction (printing menus and scanning inputs). This makes the code modular and easier to maintain.

**Q5: What happens if I enter the wrong PIN 3 times?**
**A5:** The system uses a loop to track failed attempts. If `attempts >= 3`, the loop breaks, a "maximum attempts exceeded" message is displayed, and the program terminates without ever showing the ATM menu.

---

## Resume-Ready Project Description

**ATM Interface System | Core Java Console Application**
* **Technologies:** Core Java, Object-Oriented Programming (OOP), ArrayList, Scanner, LocalDateTime.
* Designed and developed a secure, menu-driven ATM simulator applying strict OOP principles like Encapsulation and Separation of Concerns.
* Implemented a 3-attempt authentication layer to validate user credentials securely.
* Engineered a dynamic transaction history ledger using Java `ArrayList` to record and timestamp deposits, withdrawals, and inter-account transfers.
* Handled runtime edge-cases utilizing `try-catch` blocks and input validation, ensuring a crash-proof user experience.
* Segmented code into highly cohesive classes (`UserAccount`, `BankOperations`, `ATM`), significantly enhancing code readability and maintainability.
