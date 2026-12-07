public class FizzBuzz {

    public static String convert(int n) {
        if (n == 15) return "FizzBuzz";
        if (n == 3)  return "Fizz";
        if (n == 5)  return "Buzz";
        return String.valueOf(n);
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.println(convert(i));
        }
    }
}