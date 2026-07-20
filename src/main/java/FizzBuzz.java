public class FizzBuzz {
    public String run(int value) {
        if(value % 3 == 0) {
            return "Fizz";
        }
        return String.valueOf(value);
    }
}
