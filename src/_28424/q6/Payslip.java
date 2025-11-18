package _28424.q6;
import java.time.LocalDate;

public final class Payslip extends Payroll {
    private String payslipNumber;
    private LocalDate issueDate;

    public Payslip(int id, LocalDate createdDate, LocalDate updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, LocalDate startDate, LocalDate endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary,
                   String payslipNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus, grossSalary, totalDeductions, netSalary);
        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }

    public String generatePayslip() {
        double overtimePay = getOvertimeHours() * getOvertimeRate();
        double calculatedGross = getBasicPay() + getTransportAllowance() + getHousingAllowance() + overtimePay + getBonus();
        double calculatedDeductions = getRssbContribution() + getPayeTax() + getLoanDeduction();
        double calculatedNet = calculatedGross - calculatedDeductions;

        System.out.println("\n28424 - PAYSLIP");
        System.out.println("=".repeat(60));
        System.out.println("Payslip Number: 28424-" + payslipNumber);
        System.out.println("Organization: 28424-" + getOrgName());
        System.out.println("RSSB Number: 28424-" + getRssbNumber());
        System.out.println("Department: 28424-" + getDeptName());
        System.out.println("=".repeat(60));
        System.out.println("Employee ID: 28424-" + getEmployeeID());
        System.out.println("Full Name: 28424-" + getFullName());
        System.out.println("Position: 28424-" + getPosition());
        System.out.println("RSSB Registered: 28424-" + (isRssbRegistered() ? "Yes" : "No"));
        System.out.println("=".repeat(60));
        System.out.println("Period: 28424-" + getMonth() + "/" + getYear());
        System.out.println("From: 28424-" + getStartDate() + " To: 28424-" + getEndDate());
        System.out.println("=".repeat(60));
        System.out.println("EARNINGS:");
        System.out.println("  Basic Pay: 28424-" + getBasicPay());
        System.out.println("  Transport Allowance: 28424-" + getTransportAllowance());
        System.out.println("  Housing Allowance: 28424-" + getHousingAllowance());
        System.out.println("  Overtime (" + getOvertimeHours() + " hrs @ " + getOvertimeRate() + "): 28424-" + overtimePay);
        System.out.println("  Bonus: 28424-" + getBonus());
        System.out.println("  GROSS SALARY: 28424-" + calculatedGross);
        System.out.println("=".repeat(60));
        System.out.println("DEDUCTIONS:");
        System.out.println("  RSSB Contribution (5%): 28424-" + getRssbContribution());
        System.out.println("  PAYE Tax: 28424-" + getPayeTax());
        System.out.println("  Loan Deduction: 28424-" + getLoanDeduction());
        System.out.println("  TOTAL DEDUCTIONS: 28424-" + calculatedDeductions);
        System.out.println("=".repeat(60));
        System.out.println("NET SALARY: 28424-" + calculatedNet);
        System.out.println("Issue Date: 28424-" + issueDate);
        System.out.println("=".repeat(60));
        return null;
    }
}