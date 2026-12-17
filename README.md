# Tax Calculator

## Quick Summary
This is my first ever project using GitHub independently. I am implementing a tax calculator that takes into account the different tax brackets, different National Insurance payments, and student loan payments to then return the take-home income. I am using Java for the program, utilizing the object-oriented programming skills I have learnt in the first semester of my Computer Science degree.

## Different Functions and Details
- **CalculateTax()** - Upcoming - Returns tax deductions, using different tax brackets
- **CalculateNI()** - Upcoming - Returns NI deductions, using different payment rates
- **CalculateStudentLoan()** - Upcoming - Returns Student Loan deductions, using different payment plans
- **TakeHomeYearly()** - Upcoming - Returns take-home income per year after deductions
- **TakeHomeMonthly()** - Upcoming - Returns take-home income per month after deductions
- **PensionContribution** - Upcoming - Allows tax free pension contributions

## Update Log

### Update 1: 10/12/26 ###
- Implemented CalculateTax() - Returning tax deduction
- Implemented CalculateNI() - Return NI deduction
- Implemented basic user menu using switch statement

### Update 2: 11/12/26 ###
- Implemented CalculateStudentLoan() - Returning deductions for student loan
- Implemented CalculateTakeHomeIncomeWithLoan - Returning take-home income with a loan
- Implemented CalculateTakeHomeIncomeWithoutLoan - Returning take-home income without a loan
- Fixed error causing NI deductions being too large
- Improved basic user menu using Exit option and making a continuous loop

### Update 3: 12/12/26 ##
- Implemented feature allowing toggle of Student Loan deductions
- Fixed error causing thank you message not being displayed
- Implemented spacing for cleaner user menu

### Update 4: 13/12/26 ###
- Implemented TakeHomeMonthly() - Returning aaverage take-home income per month
- Implemented different plans for student loan payments
- Implemented choice of plan in user menu 
- Implemented new choice of monthly income in user menu 
- Switched from switch statements to IF statements in StudentLoanDeductions() to implement integer plan numbers

### Update 5: 15/12/26 ###
- Implemented PensionContribution() - Allowing for pension contribution to be seen with tax relief 
- Implemented choice of pension contribution is user menu 
- Fixed bug requesting student loan plan even when student loan was denied
- Fixed bug causing decimal places more than 2 decimal places

### Update 6: 17/12/26 ###
- Fixed take home income not adjusting to pension contribution
