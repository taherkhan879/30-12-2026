class InvalidAgeException extends Exception{
    public InvalidAgeException(String message){
        super(message);
    }
}

class UnderAgeException extends Exception{
    public UnderAgeException(String message){
        super(message);
    }
}

class Main {
    public static void validate(int age) throws InvalidAgeException,UnderAgeException {
        if(age<=0){
            throw new InvalidAgeException("Invalid age");
        }else if(age <=18){
            throw new UnderAgeException("Under age");
        }else{
            System.out.println("Welcome to vote");
        }
    }
        
    public static void main(String args[]){
        try{
            validate(0);
            }catch(InvalidAgeException e){
            System.out.println("Error: "+e.getMessage());
        }
        catch(UnderAgeException e){
            System.out.println("Error: "+e.getMessage());
        }catch(Exception e){
            System.out.println("Error: "+e.getMessage());
        }
            
    }
}
