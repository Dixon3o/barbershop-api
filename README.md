# Barbershop API
This is my personal project for testing Java skills I learned at college + to learn some new ones! Whole project is an API for making, updating and deleting appointments in a barbershop. (CRUD)

## What I used
* Java 17+
* SpringBoot
* Spring Security (JWT autentifikacija)
* PostgreSQL for DataBase 
* Maven, Postman 

## What I learned
* Working with Repository, Controller, Service architecture.
* Built a secure JWT-based authentication flow
* PostgreSQL (I worked with sqldeveloper at college so this took like a day to adapt)
* How to make a hashcode out of a password  
* Using Spring Data JPA for mapping object in relation data base
* RESTful design for CRUD endpoints operations
* Using @Transactional anotation
* Concurrency control, implementing pessimistic locking @Lock to prevent race conditions during appointments updating/creating
* SecurityContextHolder to securely identify the current user,preventing unauthorized access to sensitive account data
* GlobalExceptionHandler and how to make messages on Postman to look much cleaner
* WebSecurityConfig authorization (which role can do what)