# AI-Powered Fraud Detection System

Uçtan uca AI destekli gerçek zamanlı dolandırıcılık tespiti sistemi.

## Mimari
- **AI Service:** Python (FastAPI, Scikit-learn, Random Forest).
- **Backend:** Java Spring Boot 3 (Spring Data JPA, WebClient).
- **Frontend:** HTML/CSS/JS (Vanilla, Premium Dark Theme).
- **Dataset:** Kaggle Credit Card Fraud Detection.

## Kurulum ve Çalıştırma

### 1. Python AI Servisi
```bash
# Sanal ortamı aktifleştirin
.\venv\Scripts\activate

# Servisi başlatın
uvicorn ai-service.main:app --host 0.0.0.0 --port 8000
```

### 2. Java Backend
Gereksinim: **Maven ve JDK 17+**
```bash
cd backend
mvn spring-boot:run
```

### 3. Frontend
`frontend/index.html` dosyasını tarayıcınızda açmanız yeterlidir.

## Model Performansı
- **F1-Skoru:** %86
- **Precision:** %94
- **Recall:** %80
- **Doğruluk:** %100

---
*Geliştirici: Oğuzhan Cantekin*
