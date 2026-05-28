# PromptLang
PromptLang is an AI-powered desktop application built in Java that generates code from natural language prompts using large language models. The project explores how modern AI systems can be integrated into traditional software applications to create lightweight developer tools and workflow assistants.

The application combines a Java Swing frontend, PostgreSQL database persistence, secure authentication, and OpenAI API integration into a single end-to-end system.

PromptLang is currently an active prototype under continuous development.

---

# Overview

PromptLang allows users to:

- Create accounts and securely log in
- Generate code from natural language prompts
- Receive beginner-friendly AI explanations
- Persist generated chats and responses to a PostgreSQL database
- Experiment with prompt engineering and structured AI outputs
- Explore real-world integration between LLM APIs and Java applications

The project focuses not only on AI generation, but also on software architecture, persistence, authentication, and backend integration.

---

# Features

- AI-powered code generation
- Beginner-friendly code explanations
- OpenAI API integration
- Java Swing graphical user interface
- PostgreSQL database persistence
- User authentication system
- BCrypt password hashing
- Secure environment variable configuration
- Modular Java architecture
- Persistent chat storage
- Maven dependency management
- Custom UI panels and navigation

---

# Tech Stack

## Languages

- Java
- SQL

## Frameworks / Libraries

- Java Swing
- Maven
- PostgreSQL
- JDBC
- OpenAI Java SDK
- BCrypt

---

# Architecture

The application is structured into separate components responsible for:

- UI rendering and interaction
- AI communication
- Authentication and password security
- Database persistence
- Response modeling
- Application state management

This separation improves maintainability and mirrors real-world application design patterns.

---

# Project Structure

```text
PromptLang/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── app/
│       │       ├── Main.java
│       │       ├── LLMService.java
│       │       ├── LoginPanel.java
│       │       ├── SignUpPanel.java
│       │       ├── PromptLangPanel.java
│       │       ├── DatabaseManager.java
│       │       ├── PasswordHelper.java
│       │       ├── Credentials.java
│       │       └── GeneratedCodeResponse.java
│       │
│       └── resources/
│           └── purpleishBackground.png
│
├── pom.xml
├── .gitignore
└── README.md
=======
# PromptLangWebsiteApplication
>>>>>>> be34010ffd8162fa7fc7576b8974f692093127f6
