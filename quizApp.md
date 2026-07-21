# QQuizApp API Documentation

Base URL: `http://localhost:8080`

---

## Question

### Add Question
Add a new question to the question bank.

**POST** `/question/addQuestion`

**Request Body:**
```json
{
    "category": "Computer Science",
    "difficultyLevel": "Hard",
    "option1": "Stack1",
    "option2": "Queue1",
    "option3": "Tree1",
    "option4": "Graph1",
    "questionTitle": "Which data structure uses FIFO order1?",
    "rightAnswer": "Queue1"
}
```

---

### Get All Questions
Retrieve every question in the database.

**GET** `/question/allQuestions`

---

### Get Questions By Category
Retrieve all questions belonging to a given category.

**GET** `/question/category/{category}`

**Path Parameters:**

| Parameter | Type   | Description                          |
|-----------|--------|---------------------------------------|
| category  | String | Category name (e.g. `Computer Science`) |

**Example:** `/question/category/Computer Science`

---

## Quiz

### Create Quiz
Create a new quiz by pulling a random set of questions from a category.

**POST** `/quiz/create`

**Query Parameters:**

| Parameter | Type    | Description                          |
|-----------|---------|---------------------------------------|
| category  | String  | Category to pull questions from       |
| noQues    | Integer | Number of random questions to include |
| title     | String  | Title for the quiz                    |

**Example:** `/quiz/create?category=Computer Science&noQues=5&title=GeographyQuiz`

**Body:** none

---

### Get Quiz
Retrieve a quiz (with its questions) by ID.

**GET** `/quiz/getQuiz/{id}`

**Path Parameters:**

| Parameter | Type | Description |
|-----------|------|-------------|
| id        | Long | Quiz ID     |

**Example:** `/quiz/getQuiz/1`

---

### Submit Quiz
Submit answers for a quiz and get it graded.

**POST** `/quiz/submit/{id}`

**Path Parameters:**

| Parameter | Type | Description |
|-----------|------|-------------|
| id        | Long | Quiz ID     |

**Request Body:** array of answer objects

```json
[
    {
        "id": 5,
        "answer": "Pacific"
    },
    {
        "id": 1,
        "answer": "Paris"
    }
]
```

Each object represents one answer:

| Field  | Type   | Description                  |
|--------|--------|-------------------------------|
| id     | Long   | Question ID being answered    |
| answer | String | Submitted answer text         |

---

## Summary Table

| Endpoint                          | Method | Purpose                              |
|------------------------------------|--------|----------------------------------------|
| `/question/addQuestion`            | POST   | Add a new question                    |
| `/question/allQuestions`           | GET    | List all questions                    |
| `/question/category/{category}`   | GET    | List questions by category            |
| `/quiz/create`                     | POST   | Create a quiz from random questions   |
| `/quiz/getQuiz/{id}`               | GET    | Fetch a quiz by ID                    |
| `/quiz/submit/{id}`                | POST   | Submit answers for grading            |