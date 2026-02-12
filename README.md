# 📊 Financial Statement Extraction and Structuring System

## 🚀 Overview

This project is a **Spring Boot-based Financial Statement Extraction System** that extracts structured financial data from scanned or digital PDF financial statements using:

- OCR (Optical Character Recognition)
- Intelligent financial table parsing
- Dynamic period detection

The extracted data is converted into structured formats such as:

- ✅ JSON (API response)
- ✅ CSV export
- ✅ Excel (.xlsx) export

---

## 🎯 Problem Statement

Financial statements are usually published in PDF format.

Extracting structured financial data manually is:

- ❌ Time-consuming  
- ❌ Error-prone  
- ❌ Not scalable  

This system automates financial data extraction and structuring.

---

## 🏗️ System Architecture

PDF Upload
↓
OCR Processing (Extract Text)
↓
Financial Data Parser
↓
Period Detection Logic
↓
Structured Data Mapping
↓
Export as JSON / CSV / Excel


---

## ⚙️ Tech Stack

- Java 17
- Spring Boot
- Maven
- Apache POI (Excel generation)
- Tesseract OCR
- REST APIs
- Postman (Testing)

---

## 📂 Project Structure

src/main/java/com/example/financialextractor/
│
├── controller
│ └── ExtractionController.java
│
├── service
│ ├── OcrService.java
│ ├── FinancialParserService.java
│ ├── CsvService.java
│ └── ExcelService.java
│
├── model
│ └── FinancialRow.java
│
└── FinancialextractorApplication.java


---

## 🔍 Key Features

### 1️⃣ OCR-Based Extraction
Extracts raw text from scanned PDF files.

### 2️⃣ Intelligent Period Detection
Automatically detects financial columns like:

- Current_Q
- Previous_Q
- Same_Q_Last_Year
- Current_YTD
- Previous_YTD

### 3️⃣ Structured Financial Mapping
Maps extracted values to structured JSON format.

### 4️⃣ Export Options
- JSON API response
- CSV file download
- Excel (.xlsx) file download

---

## 🌐 API Endpoints

### Upload & Extract Data (JSON)

POST /api/extract


### Download CSV

POST /api/extract/csv


### Download Excel

POST /api/extract/excel


---

## 📌 Sample JSON Output


{
  "particular": "(a) Revenue",
  "periodValues": {
    "Current_Q": "118927",
    "Previous_Q": "111897",
    "Same_Q_Last_Year": "118300",
    "Current_YTD": "436821",
    "Previous_YTD": "431212"
  }
}


## 🧠 How It Works
 User uploads financial PDF.

 OCR extracts raw text.

 Parser identifies financial rows.

 System detects period structure dynamically.

 Data is structured into FinancialRow objects.

 Data can be exported as CSV or Excel.




## 📈 Future Improvements
 Frontend dashboard (React)

 Database storage

 Multi-company batch processing

 AI-based financial classification

Authentication & role-based access

## 👨‍💻 Author
### Gopinath N
Full Stack Developer | Java | Spring Boot | React

## 📜 License
This project is developed for internship/learning purposes.
