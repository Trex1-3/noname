FizzBuzz Program Documentation

1. Project Overview

FizzBuzz is a simple Java program developed as part of the Software Engineering course. The program checks numbers from 1 to 100 and displays different outputs based on specific conditions.

The program displays "Fizz" for numbers divisible by 3, "Buzz" for numbers divisible by 5, and "FizzBuzz" for numbers divisible by both 3 and 5. If a number does not meet any of these conditions, the program displays the original number.

2. Program Requirements

The program follows these requirements:

Display numbers from 1 to 100.

Display "Fizz" when a number is divisible by 3.

Display "Buzz" when a number is divisible by 5.

Display "FizzBuzz" when a number is divisible by both 3 and 5.

Display the original number when none of the conditions are met.

3. Program Workflow

The program works as follows:

Start the program using the main() method.

Initialize the variable i with the value 1.

Use a for loop to process numbers from 1 to 100.

Pass each number to the convert() method.

Check the number against the specified conditions.

Return the appropriate result.

Display the result using System.out.println().

Repeat until all numbers from 1 to 100 have been processed.

4. Code Explanation

4.1 Class FizzBuzz

public class FizzBuzz {

This statement declares a public class named FizzBuzz. It contains the methods used in the program.

4.2 Method convert(int n)

public static String convert(int n) {
    if (n % 15 == 0) return "FizzBuzz";
    if (n % 3 == 0)  return "Fizz";
    if (n % 5 == 0)  return "Buzz";
    return String.valueOf(n);
}

The convert() method receives an integer n and returns a String based on the following conditions:

n % 15 == 0: Checks whether the number is divisible by 15. If true, it returns "FizzBuzz".

n % 3 == 0: Checks whether the number is divisible by 3. If true, it returns "Fizz".

n % 5 == 0: Checks whether the number is divisible by 5. If true, it returns "Buzz".

String.valueOf(n): Converts the original integer into a String if none of the conditions are met.

The condition for 15 must be checked first because numbers divisible by 15 are also divisible by both 3 and 5.

4.3 Method main(String[] args)

public static void main(String[] args) {
    for (int i = 1; i <= 100; i++) {
        System.out.println(convert(i));
    }
}

The main() method is the starting point of the program. It uses a for loop to process numbers from 1 to 100.

int i = 1: Initializes the counter at 1.

i <= 100: Continues the loop while the number is not greater than 100.

i++: Increases the counter by 1 after each iteration.

System.out.println(convert(i)): Calls the convert() method and displays its result on a new line.

5. Example of Program Output

The following table shows some examples of the program's results.

Input

Output

1

1

3

Fizz

5

Buzz

9

Fizz

10

Buzz

15

FizzBuzz

20

Buzz

30

FizzBuzz

6. Expected Output

When the program runs, it displays the results for numbers 1 to 100. The first 15 lines look like this:

1
2
Fizz
4
Buzz
Fizz
7
8
Fizz
Buzz
11
Fizz
13
14
FizzBuzz

The program continues until it processes number 100.

7. Summary

The FizzBuzz program demonstrates basic Java programming concepts, including classes, methods, conditional statements, loops, and data type conversion.

The program separates number checking into the convert() method and uses the main() method to control the loop and display results. This structure also makes the convert() method suitable for unit testing with JUnit.
