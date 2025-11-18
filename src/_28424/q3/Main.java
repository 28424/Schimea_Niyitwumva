package _28424.q3;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== 28424 TAX RECORD INPUT SYSTEM ===");

        System.out.print("Enter ID (>0): ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Authority Name: ");
        String authorityName = sc.nextLine();

        System.out.print("Region: ");
        String region = sc.nextLine();

        System.out.print("Authority Email: ");
        String email = sc.nextLine();

        System.out.print("Tax Category Name: ");
        String categoryName = sc.nextLine();

        System.out.print("Tax Rate (e.g. 0.3 for 30%): ");
        double rate = sc.nextDouble();
        sc.nextLine();

        System.out.print("Tax Code: ");
        String code = sc.nextLine();

        System.out.print("Taxpayer TIN (9 digits): ");
        String tin = sc.nextLine();

        System.out.print("Taxpayer Name: ");
        String taxpayerName = sc.nextLine();

        System.out.print("Taxpayer Address: ");
        String address = sc.nextLine();

        System.out.print("Employer Name: ");
        String employerName = sc.nextLine();

        System.out.print("Employer TIN (9 digits): ");
        String employerTIN = sc.nextLine();

        System.out.print("Employer Contact (10 digits): ");
        String contact = sc.nextLine();

        System.out.print("Employee Name: ");
        String employeeName = sc.nextLine();

        System.out.print("Employee Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        System.out.print("Employee TIN (9 digits): ");
        String employeeTIN = sc.nextLine();

        System.out.print("Declaration Month: ");
        String declarationMonth = sc.nextLine();

        System.out.print("Total Income: ");
        double totalIncome = sc.nextDouble();
        sc.nextLine();

        System.out.print("Assessed Tax: ");
        double assessedTax = sc.nextDouble();
        sc.nextLine();

        System.out.print("Payment Amount: ");
        double paymentAmount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Receipt Number: ");
        String receiptNo = sc.nextLine();

        TaxRecord record = new TaxRecord(
                id, LocalDate.now(), LocalDate.now(),
                authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome,
                LocalDate.now(), assessedTax,
                LocalDate.now(), paymentAmount,
                receiptNo, assessedTax
        );

        System.out.println("\n" + "=".repeat(50));
        System.out.println("INPUT SUMMARY");
        System.out.println("=".repeat(50));

        System.out.println("\n[Entity]");
        System.out.printf("ID: %d\n", id);
        System.out.printf("Created Date: %s\n", LocalDate.now());

        System.out.println("\n[Tax Authority]");
        System.out.printf("Authority Name: %s\n", authorityName);
        System.out.printf("Region: %s\n", region);
        System.out.printf("Email: %s\n", email);

        System.out.println("\n[Tax Category]");
        System.out.printf("Name: %s\n", categoryName);
        System.out.printf("Rate: %.2f\n", rate);
        System.out.printf("Code: %s\n", code);

        System.out.println("\n[Taxpayer]");
        System.out.printf("TIN: %s\n", tin);
        System.out.printf("Name: %s\n", taxpayerName);
        System.out.printf("Address: %s\n", address);

        System.out.println("\n[Employer]");
        System.out.printf("Name: %s\n", employerName);
        System.out.printf("TIN: %s\n", employerTIN);
        System.out.printf("Contact: %s\n", contact);

        System.out.println("\n[Employee]");
        System.out.printf("Name: %s\n", employeeName);
        System.out.printf("Salary: %.2f\n", salary);
        System.out.printf("Employee TIN: %s\n", employeeTIN);

        System.out.println("\n[Declaration]");
        System.out.printf("Month: %s\n", declarationMonth);
        System.out.printf("Total Income: %.2f\n", totalIncome);

        System.out.println("\n[Assessment & Payment]");
        System.out.printf("Assessed Tax: %.2f\n", assessedTax);
        System.out.printf("Payment Amount: %.2f\n", paymentAmount);
        System.out.printf("Receipt No: %s\n", receiptNo);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("COMPUTING TAX...");
        System.out.println("=".repeat(50));

        String computedResult = record.computeTax();

        System.out.println("\n=== COMPUTED TAX RECORD (Student ID: 28424) ===");
        System.out.println("28424:" + computedResult);

        sc.close();

        System.out.println("\n>>> END OF EXECUTION [StudentID:28424] <<<");
    }
}
