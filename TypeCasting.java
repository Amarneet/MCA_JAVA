package variable;

public class TypeCasting {
    public static void main(String[] args) {
        int a = 100;
        double d = a; // implicit
        System.out.println("Implicit: " + d);

        double x = 99.99;
        int y = (int) x; // explicit
        System.out.println("Explicit: " + y);
    }
}
