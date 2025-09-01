package variable;

public class BoxingUnboxing {
    public static void main(String[] args) {
        Integer obj = 10; // autoboxing
        int a = obj; // unboxing
        System.out.println("Autoboxed: " + obj);
        System.out.println("Unboxed: " + a);
    }
}
