
class FundsTransfer {

    double balance = 50000.0;

    // 1. NEFT transfer
    void transfer(long accountNo, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else if (amount <= balance) {
            balance = balance - amount;

            System.out.println("NEFT Transfer Successful");
            System.out.println("Account Number: " + accountNo);
            System.out.println("Amount: Rs." + amount);
            System.out.println("Transaction Fee: Rs.0");
        } else {
            System.out.println("Insufficient balance");
        }
    }

    // 2. UPI transfer
    void transfer(String upiId, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else if (amount > 100000) {
            System.out.println("UPI transfer rejected");
            System.out.println("Maximum limit is Rs.1,00,000");
        } else if (amount <= balance) {
            balance = balance - amount;

            System.out.println("UPI Transfer Successful");
            System.out.println("UPI ID: " + upiId);
            System.out.println("Amount: Rs." + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    // 3. IMPS or NEFT transfer
    void transfer(long accountNo, double amount,
                  boolean isImmediate) {

        if (isImmediate) {

            double fee = 5.0;
            double gst = fee * 18 / 100.0;
            double total = amount + fee + gst;

            if (amount <= 0) {
                System.out.println("Invalid amount");
            } else if (total <= balance) {
                balance = balance - total;

                System.out.println("IMPS Transfer Successful");
                System.out.println("Account Number: " + accountNo);
                System.out.println("Amount: Rs." + amount);
                System.out.println("Fee: Rs." + fee);
                System.out.println("GST: Rs." + gst);
                System.out.println("Total Deducted: Rs." + total);
            } else {
                System.out.println("Insufficient balance");
            }

        } else {
            // Redirect to NEFT method
            transfer(accountNo, amount);
        }
    }

    // 4. Mobile wallet transfer
    void transfer(String phoneNo, int amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else if (amount <= balance) {
            balance = balance - amount;

            System.out.println("Mobile Wallet Transfer Successful");
            System.out.println("Phone Number: " + phoneNo);
            System.out.println("Amount: Rs." + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    // Main method
    public static void main(String[] args) {

        FundsTransfer ft = new FundsTransfer();

        ft.transfer(123456789L, 5000.0);

        ft.transfer("vimal@upi", 2000.0);

        ft.transfer(987654321L, 10000.0, true);

        ft.transfer("9876543210", 1500);

        System.out.println("Remaining Balance: Rs." + ft.balance);
    }
}
