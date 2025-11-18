package _28424.q4;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== 28424 PROCUREMENT REPORT INPUT SYSTEM ===\n");

        System.out.print("Enter ID (>0): ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Organization Name: ");
        String orgName = sc.nextLine();

        System.out.print("Organization Address: ");
        String address = sc.nextLine();

        System.out.print("Organization Email: ");
        String email = sc.nextLine();

        System.out.print("Department Name: ");
        String deptName = sc.nextLine();

        System.out.print("Department Code (min 3 chars): ");
        String deptCode = sc.nextLine();

        System.out.print("Supplier Name: ");
        String supplierName = sc.nextLine();

        System.out.print("Supplier TIN (9 digits): ");
        String supplierTIN = sc.nextLine();

        System.out.print("Supplier Contact (10 digits): ");
        String contact = sc.nextLine();

        System.out.print("Product Name: ");
        String productName = sc.nextLine();

        System.out.print("Unit Price (>0): ");
        double unitPrice = sc.nextDouble();

        System.out.print("Quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        System.out.print("Purchase Order Number: ");
        String poNumber = sc.nextLine();

        System.out.print("Invoice Number: ");
        String invoiceNo = sc.nextLine();

        System.out.print("Invoice Amount: ");
        double invoiceAmount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Delivered By: ");
        String deliveredBy = sc.nextLine();

        System.out.print("Inspector Name: ");
        String inspectorName = sc.nextLine();

        System.out.print("Inspection Status (Passed/Failed): ");
        String status = sc.nextLine();

        System.out.print("Inspection Remarks: ");
        String remarks = sc.nextLine();

        System.out.print("Report Summary: ");
        String summary = sc.nextLine();

        // Build ProcurementReport using now for created/updated/dates as appropriate
        ProcurementReport report = new ProcurementReport(
                id, LocalDate.now(), LocalDate.now(),
                orgName, address, email,
                deptName, deptCode,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, LocalDate.now(),
                unitPrice * quantity,
                LocalDate.now(),
                deliveredBy, inspectorName, status, remarks,
                invoiceNo, invoiceAmount, LocalDate.now(),
                summary
        );

        // Echo inputs
        System.out.println("\n" + "=".repeat(50));
        System.out.println("INPUT SUMMARY");
        System.out.println("=".repeat(50));

        System.out.println("\n[Entity]");
        System.out.printf("ID: %d\n", id);
        System.out.printf("Created Date: %s\n", LocalDate.now());

        System.out.println("\n[Organization]");
        System.out.printf("Name: %s\n", orgName);
        System.out.printf("Address: %s\n", address);
        System.out.printf("Email: %s\n", email);

        System.out.println("\n[Department]");
        System.out.printf("Name: %s\n", deptName);
        System.out.printf("Code: %s\n", deptCode);

        System.out.println("\n[Supplier]");
        System.out.printf("Name: %s\n", supplierName);
        System.out.printf("TIN: %s\n", supplierTIN);
        System.out.printf("Contact: %s\n", contact);

        System.out.println("\n[Product]");
        System.out.printf("Name: %s\n", productName);
        System.out.printf("Unit Price: %.2f\n", unitPrice);
        System.out.printf("Quantity: %d\n", quantity);

        System.out.println("\n[Purchase Order]");
        System.out.printf("PO Number: %s\n", poNumber);

        System.out.println("\n[Invoice]");
        System.out.printf("Invoice No: %s\n", invoiceNo);
        System.out.printf("Invoice Amount: %.2f\n", invoiceAmount);

        System.out.println("\n[Delivery & Inspection]");
        System.out.printf("Delivered By: %s\n", deliveredBy);
        System.out.printf("Inspector: %s\n", inspectorName);
        System.out.printf("Status: %s\n", status);
        System.out.printf("Remarks: %s\n", remarks);

        System.out.println("\n[Report]");
        System.out.printf("Summary: %s\n", summary);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("CALCULATING TOTALS...");
        System.out.println("=".repeat(50));

        // Call procurement logic
        String result = report.calculateTotal();
        System.out.println("\n=== PROCUREMENT REPORT OUTPUT ===");
        System.out.println("28424:" + result);

        sc.close();

        System.out.println("\n>>> END OF EXECUTION [StudentID:28424] <<<");
    }
}
