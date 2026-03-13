import java.util.Scanner;
public class BankingSystem {
    public static void main(String args[]){
        DBConnection.getConnection();
        try(Scanner sc=new Scanner(System.in)){
            Bank bank=new Bank();
            while (true) { 
                System.out.println("\n*****Banking System*****");
                System.out.println("1.Create Account ");
                System.out.println("2.Login");
                System.out.println("3.Exit");
                System.out.print("Enter option: ");
                int choice=sc.nextInt();
                sc.nextLine();
                switch(choice){
                    case 1 ->{
                        System.out.println("Enter Name: ");
                        String name=sc.nextLine();
                        System.out.println("Set PIN: ");
                        int pin=sc.nextInt();
                        bank.createAccount(name,pin);
                        break;
                    }
                    case 2 ->{
                        System.out.println("Enter Account Number: ");
                        int accNo=sc.nextInt();
                        System.out.println("Enter PIN: ");
                        int loginPin=sc.nextInt();
                        boolean loginSuccess = bank.login(accNo, loginPin);
                        if(loginSuccess){
                            while (true) { 
                                System.out.println("\n---Account Menu---");
                                System.out.println("1.Deposite");
                                System.out.println("2.Withdraw");
                                System.out.println("3.Check Balance");
                                System.out.println("4.Transaction History");
                                System.out.println("5.Transfer Money");
                                System.out.println("6.Logout");
                                System.out.print("Choose Option: ");
                                int option=sc.nextInt();
                                switch(option){
                                    case 1 ->{
                                        System.out.println("Enter Amount to deposit: ");
                                        double depositAmount=sc.nextDouble();
                                        bank.deposit(accNo, depositAmount);
                                        break;
                                    }
                                    case 2 ->{
                                        System.out.println("Enter amount to withdraw: ");
                                        double withdrawAmount=sc.nextDouble();
                                        bank.withdraw(accNo, withdrawAmount);
                                        break;
                                    }
                                    case 3 ->{
                                        bank.checkBalance(accNo);
                                        break;
                                    }
                                    case 4 ->{
                                        bank.showTransactionHistory(accNo);
                                        break;
                                    }
                                    case 5 ->{
                                        System.out.print("Enter receiver account number: ");
                                        int receiver=sc.nextInt();
                                        System.out.print("Enter Amount: ");
                                        double amount=sc.nextDouble();
                                        bank.transferMoney(accNo, receiver, amount);  
                                        break;
                                    }
                                    case 6 ->{
                                        System.out.println("Logged out successfully: ");
                                        break;
                                    }
                                    default ->{
                                        System.out.println("Invalid Option.");
                                    }
                                }  
                                if(option==6){
                                    break;
                                } 
                            }
                        }
                        else{
                            System.out.println("Account not present.");
                        }
                        break;
                    }
                    case 3 ->{
                        System.out.println("Thank You for using the Banking System.");
                        return;
                    }
                    default ->{
                        System.out.println("Invalid Choice!");
                    }
                }
            }
        }
    }
}
