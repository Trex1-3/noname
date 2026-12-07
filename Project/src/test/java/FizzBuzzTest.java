import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {

    @Test
    void testNormalNumber() {
        assertEquals("1", FizzBuzz.convert(1));
    }

    @Test
    void testMultipleOfThree() {
        assertEquals("Fizz", FizzBuzz.convert(3));
    }

    @Test
    void testMultipleOfFive() {
        assertEquals("Buzz", FizzBuzz.convert(5));
    }

    @Test
    void testMultipleOfBothThreeAndFive() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
    }

    @Test
    void testAnotherNormalNumber() {
        assertEquals("7", FizzBuzz.convert(7));
    }

    @Test
    void testAnotherMultipleOfThree() {
        assertEquals("9", FizzBuzz.convert(9));
    }

    @Test
    void testAnotherMultipleOfFive() {
        assertEquals("25", FizzBuzz.convert(25));
    }

    @Test
    void testAnotherMultipleOfBothThreeAndFive() {
        assertEquals("30", FizzBuzz.convert(30));
    }

    @Test
    void testNumber100() {
        assertEquals("Buzz", FizzBuzz.convert(100));
    }

}
