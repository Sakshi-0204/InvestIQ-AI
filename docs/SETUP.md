# ⚙️ InvestIQ AI - Setup Guide

This guide contains the setup instructions for all team members.

---

# 👨‍💻 Backend Setup (Sakshi & Shreya)

## Required Software

Install the following:

- Java JDK 25
- IntelliJ IDEA Community Edition
- Git
- Node.js (LTS)
- PostgreSQL 18
- pgAdmin 4
- Postman

---

## Clone the Repository

```bash
git clone https://github.com/Sakshi-0204/InvestIQ-AI.git

cd InvestIQ-AI
```

---

## Open the Project

Open the **InvestIQ-AI** folder in IntelliJ IDEA.

When prompted, open:

```
backend/pom.xml
```

as a **Maven Project**.

---

## PostgreSQL Setup

Create a database named:

```
investiq_db
```

Default configuration:

```
Username : postgres
Port     : 5432
Password : <your PostgreSQL password>
```

---

## Configure Spring Boot

Open:

```
backend/src/main/resources/application.properties
```

Update only the PostgreSQL credentials:

```properties
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD
```

Everything else is already configured.

---

## Run the Backend

Open:

```
BackendApplication.java
```

Click **Run**.

The backend will start at:

```
http://localhost:8080
```

---

## Switch to Your Branch

### Sakshi

```bash
git checkout sakshi-backend
```

### Shreya

```bash
git checkout shreya-backend
```

---

# 🎨 Frontend Setup (Suhani)

## Required Software

- VS Code
- Git
- Node.js (LTS)

---

## Clone the Repository

```bash
git clone https://github.com/Sakshi-0204/InvestIQ-AI.git

cd InvestIQ-AI
```

---

## Switch to Your Branch

```bash
git checkout suhani-frontend
```

---

## Open the Project

Open the **InvestIQ-AI** folder in VS Code.

The frontend project will be available inside:

```
frontend/
```

Once the frontend is initialized, install dependencies:

```bash
npm install
```

Run the development server:

```bash
npm run dev
```

---

# 🌿 Git Workflow

Before starting work:

```bash
git pull origin <your-branch>
```

After completing your work:

```bash
git add .
git commit -m "Meaningful commit message"
git push origin <your-branch>
```

🚫 Never push directly to:

```
main
```

Merge into `main` only after the feature has been tested.

---

# 📌 Need Help?

If you face any setup or configuration issues, contact the repository owner before modifying project settings.