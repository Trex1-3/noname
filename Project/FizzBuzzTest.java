### 4.4 JUnit Test Class (FizzBuzzTest)

The `FizzBuzzTest` class is used to test the functionality of the `convert()` method in the `FizzBuzz` class. It uses JUnit 5 to verify that the program returns the correct output for different input numbers.

The test class imports the following libraries:

```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
```

- `@Test`: Identifies a method as a test case that JUnit should execute.
- `assertEquals()`: Compares the expected result with the actual result returned by the method.

**Test Case Explanations**

The program contains nine test cases:

| Test Method | Input | Expected Output | Description |
|---|---:|---|---|
| `testNormalNumber()` | 1 | "1" | Tests a normal number. |
| `testMultipleOfThree()` | 3 | "Fizz" | Tests a number divisible by 3. |
| `testMultipleOfFive()` | 5 | "Buzz" | Tests a number divisible by 5. |
| `testMultipleOfBothThreeAndFive()` | 15 | "FizzBuzz" | Tests a number divisible by both 3 and 5. |
| `testAnotherNormalNumber()` | 7 | "7" | Tests another normal number. |
| `testAnotherMultipleOfThree()` | 9 | "Fizz" | Tests another multiple of 3. |
| `testAnotherMultipleOfFive()` | 25 | "25" | Tests another multiple of 5. |
| `testAnotherMultipleOfBothThreeAndFive()` | 30 | "30" | Tests another multiple of both 3 and 5. |
| `testNumber100()` | 100 | "Buzz" | Tests the upper boundary of the main program's range. |

**How the Tests Work**

Each test method calls `FizzBuzz.convert()` with a specific input number. The `assertEquals()` method then compares the expected output with the actual output.

For example:

```java
@Test
void testMultipleOfThree() {
    assertEquals("Fizz", FizzBuzz.convert(3));
}
```

This test checks whether the `convert()` method returns "Fizz" when the input is 3. If the actual result matches the expected result, the test passes. Otherwise, the test fails.

**Summary**

The `FizzBuzzTest` class contains nine test cases covering normal numbers, multiples of 3, multiples of 5, multiples of both 3 and 5, and the number 100. These tests help verify the correctness of the `convert()` method and identify errors in the program's logic.
