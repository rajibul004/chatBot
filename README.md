# 📱 WhatsApp Chatbot Backend Simulation

## 🚀 Overview

This project is a simple WhatsApp chatbot backend simulation built using Java and Spring Boot.
It mimics how a webhook-based messaging system works by receiving messages and responding with predefined replies.

---

## 🛠️ Tech Stack

* Java
* Spring Boot
* REST API
* Maven

---

## ⚙️ Features

* Exposes a `/webhook` POST API
* Accepts JSON input simulating WhatsApp messages
* Returns predefined responses (Hi → Hello, Bye → Goodbye)
* Logs incoming messages and responses
* Simple rule-based chatbot logic

---

## 📦 API Endpoint

### POST `/webhook`

### Request Body:

```json
{
  "from": "1234567890",
  "message": "Hi"
}
```

### Response:

```json
Hello
```

---

## 🧪 Sample Inputs & Outputs

| Input Message | Response                         |
| ------------- | -------------------------------- |
| Hi            | Hello                            |
| Bye           | Goodbye                          |
| Thanks        | You're welcome!                  |
| Other         | Sorry, I didn’t understand that. |

---

## ▶️ How to Run

1. Clone the repository
2. Open in IDE (IntelliJ / Eclipse)
3. Run the Spring Boot application
4. Use Postman to test the API

---

## 📝 Logging

All incoming messages and responses are logged using SLF4J logger.

Example log:

```
From: 1234567890
Message: Hi
Reply: Hello
```

---

## 🎯 Project Structure

```
controller → Handles API requests  
service → Contains chatbot logic  
model → Represents request data  
```

---

## 🎥 Demo

A short demo video is included showing:

* API testing using Postman
* Console logs
* Project explanation

---

## 👨‍💻 Author

Rajibul Mondal
📧 [rajibulmondal173@gmail.com](mailto:rajibulmondal173@gmail.com)
🔗 LinkedIn: https://www.linkedin.com/in/rajibul04
🔗 GitHub: https://github.com/rajibul004
