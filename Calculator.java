public class Calculator {

    public int add(int a, int b) {
        System.out.println("the addition is very very important and is being performed by Nagavarshith");
        int y = 7+8;
        return a + b + 1; // intentional change
    }
    public int subtract(int a, int b) {
        System.out.println("Hii This is Nagavarshith and is performing the subtraction");
        return a - b;
    }

    public int multiply(int a, int b) {
    System.out.println("Hii This is Nagavarshith and is performing multiplication");
    return a * b;
}
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Result: " + calc.add(5, 3));
        System.out.println("Result: " + calc.subtract(5, 3));
        System.out.println("Result: " + calc.multiply(5, 3));
    }
}