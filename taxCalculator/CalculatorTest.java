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
                    System.out.print("\nDo you have a student loan? (Yes/No): ");
                    String studentLoanChecker = scanner.next();

                    if(studentLoanChecker.equalsIgnoreCase("Yes")) {
                        System.out.println("\nYour student loan deduction is: £" + calc.calculateStudentLoan());

                    } else {
                        System.out.println("\nYour student loan deduction is: £0.00");
                    }

                    System.out.print("\nPlease enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate Student Loan\n4. Calculate take home income\n5. Exit\nOption: ");
                    option = scanner.nextInt();
                    break;
                case 4:
                    System.out.print("\nDo you have a student loan? (Yes/No): ");
                    studentLoanChecker = scanner.next();

                    if(studentLoanChecker.equalsIgnoreCase("Yes")) {
                        System.out.println("\nYour take home salary is going to be: £" + calc.calculateTakeHomeIncomeWithLoan());
                    } else {
                        System.out.println("\nYour take home salary is going to be: £" + calc.calculateTakeHomeIncomeWithoutLoan());
                    }

                    System.out.print("\nPlease enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate Student Loan\n4. Calculate take home income\n5. Exit\nOption: ");
                    option = scanner.nextInt();
                    break;
            }

        }
        System.out.println("\nThank you for using the calculator!");
        scanner.close();
    }

}
