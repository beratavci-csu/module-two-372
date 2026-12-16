public class BankAccount {

    protected  String firstName;
    protected String lastName;
    protected int accountID;
    protected  double balance;


    public BankAccount (String firstName, String lastName, int accountID) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountID = accountID;
        this.balance = 0.0;
    }


    public void deposit(double moneyIn) {
        if (moneyIn >= 0.01 ) {
            balance = moneyIn + balance;
            System.out.printf("You have deposited: $%.2f. %nYour new balance is: $%.2f%n", moneyIn, balance);
        }  else {
            System.out.println("Cannot deposit less than 1 cent");
        }
    }


    public void withdrawal(double moneyOut) {
        if (moneyOut < 0.01) {
            System.out.println("Cannot withdraw less than 1 cent");
        } else if (moneyOut > balance) {
            System.out.println("Cannot withdraw more than in balance");
        } else {
            balance = balance - moneyOut;
            System.out.printf("You have withdrawn: $%.2f. %nYour new balance is: $%.2f%n", moneyOut, balance);
        }
    }


    public void setFirstName(String firstName) {
        if (accountID != 0) {
            this.firstName = firstName;
            System.out.println("New First name: " + firstName);
        } else {
            System.out.println("Account does not exist");
        }
    }

    public void setLastName(String lastName){
        if (accountID != 0) {
            this.lastName = lastName;
            System.out.println("New Last name: " + lastName);
        } else {
            System.out.println("Account does not exist");
        }
    }

    public void setAccountID(int accountID) {
        if (this.accountID == 0) {
            System.out.println("Account does not exist");
        } else if (accountID <= 0) {
            System.out.println("Account ID cannot be zero or negative");
        } else {
            this.accountID = accountID;
            System.out.println("New Account ID: " + accountID);
        }
    }

    public double getBalance() {
        return balance;
    }

    public int getAccountID() {
        return accountID;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }


    public void accountSummary() {
        if (accountID != 0) {
            System.out.println("First name: " + firstName);
            System.out.println("Last name: " + lastName);
            System.out.println("Account ID: " + accountID);
            System.out.printf("Account Balance: $%.2f%n", balance);
        } else {
            System.out.println("ACCOUNT DOES NOT EXIST");;
        }
    }

}