interface Payable {
    void processPayment(double amount);
    String getPaymentDetails();
    void refundPayment(double amount);
}

interface Taxable {
    double calculateTax();
    void generateTaxInvoice();
}

interface loggable {
    void logActivity(String action);    
}

class CreditCardPayment implements Payable, Taxable, loggable {
    private String cardNumber;
    private String status = "Pending";
    private double amount;
    private double tax;
    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment(double amount){
        this.amount  = amount;
        System.out.println("Processing credit card payment of $" + amount + " for card number: " + cardNumber);
        this.status = "Completed";
    }
    @Override
    public void refundPayment(double amount){
        System.out.println("Refunding credit card payment of $" + amount + " for card number: " + cardNumber);
        this.status = "Refunded";
        logActivity("Refunded payment of $" + amount);
    }
    @Override
    public double calculateTax(){
        this.tax = amount * 0.1; // Assuming 10% tax
        return tax;
    }
      @Override
      public void generateTaxInvoice(){
         System.out.println("Generating tax invoice for credit card payment of $" + amount + " with tax $" + tax);
      }

      @Override
      public String getPaymentDetails(){
         return "Credit card payment of $" + amount + " for card number: " + cardNumber + " with status: " + status;
      }

      @Override
      public void logActivity(String action){
         System.out.println("Log: " + action);
      }
      
      }