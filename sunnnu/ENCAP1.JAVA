public class B {
    private double balance;

    B(double balance) {
        this.balance = balance;
        
    }

    public void deposit(double amount) {
            balance += amount;
            System.out.println(amount);
    }
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount
        }
    }

    public double getBalance() {
        return balance;
    }
    public static void main(String[] args){
        B ob=new B(b1);
        ob.getBalance()
    }
}
