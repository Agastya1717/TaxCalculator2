import java.util.Scanner;

public class CalculatorTest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter your yearly salary: ");
        double yearlySalary = scanner.nextDouble();
        Calculator calc = new Calculator(yearlySalary);

        System.out.print("Please enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate Student Loan\n4. Calculate take home income\n5. Exit\nOption: ");
        int option = scanner.nextInt();


        while(option != 5) {
            switch(option) {
                case 1:
                    System.out.println("\nYour tax deduction is: £" + calc.calculateTax());
                    System.out.print("\nPlease enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate Student Loan\n4. Calculate take home income\n5. Exit\nOption: ");
                    option = scanner.nextInt();
                    break;
                case 2:
                    System.out.println("\nYour National Insurance deduction is: £" + calc.calculateNI());
                    System.out.print("\nPlease enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate Student Loan\n4. Calculate take home income\n5. Exit\nOption: ");
                    option = scanner.nextInt();
                    break;
                case 3:
                    System.out.println("\nYour Student Loan deduction is: £" + calc.calculateStudentLoan());
                    System.out.print("\nPlease enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate Student Loan\n4. Calculate take home income\n5. Exit\nOption: ");
                    option = scanner.nextInt();
                    break;
                case 4:
                    System.out.println("\nYour take home salary is going to be: £" + calc.calculateTakeHomeIncomeWithLoan());
                    System.out.print("\nPlease enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate Student Loan\n4. Calculate take home income\n5. Exit\nOption: ");
                    option = scanner.nextInt();
                    break;
                case 5:
                    System.out.println("\nThank you for using the tax calculator!");
                    break;
            }

        }

        scanner.close();
    }

}
