package variable;

public class OverflowDemo {
    public static void main(String[] args) {
        int max = Integer.MAX_VALUE;
        System.out.println("Max: " + max);
        int result = max + 1;
        System.out.println("Overflow: " + result);
    }
}
