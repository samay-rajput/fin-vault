public class Main {
    public static void main(String[] args) {

        AccountDAO dao = new AccountDAO();

        try {
            double balance = dao.getBalance(1); // use your actual account_id
            System.out.println("Balance: " + balance);

            dao.deposit(1, 1000); 

            double newBalance = dao.getBalance(1);
            System.out.println("balance after deposit: " + newBalance);
            
            dao.withdraw(1, 2.34);
            
            double newBalanceWithdraw = dao.getBalance(1);

            System.out.println("balance after withdraw: " + newBalanceWithdraw);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}





