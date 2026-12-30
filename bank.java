class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String msg){
        super(msg);
    }
}
class Bank{
    
    private static double  balance=1000.00;
    public static void withdraw(double amount) throws InsufficientBalanceException{
        if(amount>balance){
    throw new InsufficientBalanceException("insufficient balnce");
            
        }else{
            balance=balance- amount;
            System.out.println("balance: "+balance);
        }
    }
    public static void main(String args[]){
        try{
            Bank.withdraw(10.00);
        }catch(InsufficientBalanceException e){
            System.out.println("Error: "+e.getMessage());
        }
         System.out.println("Finished execution");
    }
}
