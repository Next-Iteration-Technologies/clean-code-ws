public class FizzBuzz {
    public String run(int value) {
        if(isMultipleOfThree(value)) {
            return "Fizz";
        }
        return String.valueOf(value);
    }

    private static boolean isMultipleOfThree(int value) {
        return value % 3 == 0;
    }
}
