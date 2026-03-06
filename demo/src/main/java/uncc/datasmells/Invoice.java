package uncc.datasmells;

public class Invoice {

    private String invoiceId;
    private Order order;
    private double taxRate;
    private double discount;

    public Invoice(String invoiceId, Order order, double taxRate, double discount) {
        if (invoiceId == null || invoiceId.isBlank()) {
            throw new IllegalArgumentException("Invoice ID cannot be empty");
        }

        this.invoiceId = invoiceId;
        this.order = order;
        setTaxRate(taxRate);
        setDiscount(discount);
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getDiscount() {
        return discount;
    }

    public void setTaxRate(double taxRate) {
        if (taxRate < 0) {
            throw new IllegalArgumentException("Tax rate cannot be negative");
        }
        this.taxRate = taxRate;
    }

    public void setDiscount(double discount) {
        if (discount < 0) {
            throw new IllegalArgumentException("Discount cannot be negative");
        }
        this.discount = discount;
    }

    public double calculateSubtotal() {
        return order.calculateTotal();
    }

    public double calculateTax() {
        return calculateSubtotal() * taxRate;
    }

    public double calculateTotal() {
        return calculateSubtotal() - discount + calculateTax();
    }

    public void applyAdditionalDiscount(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Discount must be positive");
        }
        this.discount += amount;
    }

    public boolean isLargeInvoice() {
        return calculateTotal() > 1000;
    }

    public String generateSummary() {
        return "Invoice " + invoiceId +
                " | Subtotal: $" + calculateSubtotal() +
                " | Tax: $" + calculateTax() +
                " | Discount: $" + discount +
                " | Total: $" + calculateTotal();
    }
}