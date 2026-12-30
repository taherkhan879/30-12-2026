// Note: Do not change the class name or method signature.
// Do not write the main method as your code will be tested internally.
// Complete both method bodies.

class BankService {
    // Declare that this method may signal an Exception
    // If amount > balance, manually signal Exception with message:
    // "Insufficient funds. Requested " + amount + " but balance is " + balance
    public static void withdraw(int balance, int amount) throws Exception {
        // Write your code here
      
           if(amount>balance){
               throw new Exception("Insufficient funds. Requested " + amount + " but balance is " + balance);
    }
}
}
class BankWithdrawal {

    public String processWithdrawal(int balance, int amount) {
        // Call BankService.withdraw(balance, amount)
        // Catch Exception and return "Error: " + e.getMessage()
        // On success return "Withdrawal successful. New balance: " + (balance - amount)
        // Write your code here
        try{
            BankService.withdraw(balance,amount);
            return "Withdrawal successful. New balance: " + (balance - amount);
        }
        catch(Exception e){
             return "Error: "+e.getMessage();
        }
    }

}
