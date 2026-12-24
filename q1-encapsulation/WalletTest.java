// Name: Agboku Patience
// Student ID: 22481920
// Question 1: Encapsulation


public class WalletTest{
    public static void main(String[] args) {
        MoMoWallet w1 = new MoMoWallet("Gifty Dorgbefu", "0247636567", "6543");
        MoMoWallet w2 = new MoMoWallet("Redeemer Agboku", "0552513543", "3957");

        System.out.println("==== DEPOSIT TESTS ====");
        System.out.println("Valid deposit: " + w1.deposit(4000));
        System.out.println("Invalid deposit: " + w1.deposit(0));


        System.out.println("\n==== WITHDRAWAL TEST ====");
        System.out.println("Wrong PIN withdrawal:" + w1.withdraw(500,"9945"));
        System.out.println("Successful withdrawal:" + w1.withdraw(500,"6543"));

        System.out.println("\n==== TRANSFER TEST ====");
        System.out.println("Successful transfer:" + w1.transfer(w2,1000,"6543"));

        System.out.println("\n==== LIMIT TEST ====");
        System.out.println("Withdrawal over balance: " + w1.withdraw(5000,"6543"));

        w1.deposit(4000);

        System.out.println("Withdrawal over daily limit: " + w1.withdraw(4000,"6543"));

        System.out.println("\n==== PIN CHANGE TEST ====");
        System.out.println("PIN changed: " + w1.changePin("6543","4365"));
        System.out.println("Withdrawal with new PIN: " + w1.withdraw(100,"4365"));

        System.out.println("\n==== INVALID PHONE TEST ====");

        try{
            MoMoWallet IW = new MoMoWallet("Invalid User","247636567","6543");
        }
        catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }
        System.out.println("\n==== FINAL WALLETS ====");

        System.out.println(w1);
        System.out.println(w2);

        System.out.println("Wallet 1 transaction: " + w1.getTransactionCount());
        System.out.println("Wallet 2 transaction: " + w2.getTransactionCount());
    }

}