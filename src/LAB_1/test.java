
package LAB_1;

abstract class Payment {
    double amount;
    String transactionId;

    Payment(double amount, String transactionId) {
        this.amount = amount;
        this.transactionId = transactionId;}

    void generateReceipt() {
        System.out.println("Receipt: Txn " + transactionId + " for amount " + amount);
        System.out.println("Your ticket is confirmed.");
    }
    abstract void processPayment();}

// Interface
interface Refundable {
    void refund(double amount);
}

//interface booking {
//    void booking_confrm(double amount);
//}
class cab extends LAB1.Payment implements LAB1.Refundable {
    cab(double amount, String txnId) {
        super(amount, txnId);}
    @Override
    void processPayment() {
        System.out.println("Cab is at 10 ");
    }
    @Override
    public void refund(double amount) {
        System.out.println("Refunding " + amount );
    }

}
class train extends LAB1.Payment implements LAB1.Refundable {
    train(double amount, String txnId) {
        super(amount, txnId);
    }
    @Override
    void processPayment() {
        System.out.println("");
    }
    @Override
    public void refund(double amount) {
        System.out.println("Refunding " + amount );
    }}
class bus extends LAB1.Payment {
    bus(double amount, String txnId) {
        super(amount, txnId);
    }
    @Override
    void processPayment() {
        System.out.println("no cancellation and refund.");
    }}
public class Quickride {
    public static void main(String[] args) {
        LAB1.cab p1 = new LAB1.cab(500, "CAB101");
        LAB1.train p2 = new LAB1.train(1200, "TRN202");
        LAB1.bus p3 = new LAB1.bus(1000, "BUS203");

        p1.generateReceipt(); p1.processPayment();
        p2.generateReceipt(); p2.processPayment();
        p3.generateReceipt(); p3.processPayment();

        p1.refund(300);


        p2.refund(1000);
    }
}
