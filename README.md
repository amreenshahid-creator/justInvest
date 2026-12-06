# justInvest

A prototype financial services application. The system implements role based access control (RBAC), secure password storage using the PBKDF2 hashing algorithm, user enrolment and authentication.

## Setup Instructions
1. Run `SampleUsers.java` to initialize sample users (Users are stored in passwd.txt)
2. Run `JustInvestApplication.java` or `./mvnw spring-boot:run` through terminal
3. Open http://localhost:8080/login

## Sample Users
Sample users were created in SampleUsers.java provided in the assignment details.

Each sample user has the password: `Sysc4810!`

| Name | Role |
| --- | --- |
| Sasha Kim | Client |
| Emery Blake | Client |
| Noor Abbasi | Premium Client |
| Zuri Adebayo | Premium Client |
| Mikael Chen | Financial Advisor |
| Jordan Riley | Financial Advisor |
| Ellis Nakamura | Financial Planner |
| Harper Diaz | Financial Planner |
| Alex Hayes | Teller |
| Adair Patel | Teller |

## Running Tests
There are multiple ways to run all the tests:
* Run `./mvnw test`
* View -> Tool Windows -> Maven -> test
* Run test classes directly through IntelliJ
