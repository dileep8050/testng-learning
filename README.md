# Task 3 – TestNG

## Question 1 – Grouping Test Cases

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

## Question 2 – Data-Driven Testing using @DataProvider

**TestNG Group:** `data`

### Maven Command
```bash
mvn clean test "-Dtags=data"
```

## Question 3 – Test Dependency Management

**TestNG Group:** `depends`

### Maven Command
```bash
mvn clean test "-Dtags=depends"
```

### Test Execution Sequence
1. Verify Page Title
2. Add New Record to Web Table
3. Verify Latest Added Record