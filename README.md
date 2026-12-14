# Task 4 – TestNG

## Command to Execute

```bash
mvn clean test
```

## Question 1 – Custom Reports Using Listeners

- Open DemoQA Broken Links page.
- Identify all HTTP and HTTPS links.
- Validate links using `HttpURLConnection`.
- Display passed and failed links in the console.
- Implement a custom TestNG listener using `ITestListener`.
- Display test execution status using listener messages.

## Question 2 – Retry Failed Test Cases

- Implement retry logic using `IRetryAnalyzer`.
- Test 1 should pass on the first attempt.
- Test 2 should fail.
- Test 3 should fail on the first two attempts and pass on the third attempt.
- Display retry messages in the console.