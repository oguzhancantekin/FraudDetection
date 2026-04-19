from fastapi import FastAPI, HTTPException
from pydantic import BaseModel
import joblib
import numpy as np
import os

app = FastAPI(title="AI Fraud Detection Service")

# Load model and scaler
MODEL_PATH = "models/fraud_model.pkl"
SCALER_PATH = "models/scaler.pkl"

model = None
scaler = None

if os.path.exists(MODEL_PATH) and os.path.exists(SCALER_PATH):
    model = joblib.load(MODEL_PATH)
    scaler = joblib.load(SCALER_PATH)
else:
    print("Warning: Model or scaler files not found. Run trainer.py first.")

class TransactionData(BaseModel):
    # Features V1-V28
    v_features: list[float]
    amount: float

@app.get("/health")
def health():
    return {"status": "ok", "model_loaded": model is not None}

@app.post("/predict")
def predict(data: TransactionData):
    if model is None or scaler is None:
        raise HTTPException(status_code=503, detail="Model not loaded")
    
    # Preprocess amount
    amount_scaled = scaler.transform([[data.amount]])[0][0]
    
    # Combine V features and scaled amount
    features = np.array(data.v_features + [amount_scaled]).reshape(1, -1)
    
    # Prediction
    prediction = model.predict(features)[0]
    probability = model.predict_proba(features)[0][1]
    
    return {
        "is_fraud": bool(prediction),
        "fraud_probability": float(probability),
        "status": "APPROVED" if not prediction else "DECLINED"
    }

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)
