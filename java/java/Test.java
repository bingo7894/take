public class Test{
    public static void main(String[] args) {
        Test test = new Test();
        Test test2 = new Test();
        Test test3 = new Test();
        System.out.println("Hello World");
        test.method2();
        System.out.println(test);
        System.out.println(test2);
        System.out.println(test3);
    }

    public void method2(){
        System.out.println("Hello Method");
    }
}