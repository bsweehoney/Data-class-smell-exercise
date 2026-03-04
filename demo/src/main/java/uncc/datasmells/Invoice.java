package uncc.datasmells;

public class Invoice {

    private final String invoiceId;
    private final Order order;
    private final double taxRate;
    private final double discount;

    public Invoice(final String invoiceId,
                   final Order order,
                   final double taxRate,
                   final double discount) {
        this.invoiceId = invoiceId;
        this.order = order;
        this.taxRate = taxRate;
        this.discount = discount;
    }

    public String getInvoiceId() { return invoiceId; }

    public double calculateFinalAmount() {
        double totalWithTax = order.calculateTotalWithTax(taxRate);
        return totalWithTax - discount;
    }

    public void printSummary() {
        System.out.println("\nINVOICE ID: " + invoiceId);
        System.out.println("Final Amount (with tax & discount): $" + calculateFinalAmount());
    }
}