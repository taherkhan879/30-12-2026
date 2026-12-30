// Note: Do not change the class name or method signature.
// Do not write the main method as your code will be tested internally.
// Complete both the custom exception class and the method body.

// Define a custom exception class AuthException that extends Exception
// Give it a constructor that accepts a String message and passes it to the parent
class AuthException extends Exception {
    // Write your code here
    public AuthException(String msg){
        super(msg);
    }
}

class LoginSystem {

    public String authenticate(String username, String password) throws AuthException {
        // If username != "admin" or password != "admin123",
        // manually signal AuthException("Invalid credentials provided.")
        // Catch it and return "Auth failed: " + e.getMessage()
        // Otherwise return "Login successful."
        // Write your code here
       
    
        try{
            if("admin".equals(username)&& "admin123".equals(password)){
                    return "Login successful.";
        }else {
  throw new AuthException("Invalid credentials provided.");
        }
        }
        catch(AuthException e){
            return "Auth failed: "+e.getMessage();
        }
    }

}
