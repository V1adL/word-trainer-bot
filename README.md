# 📚 Word Trainer Bot 

A powerful, personalized Telegram bot designed to maximize English vocabulary learning through spaced repetition and modern AI integration.

This application is built on **Java Spring Boot** and uses **Spring Data JPA** for robust progress tracking.

![Java](https://img.shields.io/badge/Java-17+-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.7-green)
![PostgreSQL](https://img.shields.io/badge/Database-PostgreSQL-blue)

---

## ✨ Features

* **Stateful Quiz Mode:** Allows users to initiate training and receive a random, currently unlearned word.
* **AI Word Generation:** Integrates external AI (e.g., Google Gemini) to automatically generate new English words and their Ukrainian translations on demand.
* **Progress Tracking:** Uses a persistent database (PostgreSQL) to mark words as `is_learned = true` upon correct translation.
* **Dual Input:** Supports both manual word entry and AI-powered word fetching.
* **Clean UX:** Uses Inline Keyboards for main navigation, editing messages to avoid chat clutter.

---

## 🛠️ Tech Stack

* **Backend:** Java 17, Spring Boot (Web, Data JPA)
* **Persistence:** PostgreSQL
* **Data Access:** Spring Data JPA (Hibernate ORM)
* **API Integration:** TelegramBots Library (`telegrambots-spring-boot-starter`)
* **AI:** Google Gemini API (or similar LLM for word creation).
* **Build Tool:** Maven

---

## 🚀 Getting Started

### Prerequisites
* Java 17 or higher
* Maven
* Telegram Bot Token (obtained from [@BotFather](https://t.me/BotFather))
* (Optional) Google/OpenAI API Key for the word generation feature.

### Installation

1.  **Clone the repository**
    ```bash
    git clone https://github.com/V1adL/word-trainer-bot.git
    cd word-trainer-bot
    ```

2.  **Configure Environment**
    Open `src/main/resources/application.properties` and configure your credentials and database.

    ***For Local Development (using H2 in-memory DB):***
    (Requires minimal setup to run instantly)
    ```properties
    # Telegram Credentials
    telegram.bot.username=YOUR_BOT_USERNAME
    telegram.bot.token=YOUR_BOT_TOKEN
    
    # H2 Database Settings (for testing)
    spring.datasource.url=jdbc:h2:mem:testdb
    spring.datasource.driverClassName=org.h2.Driver
    spring.jpa.hibernate.ddl-auto=update
    # spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
    ```

    ***For AI Generation:***
    If using the Gemini API, add your key (optional, depending on your setup):
    ```properties
    gemini.api.key=YOUR_GEMINI_API_KEY_HERE 
    ```

3.  **Run the application**
    ```bash
    mvn spring-boot:run
    ```

4.  **Access the Bot**
    Open Telegram and start chatting with your bot using the `/start` command.