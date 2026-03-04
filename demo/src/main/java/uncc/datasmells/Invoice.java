package uncc.datasmells;

public class Invoice {

    private final String invoiceId;
    private final Order order;
    private double taxRate;
    private double discount;

    public Invoice(final String invoiceId, final Order order, final double taxRate, final double discount) {
        if (invoiceId == null || invoiceId.trim().isEmpty()) {
            throw new IllegalArgumentException("Invoice ID cannot be empty");
        }
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        this.invoiceId = invoiceId.trim();
        this.order = order;
        setTaxRate(taxRate);
        setDiscount(discount);
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public Order getOrder() {
        return order;
    }

    public double getTaxRate() {
        return taxRate;
    }
    public double getDiscount() {
        return discount;
    }


    public void setTaxRate(double taxRate) {
        if (taxRate < 0) {
            throw new IllegalArgumentException("Tax rate must be non-negative");
        }
        this.taxRate = taxRate;
    }

    public void setDiscount(double discount) {
        if (discount < 0) {
            throw new IllegalArgumentException("Discount must be non-negative");
        }
        this.discount = discount;
    }
    public double calculateBaseAmount() {
        return order.calculateSubtotal();
    }

    public double calculateTaxAmount() {
        return calculateBaseAmount() * taxRate;
    }

    public double calculateFinalAmount() {
        return calculateBaseAmount() + calculateTaxAmount() - discount;
    }

    public boolean hasDiscount() {
        return discount > 0;
    }

    public String summaryLine() {
        return "Invoice " + invoiceId + " final=$" + calculateFinalAmount();
    }

    @Override
    public String toString() {
        return "Invoice{id='" + invoiceId + "', taxRate=" + taxRate + ", discount=" + discount + "}";
    }

}