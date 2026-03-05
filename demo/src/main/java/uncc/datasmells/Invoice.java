package uncc.datasmells;

public class Invoice {

    private static final double MIN_TAX_RATE = 0.0;
    private static final double MAX_TAX_RATE = 1.0;
    private static final double MIN_DISCOUNT  = 0.0;
    private static final double MAX_DISCOUNT  = 1.0;

    private final String invoiceId;
    private Order order;
    private double taxRate;
    private double discount;

    public Invoice(String invoiceId, Order order, double taxRate, double discount) {
        if (invoiceId == null || invoiceId.isBlank())       throw new IllegalArgumentException("Invoice ID cannot be empty");
        if (order == null)                                   throw new IllegalArgumentException("Order cannot be null");
        if (taxRate < MIN_TAX_RATE || taxRate > MAX_TAX_RATE) throw new IllegalArgumentException("Tax rate must be between 0.0 and 1.0");
        if (discount < MIN_DISCOUNT || discount > MAX_DISCOUNT) throw new IllegalArgumentException("Discount must be between 0.0 and 1.0");

        this.invoiceId = invoiceId;
        this.order     = order;
        this.taxRate   = taxRate;
        this.discount  = discount;
    }


    public double calculateSubtotal() {
        return order.calculateTotal();
    }

    public double calculateDiscountAmount() {
        return calculateSubtotal() * discount;
    }

    public double calculateTax() {
        return (calculateSubtotal() - calculateDiscountAmount()) * taxRate;
    }

    public double calculateTotalDue() {
        return calculateSubtotal() - calculateDiscountAmount() + calculateTax();
    }

    public String generateSummary() {
        return String.format(
            "Invoice[%s] | Subtotal: %.2f | Discount: %.2f | Tax: %.2f | Total Due: %.2f",
            invoiceId,
            calculateSubtotal(),
            calculateDiscountAmount(),
            calculateTax(),
            calculateTotalDue()
        );
    }

    public void applyDiscount(double newDiscount) {
        if (newDiscount < MIN_DISCOUNT || newDiscount > MAX_DISCOUNT)
            throw new IllegalArgumentException("Discount must be between 0.0 and 1.0");
        this.discount = newDiscount;
    }

    public void updateTaxRate(double newTaxRate) {
        if (newTaxRate < MIN_TAX_RATE || newTaxRate > MAX_TAX_RATE)
            throw new IllegalArgumentException("Tax rate must be between 0.0 and 1.0");
        this.taxRate = newTaxRate;
    }

    public void reassignOrder(Order newOrder) {
        if (newOrder == null) throw new IllegalArgumentException("Order cannot be null");
        this.order = newOrder;
    }


    public String getInvoiceId() { return invoiceId; }
    public Order getOrder()      { return order; }
    public double getTaxRate()   { return taxRate; }
    public double getDiscount()  { return discount; }
}
