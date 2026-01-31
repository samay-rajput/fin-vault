public class Main {
    public static void main(String[] args) {

        AccountDAO dao = new AccountDAO();

        try {

            double balanceOf1 = dao.getBalance(1);
            double balanceOf3 = dao.getBalance(3);

            System.out.println("Balance before tranfer, User 1: " + balanceOf1 + "User 2: " + balanceOf3);

            dao.transfer(1, 3, 30.35 );
            
            double balanceOf1After = dao.getBalance(1);
            double balanceOf3After = dao.getBalance(3);

            System.out.println("Balance after tranfer, User 1: " + balanceOf1After + "User 2: " + balanceOf3After);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}





