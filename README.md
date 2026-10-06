# Placement & DSA Tracker

A Spring Boot application for managing students, DSA problems, and coding progress.

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* REST API
* Postman

## Features

* Add and view students
* Add and view DSA problems
* Search problems by topic
* Search problems by difficulty
* Sort problems by title
* Track student coding progress
* Check solved problem count
* Update progress
* Delete progress

## API Endpoints

### Student

* `POST /students` - Add student
* `GET /students` - Get all students

### DSA Problems

* `POST /problems` - Add problem
* `GET /problems` - Get all problems
* `GET /problems/search?topic=Array` - Search by topic
* `GET /problems/search/difficulty?difficulty=Easy` - Search by difficulty
* `GET /problems/sort` - Sort by title

### Progress

* `POST /progress` - Add progress
* `GET /progress` - Get all progress
* `GET /progress/student/{studentId}` - Get solved count
* `GET /progress/solved` - Get solved problems
* `PUT /progress/{id}` - Update progress
* `DELETE /progress/{id}` - Delete progress

## Database

MySQL database is used to store:

* Student information
* DSA problems
* Student progress

## How to Run

1. Clone the repository.
2. Open the project in Eclipse or IntelliJ IDEA.
3. Create a MySQL database named `placementdb`.
4. Configure the MySQL username and password in `application.properties`.
5. Run the Spring Boot application.
6. Test the APIs using Postman.

## Author

Vishnu Reddy
