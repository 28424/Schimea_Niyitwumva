package _28424.q6;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== 28424 PAYSLIP GENERATOR ===\n");

        System.out.print("Enter ID (>0): ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Organization Name: ");
        String orgName = sc.nextLine();

        System.out.print("Organization Code (>=3 chars): ");
        String orgCode = sc.nextLine();

        System.out.print("RSSB Number (8 digits): ");
        String rssbNumber = sc.nextLine();

        System.out.print("Organization Email: ");
        String email = sc.nextLine();

        System.out.print("Department Name: ");
        String deptName = sc.nextLine();

        System.out.print("Department Code (>=3 chars): ");
        String deptCode = sc.nextLine();

        System.out.print("Manager Name: ");
        String managerName = sc.nextLine();

        System.out.print("Employee ID (>=1000): ");
        int empID = sc.nextInt();
        sc.nextLine();

        System.out.print("Full Name: ");
        String fullName = sc.nextLine();

        System.out.print("Position: ");
        String position = sc.nextLine();

        System.out.print("Base Salary (>0): ");
        double baseSalary = sc.nextDouble();

        System.out.print("Registered with RSSB (true/false): ");
        boolean registered = sc.nextBoolean();

        System.out.print("Month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Year (>=2000): ");
        int year = sc.nextInt();
        sc.nextLine();

        System.out.print("Start Date (YYYY-MM-DD): ");
        LocalDate startDate = LocalDate.parse(sc.nextLine());

        System.out.print("End Date (YYYY-MM-DD): ");
        LocalDate endDate = LocalDate.parse(sc.nextLine());

        System.out.print("Basic Pay: ");
        double basicPay = sc.nextDouble();

        System.out.print("Transport Allowance: ");
        double transport = sc.nextDouble();

        System.out.print("Housing Allowance: ");
        double housing = sc.nextDouble();

        double expectedRssb = basicPay * 0.05;
        System.out.println("* RSSB auto-check: 5% of Basic Pay = " + expectedRssb);

        System.out.print("RSSB Contribution (must equal 5% Basic Pay): ");
        double rssbContr = sc.nextDouble();

        System.out.print("PAYE Tax: ");
        double paye = sc.nextDouble();

        System.out.print("Loan Deduction: ");
        double loan = sc.nextDouble();

        System.out.print("Overtime Hours: ");
        double overtimeHours = sc.nextDouble();

        System.out.print("Overtime Rate: ");
        double overtimeRate = sc.nextDouble();

        System.out.print("Bonus: ");
        double bonus = sc.nextDouble();

        System.out.print("Gross Salary: ");
        double gross = sc.nextDouble();

        System.out.print("Total Deductions: ");
        double totalDeductions = sc.nextDouble();

        System.out.print("Net Salary: ");
        double netSalary = sc.nextDouble();
        sc.nextLine();

        System.out.print("Payslip Number: ");
        String payslipNumber = sc.nextLine();

        System.out.print("Issue Date (YYYY-MM-DD): ");
        LocalDate issueDate = LocalDate.parse(sc.nextLine());

        Payslip payslip = new Payslip(
                id, LocalDate.now(), LocalDate.now(),
                orgName, orgCode, rssbNumber, email,
                deptName, deptCode, managerName,
                empID, fullName, position, baseSalary, registered,
                month, year, startDate, endDate,
                basicPay, transport, housing,
                rssbContr, paye, loan,
                overtimeHours, overtimeRate, bonus,
                gross, totalDeductions, netSalary,
                payslipNumber, issueDate
        );

        // ==== INPUT SUMMARY ====
        System.out.println("\n" + "=".repeat(50));
        System.out.println("INPUT SUMMARY");
        System.out.println("=".repeat(50));

        System.out.println("\n[Entity]");
        System.out.printf("ID: %d\n", id);
        System.out.printf("Created Date: %s\n", LocalDate.now());

        System.out.println("\n[Organization]");
        System.out.printf("Name: %s\n", orgName);
        System.out.printf("Code: %s\n", orgCode);
        System.out.printf("RSSB Number: %s\n", rssbNumber);
        System.out.printf("Email: %s\n", email);

        System.out.println("\n[Department]");
        System.out.printf("Name: %s\n", deptName);
        System.out.printf("Code: %s\n", deptCode);
        System.out.printf("Manager: %s\n", managerName);

        System.out.println("\n[Employee]");
        System.out.printf("Employee ID: %d\n", empID);
        System.out.printf("Full Name: %s\n", fullName);
        System.out.printf("Position: %s\n", position);
        System.out.printf("Base Salary: %.2f\n", baseSalary);
        System.out.printf("RSSB Registered: %b\n", registered);

        System.out.println("\n[Payroll Period]");
        System.out.printf("Month: %d\n", month);
        System.out.printf("Year: %d\n", year);
        System.out.printf("Start Date: %s\n", startDate);
        System.out.printf("End Date: %s\n", endDate);

        System.out.println("\n[Salary Structure]");
        System.out.printf("Basic Pay: %.2f\n", basicPay);
        System.out.printf("Transport Allowance: %.2f\n", transport);
        System.out.printf("Housing Allowance: %.2f\n", housing);

        System.out.println("\n[Contributions & Deductions]");
        System.out.printf("RSSB Contribution: %.2f\n", rssbContr);
        System.out.printf("PAYE Tax: %.2f\n", paye);
        System.out.printf("Loan Deduction: %.2f\n", loan);

        System.out.println("\n[Overtime & Bonus]");
        System.out.printf("Overtime Hours: %.2f\n", overtimeHours);
        System.out.printf("Overtime Rate: %.2f\n", overtimeRate);
        System.out.printf("Bonus: %.2f\n", bonus);

        System.out.println("\n[Summary]");
        System.out.printf("Gross Salary: %.2f\n", gross);
        System.out.printf("Total Deductions: %.2f\n", totalDeductions);
        System.out.printf("Net Salary: %.2f\n", netSalary);

        System.out.println("\n[Payslip]");
        System.out.printf("Payslip Number: %s\n", payslipNumber);
        System.out.printf("Issue Date: %s\n", issueDate);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("GENERATING PAYSLIP...");
        System.out.println("=".repeat(50));

        // business logic
        String result = payslip.generatePayslip();
        System.out.println("\n=== PAYSLIP OUTPUT ===");
        System.out.println("28424:" + result);

        sc.close();

        System.out.println("\n>>> END OF EXECUTION [StudentID:28424] <<<");
    }
}
