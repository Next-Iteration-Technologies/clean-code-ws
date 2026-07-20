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
}
