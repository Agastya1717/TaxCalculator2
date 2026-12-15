import java.math.BigDecimal;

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


    public double calculateStudentLoan(int planNumber) {
        double threshold;
        double rate = 0.09;

        switch (planNumber) {
            case 1:
                threshold = 26900;
                break;
            case 2:
                threshold = 29385;
                break;
            case 3:
                threshold = 21000;
                rate = 0.06;
                break;
            case 4:
                threshold = 33795;
                break;
            case 5:
                threshold = 25000;
                break;
            default:
                return 0.0;
        }

        if (yearlySalary <= threshold) {
            return 0.0;
        }

        return (yearlySalary - threshold) * rate;
    }
    

    public double calculateTakeHomeIncomeWithLoan(int planNumber) {
        return yearlySalary - (calculateTax() + calculateNI() + calculateStudentLoan(planNumber));
    }


    public double calculateTakeHomeIncomeWithoutLoan() {
        return yearlySalary - (calculateTax() + calculateNI());
    }


    public double getMonthlyTakeHomeIncomeWithLoan(int planNumber) {
        return Math.round((calculateTakeHomeIncomeWithLoan(planNumber) / 12) * 100.0) / 100.0;
    }


    public double getMonthlyTakeHomeIncomeWithoutLoan() {
        return Math.round((calculateTakeHomeIncomeWithoutLoan() / 12) * 100.0) / 100.0;
    }

    
    public double pensionContribution(double yearlyPensionAmount){
        if(yearlySalary <= 12570) {
            return yearlyPensionAmount;
        }
        if(yearlySalary > 12570 && yearlySalary <= 50270) {
            return yearlyPensionAmount + (yearlyPensionAmount * 0.2);
        }
        if(yearlySalary > 50270 && yearlySalary <= 125140) {
            return yearlyPensionAmount + (yearlyPensionAmount * 0.4);
        }
        if(yearlySalary > 125140) {
            return yearlyPensionAmount + (yearlyPensionAmount * 0.45);
        }
        else {
            return yearlyPensionAmount;
        }
    }
}
