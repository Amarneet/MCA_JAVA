package variable;

public class instancestatic {
    static int staticVar = 10;
    int instanceVar = 20;

    public static void main(String[] args) {
        instancestatic obj1 = new instancestatic();
        instancestatic obj2 = new instancestatic();
        obj1.staticVar = 30;
        obj1.instanceVar = 40;

        System.out.println("obj2 staticVar: " + obj2.staticVar);
        System.out.println("obj2 instanceVar: " + obj2.instanceVar);
    }
}
