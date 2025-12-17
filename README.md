# 📚 Library Management System  
(Java Swing + JDBC + MySQL)

A **desktop-based Library Management System** built using **Java Swing**, **JDBC**, and **MySQL**.  
This project was developed as part of a **Java Developer Internship**, strictly following **OOP principles**, **DAO architecture**, and **industry-level coding standards**.

---

## 🚀 Features

### 📖 Book Management
- Add new books  
- Update book details  
- Delete books  
- Search books by **Title / Author / ISBN**  
- Track availability status (**Available / Issued**)  

### 👤 Member Management
- Add library members  
- Update member information  
- Delete members  
- Unique Member ID validation  

### 🔄 Issue & Return System
- Issue books to members  
- Return issued books  
- Automatic availability update  
- Transaction logging for every issue/return  

### 📜 Transaction Logs
- Records:
  - Book ID
  - Member ID
  - Action (Issued / Returned)
  - Date & Time
- Auto-refresh after each transaction  

### 🖥️ User Interface
- Clean & professional Swing UI  
- JTable with sorting enabled  
- Separate screens for:
  - Books
  - Members
  - Issue / Return  
- Confirmation & error popups using `JOptionPane`

---

## 🛠️ Technologies Used

- **Java 11**
- **Java Swing**
- **JDBC**
- **MySQL**
- **Eclipse IDE**

---

## 🧱 Project Architecture

This project follows a **clean DAO-based layered architecture**:
```java
src/
├── com.library.model
│ ├── Book.java
│ ├── Member.java
│ └── Transaction.java
│
├── com.library.dao
│ ├── BookDAO.java
│ ├── MemberDAO.java
│ └── TransactionDAO.java
│
├── com.library.service
│ └── IssueReturnService.java
│
├── com.library.ui
│ ├── BookUI.java
│ ├── MemberUI.java
│ └── IssueReturnUI.java
│
└── com.library.util
├── DBConnection.java
└── Constants.java
```

---

## 🗄️ Database Design

**Database Name:** `library_management`

### 📘 Books Table
```sql
CREATE TABLE books (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    author VARCHAR(100) NOT NULL,
    isbn VARCHAR(20) UNIQUE NOT NULL,
    category VARCHAR(50),
    available VARCHAR(20) DEFAULT 'Available'
);
```
### 👥 Members Table
```sql
CREATE TABLE members (
    id INT PRIMARY KEY AUTO_INCREMENT,
    member_id VARCHAR(20) UNIQUE NOT NULL,
    name VARCHAR(100) NOT NULL,
    contact VARCHAR(50)
);
```
### 🔁 Transactions Table
```sql
CREATE TABLE transactions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    book_id INT NOT NULL,
    member_id INT NOT NULL,
    action VARCHAR(20),
    timestamp DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (book_id) REFERENCES books(id),
    FOREIGN KEY (member_id) REFERENCES members(id)
);
```
# ▶️ How to Run the Project
### ✅ Prerequisites

* Java 11 or above
* MySQL Server
* Eclipse IDE
* MySQL JDBC Driver (mysql-connector-j-8.x.x.jar)
▶️ Steps

1.Clone the repository:
```bash
git clone https://github.com/<your-username>/Library-Management-System.git
```

2.Import project into Eclipse

3.Add MySQL JDBC .jar to Build Path

4.Update DB credentials in:
```bash
com.library.util.DBConnection
```
5.Run:
```bash
BookUI.java
```
### 📸 Screenshots

![**Library Management System**](docs/screenshots/Structure.png)

![**Dash Board**](docs/screenshots/DashBoard.png)

![**Manage Books**](docs/screenshots/ManageBooks.png)

![**Manage Members**](docs/screenshots/ManageMembers.png)

![**Transactions**](docs/screenshots/Transactions.png)







### 🎯 Learning Outcomes

* Hands-on experience with Java Swing GUI

* Strong understanding of JDBC & MySQL

* Clean implementation of DAO & Service layers

* Real-world Issue & Return workflow

* Input validation & exception handling

* Professional desktop application development

### 📌 Future Enhancements

* Login & role-based access

* Export reports (PDF / Excel)

* Search filters & pagination

* UI enhancement using JavaFX

### 👨‍💻 Author

* Nagur Vali
* Java Developer Intern











