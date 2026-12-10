# 🛒 Simple Point of Sale (POS) System

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Java Swing](https://img.shields.io/badge/GUI-Java%20Swing-007396?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![JDBC](https://img.shields.io/badge/Database-JDBC-blue?style=for-the-badge)

A desktop **Point of Sale (POS) System** designed for a stationery retail store, built with **Java (Swing)** and **MySQL (JDBC)**. The application automates the complete retail workflow—from browsing products and managing cart quantities to customer validation, masked card payments, order persistence, and full admin inventory/order management.

---

## ✨ Key Features

* **Automated Database Setup & Health Check:** Automatically initializes the `pos_system` MySQL database, relational tables, and default stationery catalog upon first launch, while verifying database connectivity on the welcome screen before granting access.
* **Interactive Storefront & Real-Time Cart Sync:** Displays products as dynamic cards (`ProductItemPanel`) with instant quantity controls (`+` / `-`) and real-time cart total updates via `Runnable` callbacks.
* **Smart Cart Aggregation & Thumbnail Rendering:** Uses `LinkedHashMap` (to preserve item selection order) and `HashMap` (to compute item quantities) to merge duplicate selections into single rows, paired with a custom `DefaultTableCellRenderer` to display `45×45` product thumbnails inside `JTable`.
* **Two-Step Checkout & Payment Privacy:**
  * Validates customer names and Saudi mobile numbers (`05XXXXXXXX`, 10 digits) using custom exceptions (`InvalidInputException`).
  * Supports **Cash on Delivery** and **Card Payment** (12-digit validation), masking card numbers so only the last 4 digits (`9012****`) are stored in the database.
* **Full CRUD Admin Dashboard (`AdminProductsFrame`):**
  * **Create:** Add new products with input validation and duplicate-name prevention (`isProductExists`).
  * **Read:** View all products and inspect saved orders joined with customer details (`SQL JOIN`).
  * **Update:** Modify product names, prices, and image paths with immediate storefront synchronization.
  * **Delete:** Remove products or orders with confirmation dialogs.
* **Security & Defensive Programming:** Uses `PreparedStatement` across all SQL queries to prevent SQL Injection and handles missing image assets or database interruptions gracefully without crashing.

---

## 🏗️ System Architecture & OOP Design

The project consists of **13 Java classes** structured across four decoupled layers:

| Layer | Classes | Responsibility & OOP Concepts |
| :--- | :--- | :--- |
| **Model (`OOP`)** | `Person`, `Customer`, `Product`, `Cart` | **Abstraction** (`Person`), **Inheritance** & **Constructor Overloading** (`Customer`), **Encapsulation** with setter validation (`Product`), and **Aggregation** (`Cart`). |
| **Database** | `DatabaseManager` | Manages JDBC connection lifecycle, auto-schema creation, `PreparedStatement` CRUD operations, and `SQL JOIN` queries. |
| **Validation** | `InputValidator`, `InvalidInputException` | Custom exception class and centralized input rules for customer contact info and admin product forms. |
| **GUI (`Swing`)** | `WelcomeFrame`, `MainFrame`, `ProductItemPanel`, `CartFrame`, `CheckoutFrame`, `AdminProductsFrame` | Multi-screen user interface sharing application state (`Cart` and `DatabaseManager`) via constructor reference passing. |

### 📊 UML Diagrams

* **UML Class Diagram:**
  ![Class Diagram](Diagrams/class_diagram.png)
* **Screen Navigation Flow:**
  ![Navigation Diagram](Diagrams/navigation_diagram.png)
* **Add-to-Cart Flowchart:**
  ![Add to Cart Flowchart](Diagrams/flowchart_add_to_cart.png)

---

## 🗄️ Database Schema (`pos_system`)

The system automatically generates three relational tables in MySQL:

| Table Name | Columns | Key / Relationship |
| :--- | :--- | :--- |
| **`Products_Table`** | `product_id`, `product_name`, `price`, `image_path` | `product_id` (Primary Key, Auto-Increment) |
| **`Customers_Table`** | `customer_id`, `customer_name`, `phone_number` | `customer_id` (Primary Key, Auto-Increment) |
| **`Orders_Table`** | `order_id`, `customer_id`, `total_amount`, `payment_method` | `order_id` (PK), `customer_id` (Foreign Key → `Customers_Table`, **1:N** relationship) |

---

## 📸 Screenshots

| Welcome & DB Status | Storefront (`MainFrame`) |
| :---: | :---: |
| ![Welcome Screen](screenshots/welcome.png) | ![Storefront Screen](screenshots/main_store.png) |
| **Shopping Cart (`CartFrame`)** | **Checkout & Validation (`CheckoutFrame`)** |
| ![Cart Screen](screenshots/cart.png) | ![Checkout Screen](screenshots/checkout.png) |
| **Admin: Product Management (CRUD)** | **Admin: Saved Orders (`SQL JOIN`)** |
| ![Admin Products](screenshots/admin_products.png) | ![Admin Orders](screenshots/admin_orders.png) |

---

## 🚀 Getting Started

### Prerequisites
* **Java Development Kit (JDK):** Version 8 or higher.
* **IDE:** Apache NetBeans (recommended) or IntelliJ IDEA / Eclipse.
* **Database Server:** XAMPP (with **MySQL** service running on port `3306`).
* **MySQL Connector/J:** JDBC driver included in project dependencies (`pom.xml` / Libraries).

### Installation & Setup
1. **Start MySQL Server:** Open **XAMPP Control Panel** and start the **MySQL** module.
2. **Clone the Repository:**
   ```bash
   git clone [https://github.com/YOUR_USERNAME/Simple-POS-System-Java.git](https://github.com/YOUR_USERNAME/Simple-POS-System-Java.git)


   Open in NetBeans:

Launch NetBeans → File → Open Project → select the cloned project folder.

Configure Credentials (if needed):

By default, DatabaseManager.java connects to jdbc:mysql://localhost:3306/ using user root and an empty password "". Update DB_USER and DB_PASSWORD if your local MySQL configuration differs.

Run the Application:

Run WelcomeFrame.java as the main entry point. The database, tables, and 4 default products will be created automatically on first run.

Simple-POS-System/
├── src/
│   └── com/mycompany/groupobjtest/
│       ├── WelcomeFrame.java          # Entry point & DB connection check
│       ├── MainFrame.java             # Main storefront & dynamic product grid
│       ├── ProductItemPanel.java      # Reusable product card component
│       ├── CartFrame.java             # Cart table with thumbnail renderer
│       ├── CheckoutFrame.java         # Customer validation & payment step
│       ├── AdminProductsFrame.java    # Admin dashboard (CRUD & order logs)
│       ├── DatabaseManager.java       # JDBC & MySQL operations
│       ├── InputValidator.java        # Input validation rules
│       ├── InvalidInputException.java # Custom exception class
│       ├── Person.java                # Abstract base class
│       ├── Customer.java              # Customer entity (extends Person)
│       ├── Product.java               # Product entity (encapsulated)
│       └── Cart.java                  # Shopping cart logic
├── images/                            # Product images (calculator, backpack, pens, notebook)
├── Diagrams/                          # UML Class, Navigation, and Flowchart diagrams
└── screenshots/                       # Application UI screenshots for documentation

Future Enhancements
Inventory Stock Tracking: Add a stock_quantity column to Products_Table to automatically deduct stock upon checkout and alert admins when items run low.

Order Line-Items Table: Introduce an Order_Items junction table to store individual products and quantities per order alongside the total amount.

Role-Based Authentication: Add a login screen separating Admin and Cashier permissions.

Advanced Order Search & PDF Invoices: Enable live search/filtering by order ID or phone number and export printable PDF receipts.

👨‍💻 Role & Academic Context
My Role: Project Manager & Lead — Led team coordination, system architecture planning, GUI Design & Development (Java Swing), and Core Business Logic implementation.

Course: Advanced Business Programming (MIS 412) — College of Business Administration, Taibah University.
