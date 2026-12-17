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
            return Math.round((yearlySalary - 12570) * 0.2 * 100.0) / 100.0;
        }
        if(yearlySalary > 50270 && yearlySalary <= 125140) {
            return Math.round(((yearlySalary - 50270)*0.4 + (50270 - 12570)*0.2) * 100.0) / 100.0;
        }
        if(yearlySalary > 125140) {
            return Math.round((yearlySalary - 125140)*0.45 + (125140 - 50270)*0.4 + (50270 - 12570)*0.2 * 100.0) / 100.0;
        }
        return 0;
    }


    public double calculateNI() {
        if(yearlySalary <= 12570) {
            return 0;
        }
        if(yearlySalary > 12570 && yearlySalary <= 50270) {
            return Math.round((yearlySalary - 12570)*0.08 * 100.0) / 100.0;
        }
        if(yearlySalary > 50270) {
            return Math.round((yearlySalary - 50270)*0.02 + (50270 - 12570)*0.08 * 100.0) / 100.0;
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

        return Math.round((yearlySalary - threshold) * rate * 100.0) / 100.0;
    }
    

    public double calculateTakeHomeIncomeWithLoan(int planNumber, double yearlyPensionAmount) {
        return Math.round((yearlySalary - (calculateTax() + calculateNI() + calculateStudentLoan(planNumber) - pensionContribution(yearlyPensionAmount))) * 100.0) / 100.0;
    }


    public double calculateTakeHomeIncomeWithoutLoan(double yearlyPensionAmount) {
        return Math.round((yearlySalary - (calculateTax() + calculateNI() - pensionContribution(yearlyPensionAmount))) * 100.0) / 100.0;
    }


    public double getMonthlyTakeHomeIncomeWithLoan(int planNumber, double yearlyPensionAmount) {
        return Math.round((calculateTakeHomeIncomeWithLoan(planNumber, yearlyPensionAmount) / 12) * 100.0) / 100.0;
    }


    public double getMonthlyTakeHomeIncomeWithoutLoan(double yearlyPensionAmount) {
        return Math.round((calculateTakeHomeIncomeWithoutLoan(yearlyPensionAmount) / 12) * 100.0) / 100.0;
    }

    
    public double pensionContribution(double yearlyPensionAmount){
        if(yearlySalary <= 12570) {
            return Math.round(yearlyPensionAmount * 100.0) / 100.0;
        }
        if(yearlySalary > 12570 && yearlySalary <= 50270) {
            return Math.round((yearlyPensionAmount + (yearlyPensionAmount * 0.2)) * 100.0) / 100.0;
        }
        if(yearlySalary > 50270 && yearlySalary <= 125140) {
            return Math.round((yearlyPensionAmount + (yearlyPensionAmount * 0.4)) * 100.0) / 100.0;
        }
        if(yearlySalary > 125140) {
            return Math.round((yearlyPensionAmount + (yearlyPensionAmount * 0.45)) * 100.0) / 100.0;
        }
        else {
            return Math.round(yearlyPensionAmount * 100.0) / 100.0;
        }
    }
}
