package _28424.q3;
import java.time.LocalDate;

public final class TaxRecord extends Payment {
    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                     String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     LocalDate assessmentDate, double assessedTax,
                     LocalDate paymentDate, double paymentAmount,
                     String receiptNo, double totalTax) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code,
                tin, taxpayerName, address, employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome, assessmentDate, assessedTax, paymentDate, paymentAmount);
        this.receiptNo = receiptNo;
        this.totalTax = totalTax;
    }

    public String computeTax() {
        double credits = 30000; // Tax credits
        double computedTax = (getSalary() * getRate()) - credits;

        System.out.println("\n28424 - TAX RECORD");
        System.out.println("=".repeat(50));
        System.out.println("Receipt No: 28424-" + receiptNo);
        System.out.println("Taxpayer: 28424-" + getTaxpayerName());
        System.out.println("TIN: 28424-" + getTin());
        System.out.println("Employee: 28424-" + getEmployeeName());
        System.out.println("Salary: 28424-" + getSalary());
        System.out.println("Tax Rate: 28424-" + (getRate() * 100) + "%");
        System.out.println("Tax Credits: 28424-" + credits);
        System.out.println("Computed Tax: 28424-" + computedTax);
        System.out.println("Total Tax Paid: 28424-" + totalTax);
        System.out.println("Month: 28424-" + getDeclarationMonth());
        System.out.println("=".repeat(50));
        return null;
    }
}