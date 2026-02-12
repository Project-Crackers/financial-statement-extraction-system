# Financial Statement Extraction and Structuring System

## 📌 Overview
Spring Boot-based backend application that extracts structured financial data from scanned PDF financial statements using OCR.

## 🚀 Features
- PDF Upload via REST API
- OCR-based text extraction
- Intelligent financial table parsing
- Dynamic period detection
- JSON output
- CSV export
- Excel (.xlsx) export

## 🛠 Tech Stack
- Java 17
- Spring Boot
- OCR Engine
- Apache POI
- OpenCSV
- Maven

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|------------|
| POST | /api/extract | Extract structured JSON |
| POST | /api/extract/csv | Download CSV |
| POST | /api/extract/excel | Download Excel |

## 🏗 Architecture
Layered architecture:
- Controller Layer
- Service Layer
- Output Layer

## 💡 Future Improvements
- Add React frontend
- Add financial ratio analysis
- Add database storage
- Deploy to cloud
