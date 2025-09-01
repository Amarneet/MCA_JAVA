package variable;

public class MemoryAllocation {
    public static void main(String[] args) {
        int primitive = 100;
        int[] reference = new int[3];
        reference[0] = 10;
        reference[1] = 20;
        reference[2] = 30;

        System.out.println("Primitive: " + primitive);
        for (int val : reference)
            System.out.println("Reference: " + val);
    }
}
