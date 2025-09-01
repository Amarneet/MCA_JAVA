package variable;

public class LongToFloatCheck {
    public static void main(String[] args) {
        long longValue = 9223372036854775807L; // Long.MAX_VALUE
        float floatValue = longValue;

        System.out.println("Long value: " + longValue);
        System.out.println("Float value: " + floatValue);

        if ((long) floatValue == longValue) {
            System.out.println("The long value can be accurately stored in a float.");
        } else {
            System.out.println("The long value cannot be accurately stored in a float.");
        }
    }
}
