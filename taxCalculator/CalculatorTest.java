import java.util.Scanner;

public class CalculatorTest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please ennter your yearly salary: ");
        double yearlySalary = scanner.nextDouble();
        Calculator calc = new Calculator(yearlySalary);

        System.out.print("Please enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate take home income\nOption: ");
        int option = scanner.nextInt();

        scanner.close();

        switch(option) {
            case 1:
                System.out.println("Your tax deduction is: " + calc.calculateTax());
            case 2: 
                System.out.println("Your National Insurance deduction is: " + calc.calculateNI());
            case 3:
                System.out.println("Your take home income is: " + (yearlySalary - calc.calculateTax() - calc.calculateNI()));
        }

    }

}
