public class Main {
    public static void main(String[] args) {

        AccountDAO dao = new AccountDAO();

        try {
            double balance = dao.getBalance(1); // use your actual account_id
            System.out.println("Balance: " + balance);

            dao.deposit(1, 1000); 

            double newBalance = dao.getBalance(1);
            System.out.println("balance after deposit: " + newBalance);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}





// javac -cp ".;../lib/mysql-connector-j-9.6.0.jar" *.java
// java -cp ".;../lib/mysql-connector-j-9.6.0.jar" Main
