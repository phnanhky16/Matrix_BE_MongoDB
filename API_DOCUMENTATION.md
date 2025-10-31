# API Documentation for Frontend

**Base URL**: `http://localhost:8080`  
**API Version**: v1  
**Last Updated**: October 31, 2025

---

## 📋 Table of Contents

1. [Authentication](#authentication)
2. [Students](#students)
3. [Teachers](#teachers)
4. [Subjects](#subjects)
5. [Grades](#grades)
6. [Lessons](#lessons)
7. [Question Types](#question-types)
8. [Levels](#levels)
9. [Questions](#questions)
10. [Options](#options)
11. [Exams](#exams)
12. [Matrices](#matrices)
13. [Exam Sessions](#exam-sessions)
14. [Exam Results](#exam-results)
15. [Common Patterns](#common-patterns)
16. [Error Handling](#error-handling)

---

## 🔐 Authentication

### 1. Teacher Login
**POST** `/api/auth/login`

**Request Body:**
```json
{
  "email": "sarah.wilson@teacher.com",
  "password": "password123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "role": "TEACHER",
  "userId": "507f1f77bcf86cd799439011",
  "email": "sarah.wilson@teacher.com",
  "firstName": "Sarah",
  "lastName": "Wilson",
  "message": "Login successful"
}
```

### 2. Teacher Registration
**POST** `/api/auth/register`

**Request Body:**
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@teacher.com",
  "password": "password123"
}
```

**Response:** Same as login

### 3. Using JWT Token
Include token in all subsequent requests:
```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

---

## 👨‍🎓 Students

### 1. Get All Students
**GET** `/api/students`

**Response:**
```json
[
  {
    "studentId": "507f1f77bcf86cd799439011",
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@student.com",
    "phone": "0123456789",
    "createdAt": "2025-10-31T14:00:00",
    "updatedAt": "2025-10-31T14:00:00"
  }
]
```

### 2. Get Student by ID
**GET** `/api/students/{id}`

**Response:** Single student object

### 3. Search Students by Name
**GET** `/api/students/search?name=John`

**Response:** Array of students matching name

### 4. Create Student
**POST** `/api/students`

**Request Body:**
```json
{
  "firstName": "Jane",
  "lastName": "Smith",
  "email": "jane.smith@student.com",
  "password": "password123",
  "phone": "0987654321"
}
```

### 5. Update Student
**PUT** `/api/students/{id}`

**Request Body:** Same as create (all fields optional)

### 6. Delete Student
**DELETE** `/api/students/{id}`

---

## 👨‍🏫 Teachers

### 1. Get All Teachers
**GET** `/api/teachers`

**Response:**
```json
[
  {
    "teacherId": "507f1f77bcf86cd799439012",
    "firstName": "Sarah",
    "lastName": "Wilson",
    "email": "sarah.wilson@teacher.com",
    "createdAt": "2025-10-31T14:00:00",
    "updatedAt": "2025-10-31T14:00:00"
  }
]
```

### 2. Get Teacher by ID
**GET** `/api/teachers/{id}`

### 3. Search Teachers by Name
**GET** `/api/teachers/search?name=Sarah`

### 4. Create Teacher
**POST** `/api/teachers`

**Request Body:**
```json
{
  "firstName": "David",
  "lastName": "Brown",
  "email": "david.brown@teacher.com",
  "password": "password123"
}
```

### 5. Update Teacher
**PUT** `/api/teachers/{id}`

### 6. Delete Teacher
**DELETE** `/api/teachers/{id}`

---

## 📚 Subjects

### 1. Get All Subjects
**GET** `/api/subjects`

**Response:**
```json
[
  {
    "subjectId": "507f1f77bcf86cd799439013",
    "subjectName": "Toán học",
    "subjectCode": "TOAN",
    "createdAt": "2025-10-31T14:00:00",
    "updatedAt": "2025-10-31T14:00:00"
  }
]
```

### 2. Get Subject by ID
**GET** `/api/subjects/{id}`

### 3. Search Subjects by Name
**GET** `/api/subjects/search?name=Toán`

### 4. Create Subject
**POST** `/api/subjects`

**Request Body:**
```json
{
  "subjectName": "Hóa học",
  "subjectCode": "HOA"
}
```

### 5. Update Subject
**PUT** `/api/subjects/{id}`

### 6. Delete Subject
**DELETE** `/api/subjects/{id}`

---

## 📊 Grades

### 1. Get All Grades
**GET** `/api/grades`

**Response:**
```json
[
  {
    "gradeId": "507f1f77bcf86cd799439014",
    "subjectId": "507f1f77bcf86cd799439013",
    "subjectName": "Toán học",
    "gradeLevel": "10",
    "gradeName": "Toán 10",
    "description": "Toán học lớp 10",
    "createdAt": "2025-10-31T14:00:00",
    "updatedAt": "2025-10-31T14:00:00"
  }
]
```

**Note:** `subjectName` needs to be populated in backend

### 2. Get Grade by ID
**GET** `/api/grades/{id}`

### 3. Get Grades by Subject
**GET** `/api/grades/subject/{subjectId}`

### 4. Create Grade
**POST** `/api/grades`

**Request Body:**
```json
{
  "subjectId": "507f1f77bcf86cd799439013",
  "gradeLevel": "11",
  "gradeName": "Toán 11",
  "description": "Toán học lớp 11"
}
```

### 5. Update Grade
**PUT** `/api/grades/{id}`

### 6. Delete Grade
**DELETE** `/api/grades/{id}`

---

## 📖 Lessons

### 1. Get All Lessons
**GET** `/api/lessons`

**Response:**
```json
[
  {
    "lessonId": "507f1f77bcf86cd799439015",
    "gradeId": "507f1f77bcf86cd799439014",
    "gradeName": "Toán 10",
    "lessonTitle": "Hàm số bậc nhất",
    "lessonContent": "Nội dung bài học...",
    "lessonOrder": 1,
    "learningObjectives": "Hiểu được khái niệm hàm số bậc nhất",
    "createdAt": "2025-10-31T14:00:00",
    "updatedAt": "2025-10-31T14:00:00"
  }
]
```

### 2. Get Lesson by ID
**GET** `/api/lessons/{id}`

### 3. Get Lessons by Grade
**GET** `/api/lessons/grade/{gradeId}`

### 4. Search Lessons by Title
**GET** `/api/lessons/search?title=Hàm số`

### 5. Create Lesson
**POST** `/api/lessons`

**Request Body:**
```json
{
  "gradeId": "507f1f77bcf86cd799439014",
  "lessonTitle": "Hàm số bậc hai",
  "lessonContent": "Nội dung chi tiết...",
  "lessonOrder": 2,
  "learningObjectives": "Mục tiêu học tập..."
}
```

### 6. Update Lesson
**PUT** `/api/lessons/{id}`

### 7. Delete Lesson
**DELETE** `/api/lessons/{id}`

---

## 🏷️ Question Types

### 1. Get All Question Types
**GET** `/api/question-types`

**Response:**
```json
[
  {
    "questionTypeId": "507f1f77bcf86cd799439016",
    "typeName": "Multiple Choice",
    "description": "Câu hỏi trắc nghiệm",
    "createdAt": "2025-10-31T14:00:00"
  }
]
```

### 2. Get Question Type by ID
**GET** `/api/question-types/{id}`

### 3. Create Question Type
**POST** `/api/question-types`

**Request Body:**
```json
{
  "typeName": "True/False",
  "description": "Câu hỏi đúng/sai"
}
```

### 4. Update Question Type
**PUT** `/api/question-types/{id}`

### 5. Delete Question Type
**DELETE** `/api/question-types/{id}`

---

## 📊 Levels (Difficulty Levels)

### 1. Get All Levels
**GET** `/api/levels`

**Response:**
```json
[
  {
    "levelId": "507f1f77bcf86cd799439017",
    "levelName": "Nhận biết",
    "difficultyScore": 1,
    "description": "Mức độ nhận biết cơ bản",
    "createdAt": "2025-10-31T14:00:00"
  }
]
```

### 2. Get Level by ID
**GET** `/api/levels/{id}`

### 3. Create Level
**POST** `/api/levels`

**Request Body:**
```json
{
  "levelName": "Vận dụng cao",
  "difficultyScore": 4,
  "description": "Mức độ vận dụng cao"
}
```

### 4. Update Level
**PUT** `/api/levels/{id}`

### 5. Delete Level
**DELETE** `/api/levels/{id}`

---

## ❓ Questions

### 1. Get All Questions
**GET** `/api/questions`

**Response:**
```json
[
  {
    "questionId": "507f1f77bcf86cd799439018",
    "lessonId": "507f1f77bcf86cd799439015",
    "lessonTitle": "Hàm số bậc nhất",
    "questionTypeId": "507f1f77bcf86cd799439016",
    "questionTypeName": "Multiple Choice",
    "levelId": "507f1f77bcf86cd799439017",
    "levelName": "Nhận biết",
    "questionText": "Hàm số y = 2x + 1 có hệ số góc là bao nhiêu?",
    "correctAnswer": "A",
    "marks": 1.0,
    "explanation": "Hệ số góc là 2",
    "createdAt": "2025-10-31T14:00:00",
    "updatedAt": "2025-10-31T14:00:00"
  }
]
```

### 2. Get Question by ID (with Options)
**GET** `/api/questions/{id}`

**Response:**
```json
{
  "questionId": "507f1f77bcf86cd799439018",
  "lessonId": "507f1f77bcf86cd799439015",
  "questionText": "Hàm số y = 2x + 1 có hệ số góc là bao nhiêu?",
  "correctAnswer": "A",
  "marks": 1.0,
  "options": [
    {
      "optionId": "507f1f77bcf86cd799439020",
      "optionText": "2",
      "isCorrect": true,
      "optionOrder": 1
    },
    {
      "optionId": "507f1f77bcf86cd799439021",
      "optionText": "1",
      "isCorrect": false,
      "optionOrder": 2
    }
  ]
}
```

### 3. Get Questions by Lesson
**GET** `/api/questions/lesson/{lessonId}`

### 4. Get Questions by Level
**GET** `/api/questions/level/{levelId}`

### 5. Search Questions by Text
**GET** `/api/questions/search?text=hàm số`

### 6. Create Question
**POST** `/api/questions`

**Request Body:**
```json
{
  "lessonId": "507f1f77bcf86cd799439015",
  "questionTypeId": "507f1f77bcf86cd799439016",
  "levelId": "507f1f77bcf86cd799439017",
  "questionText": "Đạo hàm của hàm số y = x² là?",
  "correctAnswer": "A",
  "marks": 1.0,
  "explanation": "Áp dụng công thức đạo hàm cơ bản"
}
```

### 7. Update Question
**PUT** `/api/questions/{id}`

### 8. Delete Question
**DELETE** `/api/questions/{id}`

---

## 🔘 Options (Answer Choices)

### 1. Get Options by Question
**GET** `/api/options/question/{questionId}`

**Response:**
```json
[
  {
    "optionId": "507f1f77bcf86cd799439020",
    "questionId": "507f1f77bcf86cd799439018",
    "questionText": "Hàm số y = 2x + 1...",
    "optionText": "2",
    "isCorrect": true,
    "optionOrder": 1,
    "createdAt": "2025-10-31T14:00:00"
  }
]
```

### 2. Get Option by ID
**GET** `/api/options/{id}`

### 3. Create Option
**POST** `/api/options`

**Request Body:**
```json
{
  "questionId": "507f1f77bcf86cd799439018",
  "optionText": "2x",
  "isCorrect": true,
  "optionOrder": 1
}
```

### 4. Update Option
**PUT** `/api/options/{id}`

### 5. Delete Option
**DELETE** `/api/options/{id}`

---

## 📝 Exams

### 1. Get All Exams
**GET** `/api/exams`

**Response:**
```json
[
  {
    "examId": "507f1f77bcf86cd799439019",
    "examName": "Kiểm tra Toán 10 - HK1",
    "description": "Kiểm tra học kỳ 1",
    "durationMinutes": 45,
    "totalMarks": 10.0,
    "passingMarks": 5.0,
    "examDate": "2025-11-15T08:00:00",
    "createdAt": "2025-10-31T14:00:00",
    "updatedAt": "2025-10-31T14:00:00"
  }
]
```

### 2. Get Exam by ID
**GET** `/api/exams/{id}`

### 3. Search Exams by Name
**GET** `/api/exams/search?name=Toán`

### 4. Create Exam
**POST** `/api/exams`

**Request Body:**
```json
{
  "examName": "Kiểm tra Toán 11 - HK1",
  "description": "Kiểm tra giữa kỳ",
  "durationMinutes": 60,
  "totalMarks": 10.0,
  "passingMarks": 5.0,
  "examDate": "2025-11-20T08:00:00"
}
```

### 5. Update Exam
**PUT** `/api/exams/{id}`

### 6. Delete Exam
**DELETE** `/api/exams/{id}`

---

## 🎯 Matrices (Question Sets for Exams)

### 1. Get All Matrices
**GET** `/api/matrices`

**Response:**
```json
[
  {
    "matrixId": "507f1f77bcf86cd79943901a",
    "examId": "507f1f77bcf86cd799439019",
    "examName": "Kiểm tra Toán 10 - HK1",
    "matrixName": "Ma trận đề Toán 10",
    "description": "Ma trận câu hỏi cho đề thi",
    "totalQuestions": 10,
    "createdAt": "2025-10-31T14:00:00",
    "updatedAt": "2025-10-31T14:00:00"
  }
]
```

### 2. Get Matrix by ID
**GET** `/api/matrices/{id}`

### 3. Get Matrices by Exam
**GET** `/api/matrices/exam/{examId}`

### 4. Create Matrix
**POST** `/api/matrices`

**Request Body:**
```json
{
  "examId": "507f1f77bcf86cd799439019",
  "matrixName": "Ma trận đề Toán 11",
  "description": "Ma trận chi tiết",
  "totalQuestions": 15
}
```

### 5. Create Matrix with Questions (Auto-generate)
**POST** `/api/matrices/with-questions`

**Request Body:**
```json
{
  "matrixName": "Ma trận tự động",
  "matrixDescription": "Tạo tự động từ bộ lọc",
  "examName": "Đề thi tự động",
  "examDescription": "Mô tả đề thi",
  "durationMinutes": 45,
  "passingMarks": 5.0,
  "examDate": "2025-11-25T08:00:00",
  "lessonIds": ["507f1f77bcf86cd799439015", "507f1f77bcf86cd799439016"],
  "levelIds": ["507f1f77bcf86cd799439017"],
  "questionsPerLesson": 5,
  "easyQuestions": 3,
  "mediumQuestions": 5,
  "hardQuestions": 2
}
```

**Response:**
```json
{
  "matrixId": "507f1f77bcf86cd79943901a",
  "matrixName": "Ma trận tự động",
  "description": "Tạo tự động từ bộ lọc",
  "totalQuestions": 10,
  "examId": "507f1f77bcf86cd799439019",
  "examName": "Đề thi tự động",
  "durationMinutes": 45,
  "totalMarks": 10.0,
  "passingMarks": 5.0,
  "questions": [
    {
      "questionId": "507f1f77bcf86cd799439018",
      "questionText": "Câu hỏi 1...",
      "levelName": "Nhận biết",
      "lessonTitle": "Hàm số bậc nhất",
      "marks": 1.0,
      "questionOrder": 1
    }
  ]
}
```

### 6. Update Matrix
**PUT** `/api/matrices/{id}`

### 7. Delete Matrix
**DELETE** `/api/matrices/{id}`

---

## 📋 Exam Sessions (Student Taking Exam)

### 1. Start Exam Session
**POST** `/api/exam-sessions/start`

**Request Body:**
```json
{
  "studentEmail": "john.doe@student.com",
  "examId": "507f1f77bcf86cd799439019",
  "matrixId": "507f1f77bcf86cd79943901a"
}
```

**Response:**
```json
{
  "sessionId": "507f1f77bcf86cd79943901b",
  "studentId": "507f1f77bcf86cd799439011",
  "examId": "507f1f77bcf86cd799439019",
  "examName": "Kiểm tra Toán 10 - HK1",
  "matrixId": "507f1f77bcf86cd79943901a",
  "matrixName": "Ma trận đề Toán 10",
  "duration": 45,
  "totalQuestions": 10,
  "startTime": "2025-10-31T15:00:00",
  "endTime": null,
  "timeSpent": 0,
  "status": "IN_PROGRESS"
}
```

### 2. Submit Answer
**POST** `/api/exam-sessions/submit-answer`

**Request Body:**
```json
{
  "sessionId": "507f1f77bcf86cd79943901b",
  "questionId": "507f1f77bcf86cd799439018",
  "selectedOptionId": "507f1f77bcf86cd799439020",
  "textAnswer": null
}
```

**Response:**
```json
{
  "answerId": "507f1f77bcf86cd79943901c",
  "sessionId": "507f1f77bcf86cd79943901b",
  "questionId": "507f1f77bcf86cd799439018",
  "questionText": "Hàm số y = 2x + 1...",
  "selectedOptionId": "507f1f77bcf86cd799439020",
  "selectedOptionText": "2",
  "textAnswer": null,
  "isCorrect": true,
  "answeredAt": "2025-10-31T15:05:00"
}
```

### 3. Get Current Session
**GET** `/api/exam-sessions/current?studentEmail=john.doe@student.com`

**Response:** Session object

### 4. Get Session by ID
**GET** `/api/exam-sessions/{sessionId}?studentEmail=john.doe@student.com`

### 5. Get Session Answers
**GET** `/api/exam-sessions/{sessionId}/answers?studentEmail=john.doe@student.com`

**Response:**
```json
[
  {
    "answerId": "507f1f77bcf86cd79943901c",
    "questionId": "507f1f77bcf86cd799439018",
    "questionText": "Hàm số...",
    "selectedOptionId": "507f1f77bcf86cd799439020",
    "isCorrect": true
  }
]
```

### 6. Submit Exam (Finish)
**POST** `/api/exam-sessions/{sessionId}/submit?studentEmail=john.doe@student.com`

**Response:**
```json
{
  "sessionId": "507f1f77bcf86cd79943901b",
  "status": "SUBMITTED",
  "endTime": "2025-10-31T15:30:00",
  "timeSpent": 30,
  "totalQuestions": 10
}
```

### 7. Get My Exam Sessions
**GET** `/api/exam-sessions/my-sessions?studentEmail=john.doe@student.com`

**Response:** Array of all sessions for this student

---

## 📊 Exam Results

### 1. Calculate and Save Result
**POST** `/api/exam-results/calculate/{sessionId}`

**Note:** Currently returns error - needs reimplementation

### 2. Get Result by Session
**GET** `/api/exam-results/session/{sessionId}?studentEmail=john.doe@student.com`

**Expected Response:**
```json
{
  "resultId": "507f1f77bcf86cd79943901d",
  "sessionId": "507f1f77bcf86cd79943901b",
  "studentId": "507f1f77bcf86cd799439011",
  "studentName": "John Doe",
  "examId": "507f1f77bcf86cd799439019",
  "examName": "Kiểm tra Toán 10 - HK1",
  "score": 8.0,
  "percentage": 80.0,
  "totalQuestions": 10,
  "correctAnswers": 8,
  "wrongAnswers": 2,
  "unansweredQuestions": 0,
  "passed": true,
  "feedback": "Congratulations! You passed the exam.",
  "timeSpent": 30,
  "completedAt": "2025-10-31T15:30:00",
  "questionResults": [
    {
      "questionId": "507f1f77bcf86cd799439018",
      "questionText": "Hàm số...",
      "questionType": "Multiple Choice",
      "marks": 1,
      "selectedOptionId": "507f1f77bcf86cd799439020",
      "selectedOptionText": "2",
      "isCorrect": true,
      "correctOptionId": "507f1f77bcf86cd799439020",
      "correctOptionText": "2",
      "allOptions": [...]
    }
  ]
}
```

---

## 🔄 Common Patterns

### Pagination
Most list endpoints support pagination:
```
GET /api/students?page=0&size=10&sort=createdAt,desc
```

### Filtering
Many endpoints support filtering:
```
GET /api/questions?lessonId=xxx&levelId=yyy
```

### Search
Search endpoints use query parameters:
```
GET /api/students/search?name=John
GET /api/lessons/search?title=Hàm số
```

---

## ⚠️ Error Handling

### Error Response Format
```json
{
  "timestamp": "2025-10-31T15:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Invalid input data",
  "path": "/api/students"
}
```

### Common HTTP Status Codes

| Code | Meaning | Example |
|------|---------|---------|
| 200 | OK | Successful GET, PUT |
| 201 | Created | Successful POST |
| 204 | No Content | Successful DELETE |
| 400 | Bad Request | Invalid input data |
| 401 | Unauthorized | Missing or invalid token |
| 403 | Forbidden | Insufficient permissions |
| 404 | Not Found | Resource doesn't exist |
| 409 | Conflict | Duplicate email/code |
| 500 | Server Error | Internal server error |

---

## 📱 Frontend Integration Examples

### React/TypeScript Example

```typescript
// api.ts
const API_BASE_URL = 'http://localhost:8080/api';

// Auth service
export const authService = {
  login: async (email: string, password: string) => {
    const response = await fetch(`${API_BASE_URL}/auth/login`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ email, password })
    });
    return response.json();
  }
};

// Students service with JWT
export const studentService = {
  getAll: async (token: string) => {
    const response = await fetch(`${API_BASE_URL}/students`, {
      headers: { 
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json'
      }
    });
    return response.json();
  },
  
  create: async (token: string, student: StudentRequest) => {
    const response = await fetch(`${API_BASE_URL}/students`, {
      method: 'POST',
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(student)
    });
    return response.json();
  }
};

// Exam session flow
export const examService = {
  startSession: async (token: string, data: {
    studentEmail: string,
    examId: string,
    matrixId: string
  }) => {
    const response = await fetch(`${API_BASE_URL}/exam-sessions/start`, {
      method: 'POST',
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(data)
    });
    return response.json();
  },
  
  submitAnswer: async (token: string, answer: {
    sessionId: string,
    questionId: string,
    selectedOptionId: string
  }) => {
    const response = await fetch(`${API_BASE_URL}/exam-sessions/submit-answer`, {
      method: 'POST',
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(answer)
    });
    return response.json();
  }
};
```

### Vue.js Example

```javascript
// api.js
import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

// Setup axios interceptor for JWT
axios.interceptors.request.use(config => {
  const token = localStorage.getItem('token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

export default {
  // Auth
  login(email, password) {
    return axios.post(`${API_BASE_URL}/auth/login`, { email, password });
  },
  
  // Students
  getStudents() {
    return axios.get(`${API_BASE_URL}/students`);
  },
  
  getStudent(id) {
    return axios.get(`${API_BASE_URL}/students/${id}`);
  },
  
  createStudent(student) {
    return axios.post(`${API_BASE_URL}/students`, student);
  },
  
  // Exams
  startExam(studentEmail, examId, matrixId) {
    return axios.post(`${API_BASE_URL}/exam-sessions/start`, {
      studentEmail,
      examId,
      matrixId
    });
  }
};
```

---

## 🔍 Testing with cURL

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"sarah.wilson@teacher.com","password":"password123"}'
```

### Get Students (with token)
```bash
curl -X GET http://localhost:8080/api/students \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

### Create Question
```bash
curl -X POST http://localhost:8080/api/questions \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -H "Content-Type: application/json" \
  -d '{
    "lessonId":"507f1f77bcf86cd799439015",
    "questionTypeId":"507f1f77bcf86cd799439016",
    "levelId":"507f1f77bcf86cd799439017",
    "questionText":"New question?",
    "correctAnswer":"A",
    "marks":1.0
  }'
```

---

## 📝 Notes for Frontend Developers

### Important Changes from MySQL to MongoDB

1. **IDs are now Strings** (not Integers)
   - Before: `"studentId": 1`
   - After: `"studentId": "507f1f77bcf86cd799439011"`

2. **No nested objects** in responses (denormalized)
   - Before: `"grade": { "gradeId": 1, "gradeName": "Toán 10" }`
   - After: `"gradeId": "507f1f77bcf86cd799439014"` (need separate call to get grade name)

3. **Related names** may need manual population
   - Some Response DTOs have `xxxName` fields that might be empty
   - Backend needs to implement population logic

4. **Date format**: ISO 8601
   - Example: `"2025-10-31T15:00:00"`

### Swagger UI
Access interactive API docs at:
```
http://localhost:8080/swagger-ui.html
```

### Postman Collection
Import this base collection and customize:
- Base URL: `http://localhost:8080/api`
- Add Authorization header: `Bearer {{token}}`
- Set token variable after login

---

**Last Updated**: October 31, 2025  
**Version**: 1.0.0  
**Contact**: Backend Team
