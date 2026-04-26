class BankAcc{
    private String acNo;
    private String name;
    private double balance;
    private double amt;
    BankAcc(String acNo,String name,double balance,double amt){
        this.acNo=acNo;
        this.name=name;
        this.balance=balance;
        this.amt=amt;
    }
    public void deposit(double amt){
        balance=balance+amt;
    }
    public void withdraw(double amt){

    }
    public double Balance(){
        return balance;
    }
    public void AccDetails(){

    }
}
public class Bank {
    public static void main(String[] args) {
        BankAcc b = new BankAcc();
        b.deposit(40.0);
        b.withdraw(80.0);

    }
}
