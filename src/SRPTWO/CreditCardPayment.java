package SRPTWO;

public class CreditCardPayment implements Payment {

    private String cardNumber;

    private String expiryDate;

   

    public CreditCardPayment(String cardNumber, String expiryDate) {

        this.cardNumber = cardNumber;

        this.expiryDate = expiryDate;

    }

   

    public boolean isValid() {

        return cardNumber != null && !cardNumber.isEmpty();

    }

   

    public void process() {

        System.out.println("Processing credit card payment");

    }

}