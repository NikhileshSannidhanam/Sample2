class BankAccount {
    String name;
    double balance;
    void withdraw(double amount){
                if (amount <= balance && amount>0)
                     balance = balance + amount;
                else
                    System.out.println("Insufficient");
    }
       void Deposit(double amount){
        balance += amount;
    }
}

public class Main {

    public static void main(String[] args) {

        BankAccount a1 = new BankAccount();
        BankAccount a2 = new BankAccount();

        a1.name = "Ravi";
        a1.balance = 5000;

        a2.name = "Priya";
        a2.balance = 8000;

        a1.withdraw(1000000000);
        a2.deposit(100);
        System.out.println(a1.balance);
        System.out.println(a2.balance);
    }
}
