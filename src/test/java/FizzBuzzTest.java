import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {
    @Test
    void shouldBe1when1() {
        FizzBuzz fizzBuzz = new FizzBuzz();
        String result = fizzBuzz.run(1);
        assertEquals("1", result);
    }

    @Test
    void shouldBe2when2() {
        FizzBuzz fizzBuzz = new FizzBuzz();
        String result = fizzBuzz.run(2);
        assertEquals("2", result);
    }

    @Nested
    class MultipleOfThree {
        @Test
        void shouldBeFizzwhen3() {
            FizzBuzz fizzBuzz = new FizzBuzz();
            String result = fizzBuzz.run(3);
            assertEquals("Fizz", result);
        }

        @Test
        void shouldBeFizzwhen6() {
            FizzBuzz fizzBuzz = new FizzBuzz();
            String result = fizzBuzz.run(6);
            assertEquals("Fizz", result);
        }
    }
}
