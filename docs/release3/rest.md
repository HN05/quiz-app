# REST API Documentation

This document describes the REST endpoints provided by the Quiz server.

## Base URL

`http://localhost:8080/quizzes`

## Endpoints

| HTTP Method | Endpoint               | Description                                      | Request Body          | Response / Status Code |
|------------|------------------------|--------------------------------------------------|----------------------|-----------------------|
| GET        | `/quizzes`             | Retrieve a list of all stored quizzes           | –                    | 200 OK, JSON array of quiz names |
| GET        | `/quizzes/{quizName}`  | Retrieve a specific quiz by name                | –                    | 200 OK, JSON object of Quiz / 404 Not Found if quiz does not exist |
| PUT        | `/quizzes/{quizName}`  | Create a new quiz or update an existing one    | JSON object of Quiz  | 204 No Content / 400 Bad Request if save fails |
| DELETE     | `/quizzes/{quizName}`  | Delete a quiz by name                            | –                    | 204 No Content / 500 Internal Server Error if deletion fails |

<br>

## Quiz JSON Structure

A `Quiz` object sent to or received from the server has the following format:

```json
{
  "name": "Example Quiz",
  "questions": [
    {
      "questionText": "What is 2+2?",
      "options": ["1", "2", "3", "4"],
      "correctOption": 3,
      "points": 10
    },
    {
      "questionText": "Capital of France?",
      "options": ["Paris", "London", "Berlin", "Rome"],
      "correctOption": 0,
      "points": 10
    }
  ]
}
