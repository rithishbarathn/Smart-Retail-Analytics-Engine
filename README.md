# 🛒 Smart Retail Analytics Engine

> A comprehensive retail intelligence platform developed as part of the **Retail Hackathon: 5 Levels of Code Mastery**.

## 🚀 Overview

The Smart Retail Analytics Engine simulates real-world retail technology systems used by modern e-commerce and retail organizations.

This project progressively implements:

* 👤 Customer Profile Processing
* 💰 Dynamic Pricing Intelligence
* 📦 Inventory Reorder Management
* 🛍️ Checkout Promotion Engine
* 📊 Customer Churn Prediction

Built entirely using **Java 25** with a focus on:

* Clean Code Practices
* Business Logic Implementation
* Bitwise Operations
* Dynamic Pricing Algorithms
* Retail Analytics
* Customer Intelligence

---

# 🏗️ Project Structure

```text
jdk/
│
├── src/
│   ├── level1/
│   │   └── CustomerProfileProcessor.java
│   │
│   ├── level2/
│   │   └── DynamicPricingCalculator.java
│   │
│   ├── level3/
│   │   └── InventoryReorderAlertSystem.java
│   │
│   ├── level4/
│   │   └── CheckoutPromoEngine.java
│   │
│   └── level5/
│       └── CustomerChurnPredictor.java
│
├── test/
│
└── README.md
```

---

# 📌 Level 1 – Customer Profile Processor

### Features

✅ Customer Registration

✅ Input Validation

✅ Premium Membership Detection

✅ Discount Eligibility Engine

✅ Spend Per Visit Analytics

### Business Logic

```java
isPremium =
(totalSpent > 5000 && storeVisits > 5)
|| membershipStatus.equalsIgnoreCase("Gold");
```

---

# 📌 Level 2 – Dynamic Pricing Calculator

### Features

✅ Traffic-Based Pricing

✅ Inventory-Aware Pricing

✅ Loyalty Discounts

✅ Peak Hour Surge Pricing

### Pricing Factors

* Traffic Factor
* Inventory Factor
* Hour Factor
* Loyalty Factor

### Formula

```java
Final Price =
Base Price
× Traffic Factor
× Inventory Factor
× Hour Factor
× Loyalty Discount
```

---

# 📌 Level 3 – Inventory Reorder Alert System

### Features

✅ Reorder Detection

✅ Urgent Reorder Classification

✅ Bitwise Urgency Encoding

✅ XOR-Based Priority Shipping

### Bit Encoding

| Bit | Meaning          |
| --- | ---------------- |
| 0   | Critical Stock   |
| 1   | Seasonal Product |
| 2   | Discount Demand  |
| 3   | Long Lead Time   |

Example:

```text
0b0010
```

---

# 📌 Level 4 – Checkout Promo Engine

### Features

✅ Buy 3 Get 1 Free

✅ Bundle Discounts

✅ Flash Sale Discounts

✅ Loyalty Stacking

✅ GST Computation

### Promotions Supported

| Promotion     | Description         |
| ------------- | ------------------- |
| B3G1          | Electronics         |
| Bundle        | Clothing + Grocery  |
| Flash Sale    | 20%                 |
| Loyalty Stack | Additional Discount |

---

# 📌 Level 5 – Customer Churn Predictor

### Features

✅ Risk Scoring Engine

✅ Customer Segmentation

✅ Bitmask Encoding

✅ Retention Strategy Recommendation

### Risk Levels

| Score  | Level    |
| ------ | -------- |
| > 0.7  | Critical |
| > 0.5  | High     |
| > 0.3  | Medium   |
| <= 0.3 | Low      |

### Output Includes

* Risk Score
* Churn Probability
* Risk Mask
* Retention Budget
* Recommended Action

---

# ⚙️ Technologies Used

* Java 25 (OpenJDK Temurin)
* VS Code
* Java Compiler (javac)
* Object-Oriented Programming
* Bitwise Operations
* Business Rule Engines

---

# ▶️ How to Run

Compile:

```bash
javac -d out src\level1\CustomerProfileProcessor.java
```

Run:

```bash
java -cp out level1.CustomerProfileProcessor
```

Similarly replace the package name for Levels 2–5.

---

# 🎯 Key Concepts Demonstrated

* Variables & Data Types
* Type Conversion
* Conditional Expressions
* Ternary Operators
* Logical Operators
* Bitwise Operators
* XOR Operations
* Business Analytics
* Dynamic Pricing
* Inventory Intelligence
* Customer Retention Analytics

---

# 🌟 Future Enhancements

* Database Integration (MySQL/PostgreSQL)
* REST API using Spring Boot
* Dashboard using React
* Real-Time Analytics
* Machine Learning Churn Prediction
* Cloud Deployment

---

# 👨‍💻 Author

**N. Rithish Barath**

Computer Science Engineering

SRM Institute of Science and Technology

Aspiring Java Software Developer

---

## ⭐ Smart Retail Analytics Engine

*"Transforming Retail Data into Business Intelligence."*
