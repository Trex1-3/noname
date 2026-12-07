## 5. JUnit Testing

### 5.1 Test Class Overview

The `FizzBuzzTest` class is used to test the `convert()` method in the `FizzBuzz` class. It uses JUnit 5 to verify that the program produces the expected output for different input numbers.

### 5.2 Imported Libraries

```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
```

- `@Test`: Identifies a method as a test case.
- `assertEquals()`: Compares the expected result with the actual result.

### 5.3 Test Case Explanation

The program contains nine test cases to check different conditions.

| No. | Test Method | Input | Expected Output |
|---:|---|---:|---|
| 1 | testNormalNumber() | 1 | "1" |
| 2 | testMultipleOfThree() | 3 | "Fizz" |
| 3 | testMultipleOfFive() | 5 | "Buzz" |
| 4 | testMultipleOfBothThreeAndFive() | 15 | "FizzBuzz" |
| 5 | testAnotherNormalNumber() | 7 | "7" |
| 6 | testAnotherMultipleOfThree() | 9 | "Fizz" |
| 7 | testAnotherMultipleOfFive() | 25 | "Buzz" |
| 8 | testAnotherMultipleOfBothThreeAndFive() | 30 | "FizzBuzz" |
| 9 | testNumber100() | 100 | "Buzz" |

### 5.4 Test Execution

Each test method calls `FizzBuzz.convert()` with an input number and uses `assertEquals()` to compare the expected output with the actual result.

For example:

```java
@Test
void testMultipleOfThree() {
    assertEquals("Fizz", FizzBuzz.convert(3));
}
```

This test verifies that the program returns "Fizz" when the input number is 3.

If the expected and actual results are equal, the test passes. Otherwise, the test fails.

### 5.5 Testing Summary

The `FizzBuzzTest` class contains nine test cases covering normal numbers, multiples of 3, multiples of 5, multiples of both 3 and 5, and the number 100.

JUnit testing helps verify the correctness of the program and ensures that the `convert()` method works according to the specified requirements.
