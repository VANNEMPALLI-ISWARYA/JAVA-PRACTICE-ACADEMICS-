public class B {
    private double balance;

    B(double b1) {
        this.balance = b1;
        
    }

    public void deposit(double amount) {
            balance += amount;
            System.out.println(amount);
    }
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        }
    }

    public double getBalance() {
        return balance;
    }
    public static void main(String[] args){
        B ob=new B(600);
        ob.withdraw(200);
        ob.getBalance();
    }
}
