import java.text.NumberFormat;

public class Banking {
    public static void main(String[] args) {
        NumberFormat formatter = NumberFormat.getInstance();
        String firstName = "Bob";
        String lastName = "Ross";
        String date = "March 3 2026";
        double startingBalance = 2829.50;
        double transaction1 = 500.95;
        double transaction2 = 120.99;
        String transaction1Description = "Work Paycheck Deposit";
        String transaction2Description = "Groceries Withdrawal";
        System.out.println(
                "------------------------------------" + "\n" + "         COMMONWEALTH BANK" + "\n"
                        + "------------------------------------");
        System.out.println(
                "Date: " + date + "\n" + "Welcome back, " + firstName + " " + lastName + "\nYour starting balance is $"
                        + formatter.format(startingBalance) + "\nTransactions: " + "\n" + transaction1Description
                        + ": $" + transaction1 + "\n" + transaction2Description + ": $" + transaction2 + "\n"
                        + "Your final balance as of "
                        + date + " is $"
                        + formatter.format(startingBalance + transaction1 - transaction2));

    }
}