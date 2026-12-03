# Spring Boot Banking App

It's a banking app where you can make transactions
using multiple transaction methods, by sending money to other accounts.


## How to run

Java version needed-21. Spring Boot starts the project on port 8080.
Start the project in BankingApplication class.

## pom.xml

- spring-boot-starter-parent manages the versions of the Spring Boot libraries
- spring-boot-starter-webmvc is needed so the project starts a local server, in this case on port 8080, which allows me to make REST APIs
- spring-boot-starter-validation is needed so it validates data when there is input and so it can show the issue in the response
- lombok is needed so the code looks cleaner, so there is less boilerplate code
- spring-boot-maven-plugin packs not only the project code, but also all the project libraries in one .jar file, so it can be run outside of IntelliJ
- maven-compiler-plugin is needed so the project works with lombok


## Packages

I made the packages so it is easier to understand where everything stands.

- model - it holds the classes that describe the data (Account, Role, Transaction, TransactionType, User)
- service - it holds services - rules that the program must follow.
- exception - holds all the custom errors and the handler that turns errors into 404 and 400 responses.
- dto - holds the classes that carry data between the client and the server.
- controller - holds the classes that receive the requests and return JSON responses.


## Design decisions

BigDecimal was chosen over double because double can break the cents when adding numbers. Extra money can
appear or disappear, and that money does not belong to anyone.

With enum you can only choose from the given values. With String you could write anything, with any letters.

Lombok is used so there is less boilerplate code.
The fields are private because it is a bank, so the data can only be reached through the class methods
and there is no data leak.

Long was picked because Long can be null, so a new account has no id until it is set.
By default an account can not have an id before it is given one.

Transaction saves only the accountId, because only the number is needed, so unnecessary data is not leaked.

DTOs are used so the user can not add any amount of money to their own account.

## Endpoints

- POST /account - create an account
- GET /account/{id} - get an account by id
- GET /account/{id}/transactions - list the transactions of an account
- POST /transfer - send money from one account to another
- POST /account/{id}/deposit - add money to an account (not in the slides, see Flags)

## Progress

Done - models, services, DTOs, endpoints and validation.

## Flags

- Ids are numbers in order (Long) (1, 2, 3), so someone can guess the id of another account.
  - Suggested fix: use UUID as the id.
- There is no authorization, so anyone can see any account and send money from it.
  - Suggested fix: add login with Spring Security.
- Deposit was not originally in the slides, but it was added so the code is logical. Without it every account has 0 and 
- a transfer can not work.
- Deposit does not save a transaction, so it is not shown in the account transactions.
  - Suggested fix: deposit should also save a DEPOSIT transaction.


