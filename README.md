# Employee Management System
SE423L Lab 11

Use JDK 17 or newer and Maven 3.9. Run these commands from the project root.

```sh
mvn clean
mvn compile
mvn test
mvn package
java -jar target/employee-management-1.0.jar
```

Annual salary equals twelve monthly payments before bonuses. The bonus uses one monthly payment as its base. Employees earning below Rs. 100,000 receive 10%. At or above that threshold they receive 15%. Bonuses round half up to two decimal places. Monthly pay must be positive.

GitHub Actions runs the Maven build on pushes and pull requests to main. The boundary test expects a Rs. 15,000 bonus at exactly Rs. 100,000. Changing the comparison from < to <= deliberately breaks this test for the recovery exercise.
