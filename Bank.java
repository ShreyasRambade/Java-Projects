import java.util.*;
class Deposit{
    public void DisplayDeposit(){
        Scanner User_input=new Scanner(System.in);
        System.out.println("How many amount want to deposit:");
        float Amount=User_input.nextFloat();
        System.out.println("Your Deposit amount:"+Amount);
        System.out.println("Your Account Balance:"+Amount);
        User_input.close();


        }
}
public class Bank extends Deposit{
    public static void main(String[] args){
        Scanner User_input2=new Scanner(System.in);
        System.out.println("Enter your name:");
        String name=User_input2.nextLine();
        System.out.println("Welcome"+" "+name+" "+"in our bank.");
        System.out.println("How can you help you");
        int Counter=1;
       
        

        System.out.println("Enter your counter:");
        int Countervalue=User_input2.nextInt();
        System.out.println("CounterNumber:"+Countervalue);
        if (Countervalue==Counter){
            System.out.println("Deposit Procedure");
             Deposit Object1= new Deposit();
             Object1.DisplayDeposit();
     
        }else{
            System.out.println("Withdrawl");
            Bank Object2= new Bank();
            Object2.Withdrawl();
        }
        User_input2.close();

    }
        

        static void Withdrawl(){
        Scanner User_input3=new Scanner(System.in);
        System.out.println("How many amount want to Withdrawl:");
        Integer Amount2=User_input3.nextInt();
        System.out.println("Your Withdrawl amount:"+Amount2);
        System.out.println("Your Account Balance:"+Amount2);
        User_input3.close();
        }

    
}