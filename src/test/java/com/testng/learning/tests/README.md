# Task 3 – Question 1: Grouping Test Cases

## Maven Commands

### Smoke
```bash
mvn clean test "-Dtags=Smoke"
```

### Regression
```bash
mvn clean test "-Dtags=Regression"
```

### Functional
```bash
mvn clean test "-Dtags=Functional"
```

### Smoke + Regression
```bash
mvn clean test "-Dtags=Smoke,Regression"
```

### Exclude Regression
```bash
mvn clean test "-Dtags=!Regression"
```