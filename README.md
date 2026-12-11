AI Powered Expense Tracker

A full-stack web application designed to track daily expenses, analyze spending patterns and provide intelligent financial insights using Google Gemini AI.

Features

- Add, edit, delete and view expenses.
- Track total expenses and highest spending category.
- Category-wise and monthly spending analysis.
- Interactive pie charts and bar charts.
- AI-powered spending suggestions.
- Ask AI questions about expenses.
- Input validation and exception handling.
- Responsive user interface.

Technologies Used

Technology| Purpose
Java 21| Backend programming
Spring Boot| Application development
Spring Data JPA & Hibernate| Database operations
PostgreSQL| Data storage
Spring AI & Gemini| AI integration
HTML, CSS, JavaScript| Frontend development
Chart.js| Data visualization
Maven| Dependency management
Postman| API testing

Prerequisites

Before running the project, install:

- Java JDK 21
- Eclipse IDE or IntelliJ IDEA
- PostgreSQL and pgAdmin
- Git

A Google Gemini API key is also required for AI functionality.

Installation and Setup

Step 1: Clone the Repository

git clone https://github.com/kongesrinivas/AI-Powered-Expense-Tracker.git
cd AI-Powered-Expense-Tracker

Step 2: Create the Database

Open pgAdmin and execute:

CREATE DATABASE expense_tracker;

Hibernate automatically creates the required tables when the application starts.

Step 3: Configure the Database

Open:

"src/main/resources/application.properties"

Configure the PostgreSQL connection:

spring.datasource.url=jdbc:postgresql://localhost:5432/expense_tracker
spring.datasource.username=postgres
spring.datasource.password=${DB_PASSWORD}

Change the username if your PostgreSQL username is different.

Step 4: Configure Environment Variables

Generate a Gemini API key from:

https://aistudio.google.com/apikey

Configure the following environment variables:

- "DB_PASSWORD" – Your PostgreSQL password.
- "GEMINI_API_KEY" – Your Gemini API key.

In Eclipse, navigate to:

Run → Run Configurations → Java Application → ExpenseTrackerApplication → Environment

Add both variables and click Apply.

Never expose passwords or API keys in source code.

Step 5: Run the Application

Import the project into Eclipse using:

File → Import → Maven → Existing Maven Projects

Open "ExpenseTrackerApplication.java" and run it as a Java Application.

Alternatively, after configuring the environment variables in your terminal, run the following command on Windows:

.\mvnw.cmd spring-boot:run

Step 6: Open the Website

Open your browser and visit:

http://localhost:8082

How to Use the Application

1. Add an Expense

Enter the following details:

- Expense title
- Amount
- Category
- Expense date
- Description (optional)

Click Add Expense to save the record.

2. Manage Expenses

View all saved expenses in the expense list.

Use the Edit button to update an expense and the Delete button to remove an expense.

3. View Dashboard

The dashboard displays:

- Total expenses
- Highest spending category
- Category-wise expenses
- Monthly expenses

4. View Spending Charts

The application provides:

- Pie chart for category-wise spending.
- Bar chart for monthly spending.

5. Analyze Expenses Using AI

Click Analyze My Expenses to generate AI-powered spending insights and suggestions based on saved expense records.

6. Ask AI Questions

Enter a question in the AI assistant section.

Example questions:

- How much did I spend on food?
- Which category has the highest expenses?
- How can I reduce my monthly expenses?
- Summarize my spending habits.

Click Ask AI to receive a response from Gemini.

REST API Endpoints

Method| Endpoint| Description
POST| /api/expenses| Add expense
GET| /api/expenses| Get all expenses
GET| /api/expenses/{id}| Get expense by ID
PUT| /api/expenses/{id}| Update expense
DELETE| /api/expenses/{id}| Delete expense
GET| /api/analytics/total| Total expenses
GET| /api/analytics/category| Category-wise expenses
GET| /api/analytics/highest| Highest spending category
GET| /api/analytics/monthly| Monthly expenses
GET| /api/ai/analyze-expenses| AI expense analysis
POST| /api/ai/ask-expenses| Ask AI questions

All endpoints can be tested using Postman.

Project Architecture

Frontend (HTML, CSS, JavaScript)
              |
           REST API
              |
          Controller
              |
           Service
           /     \
    Repository   Spring AI
        |            |
    PostgreSQL    Gemini AI

AI Integration

The application uses Spring AI ChatClient to communicate with Google Gemini.

Dynamic prompts are generated using expense records and user questions to provide personalized spending insights.

Future Enhancements

- User authentication and login.
- Budget management.
- Expense report downloads.
- Category normalization.
- Online deployment.


GitHub: https://github.com/kongesrinivas
