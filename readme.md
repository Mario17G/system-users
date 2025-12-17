# System Users

**System Users** is a desktop application that allows full user management (CRUD operations) through a graphical user interface built with Java Swing and connected to a MySQL database.

This project highlights the importance of desktop applications, as they provide greater control over distribution and access, resulting in improved security compared to web-based systems.

---

## 🛠️ Technologies Used

- Java
- Maven
- Swing (GUI)
- MySQL
- mysql-connector-j

---

## ✨ Features

- Create new users
- Edit existing users
- Delete users
- View updated user lists in real time
- Intuitive graphical interface

---

## 📸 Demonstration

### Main Menu
![Menu](https://github.com/Mario17G/PROJECT_IMAGES/blob/main/SYSTEM-USERS/menu.png)

### Add User
![Add User](https://github.com/Mario17G/PROJECT_IMAGES/blob/main/SYSTEM-USERS/addUser.png)

### Edit User
![Edit User](https://github.com/Mario17G/PROJECT_IMAGES/blob/main/SYSTEM-USERS/editUser.png)

### Delete User
![Delete User](https://github.com/Mario17G/PROJECT_IMAGES/blob/main/SYSTEM-USERS/deleteUser.png)

### Menu After Modifications
![After Modifications](https://github.com/Mario17G/PROJECT_IMAGES/blob/main/SYSTEM-USERS/afterModifications.png)

---

## ⚙️ Installation

### 1. Database Setup

⚠️ **Important:** You must provide your own database credentials for the application to work correctly.

In the `Conexion` class located inside the `conexion` package, configure the database connection with your MySQL credentials:

```java
var baseDatos = "usuarios";
var url = "jdbc:mysql://localhost:3306/" + baseDatos;
var usuario = "your_mysql_user";
var password = "your_mysql_password"; 
```

### 2. Script SQL
```sql
CREATE DATABASE IF NOT EXISTS `usuarios`;

USE `usuarios`;

DROP TABLE IF EXISTS `usuario`;

CREATE TABLE `usuario` (
  `id_usuario` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(200) NOT NULL,
  `email` VARCHAR(254) NOT NULL,
  `telefono` VARCHAR(20) DEFAULT NULL,
  PRIMARY KEY (`id_usuario`)
);
```


