# Employee Management System

Maven-based Java application that calculates employee annual salaries and salary bonuses.

## Bonus rules

- Below Rs. 100,000 per month: 10%
- Rs. 100,000 or more per month: 15%

## Run commands

```powershell
mvn clean
mvn compile
mvn test
mvn package
```

## CI/CD

The GitHub Actions workflow in `.github/workflows/maven-ci.yml` runs Maven verification for pushes and pull requests targeting `main`.
