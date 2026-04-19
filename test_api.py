import requests
import json

def test():
    url = "http://localhost:8000/predict"
    payload = {
        "v_features": [0.0] * 28,
        "amount": 100.0
    }
    
    try:
        response = requests.post(url, json=payload)
        print(f"Status: {response.status_code}")
        print(f"Response: {json.dumps(response.json(), indent=2)}")
    except Exception as e:
        print(f"Error: {e}")

if __name__ == "__main__":
    test()
