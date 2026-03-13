public class Account{
    private final int accountNumber;
    private final String name;
    private final int pin;
    private double balance;
    public Account(int accountNumber,String name,int pin, double balance){
        this.accountNumber=accountNumber;
        this.name=name;
        this.balance=0.0;
        this.pin=pin;
    }
    public int getAccountNumber(){
        return accountNumber;
    }
    public String getName(){
        return name;
    }
    public double getBalance(){
        return balance;
    }
    public boolean validatePin(int enteredPin){
        return this.pin==enteredPin;
    }
    public void setBalance(double balance){
        this.balance=balance;
    }
}