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

}
