package bankaccount;

public class Bank {
    
    
   private double balance;
   
      public Bank(){
       balance=0.0;
   }
   public Bank(double startBalance){
     balance=startBalance;
   }
   public void setbalance(double startBalance){
      balance=startBalance;
   }
   public void deposit(double amount){
      balance+=amount; 
   }
   public void whithdraw(double amount){
      balance-=amount;  
   }
   public double getbalance(){
     return balance;  
   }

    
}
