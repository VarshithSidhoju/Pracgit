public class Calculator {

    public int add(int a, int b) {
        System.out.println("Adding numbers");
        return a + b;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.add(5, 3));
    }
}