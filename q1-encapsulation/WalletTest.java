// Name: ADDY JULIEN OBOE
// Student ID: 22456759
// Question 1: Encapsulation (test program)

public class WalletTest {

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("--- Starting wallets ---");
        System.out.println(ama);
        System.out.println(kofi);

        System.out.println("\n--- Deposits ---");
        System.out.println("Deposit 8000 (valid): " + ama.deposit(8000));
        System.out.println("Deposit 0 (invalid): " + ama.deposit(0));
        System.out.println("Deposit -50 (invalid): " + ama.deposit(-50));
        System.out.println(ama);

        System.out.println("\n--- Withdrawals ---");
        System.out.println("Withdraw 200 with wrong PIN: " + ama.withdraw(200, "9999"));
        System.out.println("Withdraw -10 (invalid amount): " + ama.withdraw(-10, "1234"));
        System.out.println("Withdraw 1000 with correct PIN: " + ama.withdraw(1000, "1234"));
        System.out.println(ama);

        System.out.println("\n--- Transfers ---");
        System.out.println("Transfer 500 from Ama to Kofi: " + ama.transfer(kofi, 500, "1234"));
        System.out.println("Transfer with wrong PIN: " + ama.transfer(kofi, 500, "0000"));
        System.out.println("Transfer to null: " + ama.transfer(null, 500, "1234"));
        System.out.println("Transfer to the same wallet: " + ama.transfer(ama, 500, "1234"));
        System.out.println(ama);
        System.out.println(kofi);

        System.out.println("\n--- Withdrawal larger than the balance ---");
        System.out.println("Kofi withdraws 600 from a balance of 500: " + kofi.withdraw(600, "4321"));

        System.out.println("\n--- Daily limit of GHS " + MoMoWallet.DAILY_LIMIT + " ---");
        // Ama has used 1500 today (1000 withdrawn + 500 transferred), so 3500 is left.
        System.out.println("Ama withdraws 3500.01 (total 5000.01): " + ama.withdraw(3500.01, "1234"));
        System.out.println("Ama withdraws 3500 (total exactly 5000): " + ama.withdraw(3500, "1234"));
        System.out.println("Ama transfers 1 more: " + ama.transfer(kofi, 1, "1234"));

        System.out.println("\n--- PIN change ---");
        System.out.println("Wrong old PIN: " + kofi.changePin("1111", "5678"));
        System.out.println("New PIN too short: " + kofi.changePin("4321", "56"));
        System.out.println("Correct old PIN, valid new PIN: " + kofi.changePin("4321", "5678"));
        System.out.println("Withdraw 100 with the old PIN: " + kofi.withdraw(100, "4321"));
        System.out.println("Withdraw 100 with the new PIN: " + kofi.withdraw(100, "5678"));

        System.out.println("\n--- Invalid wallets ---");
        try {
            new MoMoWallet("Esi Owusu", "12345", "1234");
            System.out.println("Wallet created (this should not happen)");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Esi Owusu", "0551112223", "12a4");
            System.out.println("Wallet created (this should not happen)");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n--- Final wallets ---");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kofi + " | Transactions: " + kofi.getTransactionCount());
    }
}
