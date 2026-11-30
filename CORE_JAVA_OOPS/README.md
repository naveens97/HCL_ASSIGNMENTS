# Core Java & Object-Oriented Programming Assignments

Hey there! 👋 Welcome to my Core Java repository. 

This repository contains my solutions to 10 hands-on assignments focusing on fundamental Object-Oriented Programming (OOP) concepts in Java. Each problem simulates real-world scenarios—from payroll and banking systems to e-commerce pricing models—demonstrating practical applications of abstraction, inheritance, polymorphism, and encapsulation.

---

## 📂 Project Structure & Overview

Each directory (`question_1` to `question_10`) is an independent exercise modeling a distinct real-world domain:

| Directory | Topic / Domain | Key OOP Concepts Explored |
| :--- | :--- | :--- |
| **[`question_1`](./question_1/)** | **Employee Payroll System** | Abstract classes, inheritance (`FullTimeEmployee`, `ContractEmployee`), and dynamic salary computation. |
| **[`question_2`](./question_2/)** | **Banking & Accounts** | Account hierarchy (`SavingsAccount` with interest vs. `CurrentAccount` with overdraft limit). |
| **[`question_3`](./question_3/)** | **Payment Gateway Integration** | Polymorphic payment handlers (`CreditCardPayment`, `UpiPayment`, `WalletPayment`) with dynamic transaction fees. |
| **[`question_4`](./question_4/)** | **Vehicle Rental System** | Base vehicle model with customized daily rental calculations for cars, bikes, and trucks. |
| **[`question_5`](./question_5/)** | **Employee Appraisal & Bonus Engine** | Role-based incentives (performance rating bonus for Technical staff vs. commission for Sales). |
| **[`question_6`](./question_6/)** | **Logistics & Delivery Calculator** | Base delivery charge strategies comparing standard versus express dispatch. |
| **[`question_7`](./question_7/)** | **Role-Based Access Control (RBAC)** | Interface/polymorphism based permission checks (`Developer`, `Manager`, `Administrator`). |
| **[`question_8`](./question_8/)** | **E-Learning Course Fee & Discounts** | Course pricing hierarchies offering subject-tailored student discounts (Cloud, Data Science, Programming). |
| **[`question_9`](./question_9/)** | **Hospital Consultation & Billing** | Medical practitioner consultation charges with additional diagnostic tests based on doctor specializations. |
| **[`question_10`](./question_10/)** | **E-Commerce Product Catalog & Taxation** | Category-specific tax and discount logic for electronics, apparel, and grocery items. |

---

## 🚀 How to Run

All questions can be compiled and executed directly from the command line using standard Java tools.

### Prerequisites
- Java Development Kit (JDK 8 or higher)
- Terminal / Command Prompt / PowerShell

### Example: Running Question 1

1. **Navigate into the target folder:**
   ```bash
   cd question_1
   ```

2. **Compile all Java source files:**
   ```bash
   javac *.java
   ```

3. **Run the main class:**
   ```bash
   java Main
   ```

4. Provide the expected inputs in the console prompt when prompted.

---

## 💡 Key Takeaways

Working through these exercises helped reinforce:
- Designing modular, clean class hierarchies rather than writing monolithic procedural code.
- Applying **polymorphic dispatch** via common base classes and interfaces to keep client code (`Main`) clean and extensible.
- Writing readable, maintainable Java code with proper encapsulation of data members.

---
*Happy coding! Feel free to explore the code or raise any suggestions.*
