# Spring Boot Banking App

It's a banking app where you can make transactions
using multiple transaction methods, by sending money to other accounts.


## How to run

Java version needed-21. Spring Boot starts the project on port 8080.
Start the project in BankingApplication class.

## pom.xml

- spring-boot-starter-parent manages the versions of the Spring Boot libraries
- spring-boot-starter-webmvc is needed so the project starts a local server, in this case on port 8080,
which allows me to make REST APIs
- spring-boot-starter-validation is needed so it validates data when there is input and so it can show the issue in the
response
- lombok is needed so the code looks cleaner, so there is less boilerplate code
- spring-boot-starter-webmvc-test is needed for tests outside the main project
- spring-boot-maven-plugin packs the entire project in one .jar file
- maven-compiler-plugin is needed so the project works with lombok


## Packages

I made the packages so it is easier to understand where everything stands.

- model - it holds the classes that describe the data (Account, Role, Transaction,
TransactionType, User)
- service - it holds services - rules that the program must follow.
- exception - holds all the custom errors.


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

## Progress

So far I have defined the main domain models, and written the logic of the service package.
Need to do- REST API endpoints, Create DTOs, and add basic validation to everything.
