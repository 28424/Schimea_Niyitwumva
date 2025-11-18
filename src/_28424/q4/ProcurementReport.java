package _28424.q4;
import java.time.LocalDate;

public final class ProcurementReport extends Invoice {
    private LocalDate reportDate;
    private String summary;

    public ProcurementReport(int id, LocalDate createdDate, LocalDate updatedDate,
                             String orgName, String address, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, LocalDate orderDate, double totalAmount,
                             LocalDate deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             LocalDate reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact, productName, unitPrice, quantity, poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy, inspectorName, status, remarks, invoiceNo, invoiceAmount);
        this.reportDate = reportDate;
        this.summary = summary;
    }

    public String calculateTotal() {
        double calculatedTotal = getUnitPrice() * getQuantity();

        System.out.println("\n28424 - PROCUREMENT REPORT");
        System.out.println("=".repeat(50));
        System.out.println("Organization: 28424-" + getOrgName());
        System.out.println("Department: 28424-" + getDeptName());
        System.out.println("Supplier: 28424-" + getSupplierName());
        System.out.println("Supplier TIN: 28424-" + getSupplierTIN());
        System.out.println("Product: 28424-" + getProductName());
        System.out.println("Quantity: 28424-" + getQuantity());
        System.out.println("Unit Price: 28424-" + getUnitPrice());
        System.out.println("Calculated Total: 28424-" + calculatedTotal);
        System.out.println("PO Number: 28424-" + getPoNumber());
        System.out.println("Invoice No: 28424-" + getInvoiceNo());
        System.out.println("Invoice Amount: 28424-" + getInvoiceAmount());
        System.out.println("Inspection Status: 28424-" + getStatus());
        System.out.println("Summary: 28424-" + summary);
        System.out.println("Report Date: 28424-" + reportDate);
        System.out.println("=".repeat(50));
        return null;
    }
}