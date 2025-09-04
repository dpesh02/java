package oopj;

public class bankAcc {
    public static void main(String args[]){
          BankAccount MyAcc=new BankAccount();
          MyAcc.username="Dipesh  shah";
          MyAcc.setpassword("abcd");

          System.out.println("Username: " + MyAcc.username);
          System.out.println("Password: " + MyAcc.getPassword());
    }
}
 class BankAccount{
        public String username;
        private String password;
        public void setpassword(String pwd){
            password=pwd;
        }

        // Optional getter for educational purposes
    public String getPassword() {
        return password;
    }

    }
