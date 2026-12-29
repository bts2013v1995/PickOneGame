
# PICK ONE!

### A Would You Rather? Game

PICK ONE! is a desktop-based Would You Rather? game developed using Java Swing and MySQL.

The application presents users with two choices for each question. Users can select their preferred option, add new questions, manage existing questions, and view their answer history.

## Features

- **Play Game:** Answer randomly displayed Would You Rather? questions.
- **Add Questions:** Add new questions with two options.
- **Manage Questions:** View and delete existing questions.
- **Answer History:** View previously submitted answers along with their date and time.
- **MySQL Database:** Store questions and answers persistently.

## Technologies Used

- Java
- Java Swing
- JDBC
- MySQL
- Eclipse IDE
- Git and GitHub

## Project Structure

```text
PickOneGame/
│
├── src/
│   ├── main/
│   │   └── Main.java
│   │
│   ├── ui/
│   │   ├── HomeScreen.java
│   │   ├── GameScreen.java
│   │   ├── AddQuestionScreen.java
│   │   ├── ManageQuestionsScreen.java
│   │   └── HistoryScreen.java
│   │
│   ├── dao/
│   ├── model/
│   └── database/
│       └── DBConnection.java
│
├── lib/
│   └── mysql-connector-j-26.10.0.jar
│
├── .gitignore
├── .classpath
├── .project
└── README.md
```

## Development Environment

The project was developed using Eclipse IDE with Java and MySQL.

## Project Type

MCA Semester 1 – Java Mini Project


## Database Setup

PICK ONE! uses MySQL to store questions and user answers.

### 1. Create the Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE pickone_db;
USE pickone_db;
```

### 2. Create the Questions Table

```sql
CREATE TABLE questions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    question_text VARCHAR(500) NOT NULL,
    option_a VARCHAR(255) NOT NULL,
    option_b VARCHAR(255) NOT NULL
);
```

### 3. Create the Answers Table

```sql
CREATE TABLE answers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    question_id INT NOT NULL,
    selected_option VARCHAR(10) NOT NULL,
    answered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (question_id)
        REFERENCES questions(id)
);
```

### 4. Configure Database Credentials

Create a file named `db.properties` in the project root directory.

Add your local MySQL configuration:

```properties
url=jdbc:mysql://localhost:3306/pickone_db
user=YOUR_MYSQL_USERNAME
password=YOUR_MYSQL_PASSWORD
```

Replace the username and password with your own MySQL credentials.

**Important:** Never upload `db.properties` to GitHub. It contains local database credentials.

### 5. Add Sample Questions (Optional)

```sql
INSERT INTO questions
(question_text, option_a, option_b)
VALUES
('Would you rather fly or become invisible?',
 'Fly', 'Become Invisible'),

('Would you rather have unlimited money or unlimited free time?',
 'Unlimited Money', 'Unlimited Free Time'),

('Would you rather read minds or see the future?',
 'Read Minds', 'See the Future');
```

### 6. Database Relationship

The `answers` table references the `questions` table through `question_id`.

Each saved answer is associated with the question it belongs to.


## How to Run the Project

### Prerequisites

Make sure the following software is installed:

- Java Development Kit (JDK 22)
- Eclipse IDE
- MySQL Server
- MySQL Workbench
- MySQL Connector/J

### 1. Clone the Repository

Clone the project from GitHub:

```bash
git clone https://github.com/bts2013v1995/PickOneGame.git
```

Alternatively, download the repository as a ZIP file.

### 2. Import into Eclipse

1. Open Eclipse IDE.
2. Select File → Import.
3. Choose General → Existing Projects into Workspace.
4. Select the downloaded or cloned project folder.
5. Click Finish.

### 3. Configure MySQL

1. Start MySQL Server.
2. Open MySQL Workbench.
3. Create the `pickone_db` database.
4. Create the `questions` and `answers` tables using the SQL instructions above.

### 4. Configure Database Properties

Create `db.properties` in the project root directory.

Configure the following properties with your local MySQL credentials:

```properties
url=jdbc:mysql://localhost:3306/pickone_db
user=YOUR_MYSQL_USERNAME
password=YOUR_MYSQL_PASSWORD
```

### 5. Run the Application

1. Open the `main` package in Eclipse.
2. Locate `Main.java`.
3. Right-click `Main.java`.
4. Select Run As → Java Application.

The PICK ONE! home screen should appear.

## Security Note

The `db.properties` file contains local database credentials and is excluded from version control using `.gitignore`.

Each user must create their own local configuration file before running the application.

