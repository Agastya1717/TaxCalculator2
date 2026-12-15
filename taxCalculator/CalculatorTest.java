import java.util.Scanner;

public class CalculatorTest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter your yearly salary: £");
        double yearlySalary = scanner.nextDouble();
        
        Calculator calc = new Calculator(yearlySalary);

        System.out.print("\nPlease enter your yearly pension contribution: £");
        double yearlyPensionAmount = scanner.nextDouble();

        System.out.print("Please enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate Student Loan\n4. Calculate take home income\n5. Calculate monthly take home income\n6. Calculate Pension Contribution and Relief\n7. Exit\nOption: ");
        int option = scanner.nextInt();


        while(option != 7) {
            switch(option) {
                case 1:
                    System.out.println("\nYour tax deduction is: £" + calc.calculateTax());
                    System.out.print("\nPlease enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate Student Loan\n4. Calculate take home income\n5. Calculate monthly take home income\n6. Calculate Pension Contribution and Relief\n7. Exit\nOption: ");
                    option = scanner.nextInt();
                    break;
                case 2:
                    System.out.println("\nYour National Insurance deduction is: £" + calc.calculateNI());
                    System.out.print("\nPlease enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate Student Loan\n4. Calculate take home income\n5. Calculate monthly take home income\n6. Calculate Pension Contribution and Relief\n7. Exit\nOption: ");
                    option = scanner.nextInt();
                    break;
                case 3:
                    System.out.print("\nDo you have a student loan? (Yes/No): ");
                    String studentLoanChecker = scanner.next();

                    if(studentLoanChecker.equalsIgnoreCase("Yes")) {
                        System.out.print("\nPlease enter your student loan plan number (1, 2, 3, 4, or 5): ");
                         int planNumber = scanner.nextInt();

                        System.out.println("\nYour student loan deduction is: £" + calc.calculateStudentLoan(planNumber));
                    } else {
                        System.out.println("\nYour student loan deduction is: £0.00");
                    }

                    System.out.print("\nPlease enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate Student Loan\n4. Calculate take home income\n5. Calculate monthly take home income\n6. Calculate Pension Contribution and Relief\n7. Exit\nOption: ");
                    option = scanner.nextInt();
                    break;
                case 4:
                    System.out.print("\nDo you have a student loan? (Yes/No): ");
                    studentLoanChecker = scanner.next();

                    if(studentLoanChecker.equalsIgnoreCase("Yes")) {
                        System.out.print("\nPlease enter your student loan plan number (1, 2, 3, 4, or 5): ");
                        planNumber = scanner.nextInt();

                        System.out.println("\nYour take home salary is going to be: £" + calc.calculateTakeHomeIncomeWithLoan(planNumber));
                    } else {
                        System.out.println("\nYour take home salary is going to be: £" + calc.calculateTakeHomeIncomeWithoutLoan());
                    }

                    System.out.print("\nPlease enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate Student Loan\n4. Calculate take home income\n5. Calculate monthly take home income\n6. Calculate Pension Contribution and Relief\n7. Exit\nOption: ");
                    option = scanner.nextInt();
                    break;
                case 5:
                    System.out.print("\nDo you have a student loan? (Yes/No): ");
                    studentLoanChecker = scanner.next();

                    if(studentLoanChecker.equalsIgnoreCase("Yes")) {
                        System.out.print("\nPlease enter your student loan plan number (1, 2, 3, 4, or 5): ");
                        planNumber = scanner.nextInt(); 

                        System.out.println("\nYour monthly take home salary is going to be: £" + calc.getMonthlyTakeHomeIncomeWithLoan(planNumber));
                    } else {
                        System.out.println("\nYour monthly take home salary is going to be: £" + calc.getMonthlyTakeHomeIncomeWithoutLoan());
                    }

                    System.out.print("\nPlease enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate Student Loan\n4. Calculate take home income\n5. Calculate monthly take home income\n6. Calculate Pension Contribution and Relief\n7. Exit\nOption: ");
                    option = scanner.nextInt();
                    break;
                case 6:
                    System.out.println("\nYour pension contribution is: £" + calc.pensionContribution(yearlyPensionAmount) + " (£" + (calc.pensionContribution(yearlyPensionAmount) - yearlyPensionAmount) + " relief)");
                    System.out.print("\nPlease enter your requirements: \n1. Calculate Tax\n2. Calculate National Insurance\n3. Calculate Student Loan\n4. Calculate take home income\n5. Calculate monthly take home income\n6. Calculate Pension Contribution and Relief\n7. Exit\nOption: ");
                    option = scanner.nextInt();
                    break;
            }

        }
        System.out.println("\nThank you for using the calculator!");
        scanner.close();
    }

}
