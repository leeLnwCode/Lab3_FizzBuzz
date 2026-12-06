package Lab3_FizzBuzz.Project;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FizzBuzzTest {

    FizzBuzz fb = new FizzBuzz();

    @Test
    public void testNormalNumber() {
        assertEquals("1", fb.convert(1));
        assertEquals("2", fb.convert(2));
        assertEquals("4", fb.convert(4));
        assertEquals("98", fb.convert(98));
    }

    @Test
    public void testMultipleOfThree() {
        assertEquals("Fizz", fb.convert(3));
        assertEquals("Fizz", fb.convert(6));
        assertEquals("Fizz", fb.convert(99));
    }

    @Test
    public void testMultipleOfFive() {
        assertEquals("Buzz", fb.convert(5));
        assertEquals("Buzz", fb.convert(10));
        assertEquals("Buzz", fb.convert(100));
    }

    @Test
    public void testMultipleOfThreeAndFive() {
        assertEquals("FizzBuzz", fb.convert(15));
        assertEquals("FizzBuzz", fb.convert(30));
        assertEquals("FizzBuzz", fb.convert(90));
    }
}
