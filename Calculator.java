public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {

        int product = Calculator.multiply(3, 43);

        Calculator calc = new Calculator();
        int sum = calc.add(23, 34);

        System.out.println("Product: " + product);
        System.out.println("Sum: " + sum);
    }
}