# Java OOP Projects

Coursework from **SKJ1073 Principles of Object-Based Programming**, Universiti Sains Islam Malaysia (2024/25, Semester 2).

| Project | What it shows | Type |
|---|---|---|
| [`expense-tracker`](expense-tracker) | Swing desktop app that records income and expenses in a table and keeps a running balance | Group project |
| [`zakat-calculator`](zakat-calculator) | Console app where each kind of zakat (fitrah, gold, income, savings, livestock, business, agriculture) implements one common type | Individual exercise |
| [`bmi-calculator`](bmi-calculator) | Swing form that works out body mass index | Individual exercise |

## Running them

You need a JDK, version 8 or newer. Building the BMI calculator with Maven needs JDK 24.

**Zakat calculator**

```bash
cd zakat-calculator
javac *.java
java ZakatCalculator
```

**Expense tracker**

Download [`expense-tracker/download/ExpenseTracker.jar`](expense-tracker/download/ExpenseTracker.jar) and double-click it, or run `java -jar ExpenseTracker.jar`. You need Java 8 or newer installed.

To build it from source:

```bash
cd expense-tracker
javac -d out src/tracker/*.java
java -cp out tracker.ExpensesIncomesGUI
```

**BMI calculator**

```bash
cd bmi-calculator
javac -d out src/main/java/com/mycompany/bmicalc/*.java
java -cp out com.mycompany.bmicalc.Interface
```

The Swing projects also open directly in NetBeans.

## Credits

The expense tracker was a group project by Ashfaq Rahman Bhuiyan, Imran Afandi bin Mohamad Alias, Muhammad Aidil bin Abdullah, Muhamad Afiq bin Mohd Azizan and Muhammad Al-Amin bin Mohd Yusdee.
