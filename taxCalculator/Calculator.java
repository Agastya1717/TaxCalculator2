import java.util.Scanner;

public class Calculator {

    private double yearlySalary;
    
    public Calculator(double yearlySalary) {
        this.yearlySalary = yearlySalary;
    }

    public double calculateTax() {
        if(yearlySalary <= 12570) {
            return 0;
        }
        if(yearlySalary > 12570 && yearlySalary <= 50270) {
            return (yearlySalary - 12570) * 0.2;
        }
        if(yearlySalary > 50270 && yearlySalary <= 125140) {
            return (yearlySalary - 50270)*0.4 + (50270 - 12570)*0.2;
        }
        if(yearlySalary > 125140) {
            return (yearlySalary - 125140)*0.45 + (125140 - 50270)*0.4 + (50270 - 12570)*0.2;
        }
        return 0;
    }

    public double calculateNI() {
        if(yearlySalary <= 12570) {
            return 0;
        }
        if(yearlySalary > 12570 && yearlySalary <= 50270) {
            return (yearlySalary - 12570)*0.08;
        }
        if(yearlySalary > 50270) {
            return (yearlySalary - 50270)*0.02 + (50270 - 12570)*0.08;
        }
        return 0;
    }

    public double calculateStudentLoan() {
        if(yearlySalary <= 25000) {
            return 0;
        }
        return (yearlySalary - 25000) * 0.09;
    }

    public double calculateTakeHomeIncomeWithLoan() {
        return yearlySalary - (calculateTax() + calculateNI() + calculateStudentLoan());
    }

    public double calculateTakeHomeIncomeWithoutLoan() {
        return yearlySalary - (calculateTax() + calculateNI());
    }

}
