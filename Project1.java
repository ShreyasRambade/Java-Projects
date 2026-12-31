import java.util.Scanner;
import java.io.*;
import java.sql.*;

class BankService{
    public static double DisplayDeposit(){
        Scanner Var1=new Scanner(System.in);
        System.out.println("Enter Your Account Number;");
        Integer AccountNumber=Var1.nextInt();
 
  
        double AccountBalance=0;
        System.out.println("Show Account Balance:"+AccountBalance);
        System.out.println("How many amount you want to Deposit");
        double DepositAmount=Var1.nextDouble();
       

        System.out.println("Your Deposit Amount:"+DepositAmount);
        double AccountBalance1=+DepositAmount;
        System.out.println("Show Account Balance:"+AccountBalance1);
        System.out.println("Your Current Account Balance:"+AccountBalance1);
        Var1.close();
        return DepositAmount;

    };
    public static double DisplayWithdrawl(){
        Scanner Var3=new Scanner(System.in);
        System.out.println("Enter your account Number:");
        Integer Accountnumber=Var3.nextInt();

        double AccountBalance=0;
        System.out.println("Show Account Balance:"+AccountBalance);
        if (AccountBalance==0){
            System.out.println("Your Account balance is not sufficient for withdrawl amount");
            
        }
        else{
            System.out.println("Withdrawl Amount will proceed.");
        }
        System.out.println("How many amount you want to withdrawl:");
        Double WithdrawlAmount=Var3.nextDouble();

        System.out.println("Your Withdrawl amount:"+WithdrawlAmount);
        double AccountBalance2=-WithdrawlAmount;
        System.out.println("Show Account Balance:"+AccountBalance2);
        System.out.println("Your Current Account Balance:"+AccountBalance2);
        Var3.close();
        return WithdrawlAmount;
    };
};


class Bank extends BankService{
    public static void main(String[] args){
        Scanner Var2=new Scanner(System.in);
        System.out.println("Welcome to Bank");
        System.out.println("How may I help you");
        System.out.println("Enter Service");
        Integer ChooseService=Var2.nextInt();
        
        switch (ChooseService) {
            case 1:
                System.out.println("You choose Deposit Service.");
                double DepositService=DisplayDeposit();

                
                break;
            case 2:
                System.out.println("You choose Withdrawl Service");
                double WithdrawlService=DisplayWithdrawl();
            default:
                System.out.println("This Service not enabled.");
                break;
        }
        Var2.close();

    }
}

