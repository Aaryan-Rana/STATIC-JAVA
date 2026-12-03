public class InstanceInitializer {
    public static void main(String[] args) {
        System.out.println("Main Started");
        new Demo();
    }
}

class Demo{
    static {
        System.out.println("1. static block");}
        {
            System.out.println("2. Instance block");
        }
    Demo(){
        System.out.println("3. Constructor");
    }
}
