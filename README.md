# 📘 Expense Tracker (Java)

A simple and interactive **Java console application** to track daily expenses.  
Users can **add**, **view**, and **delete** expenses with a clean menu-driven interface.

---

## 🚀 Features

### ✔ Add Expense
- Input a description and amount.
- Stored dynamically using `ArrayList`.

### ✔ View Expenses
- Displays all expenses in a formatted table.
- Shows a running **total expense**.

### ✔ Delete Expense
- Delete any expense using its index (1-based).

### ✔ Exit Program
- Cleanly closes the application.

---

## 📂 Project Structure

```
ExpenseTracker/
├── Main.java
└── README.md
```

---

## 🛠 Requirements
- **Java JDK 8+**
- Works on Windows, macOS, and Linux
- Compile using `javac` and run with `java`

---

## ▶ How to Run

### 1️⃣ Compile the program
```bash
javac Main.java
```

### 2️⃣ Run the program
```bash
java Main
```

---

## 📄 Sample Output

```
        Expense Tracker Menu:
        1. Add Expense
        2. View Expenses
        3. Delete Expense
        4. Exit
        Enter your choice: 1

        Enter description: Rent
        Enter amount: 11000
        Expense added successfully.
----------------------------------------------------------------------
```

---

## 🧭 Usage Flow

1. Select an option from the menu  
2. Add expenses with description and amount  
3. View all expenses in a tabular format  
4. Delete items by index  
5. Exit the application anytime  

---

## 📌 Notes
- Ensures valid numeric input for expense amount.
- Prevents invalid index deletion.
- Output formatting matches sample requirements exactly.

---

## 🤝 Contributing
Pull requests are welcome!  
For major changes, please open an issue first to discuss what you'd like to modify.

---

## 📄 License
This project is open-source and available under the **MIT License**.

---

⭐ If you like this project, consider giving it a **star** on GitHub! ⭐
