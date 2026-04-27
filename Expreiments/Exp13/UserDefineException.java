package Expreiments.Exp13;

// For user define exception first creates a class
class InvalidAgeException extends Exception{
    InvalidAgeException(String msg){ // This basically says when this exception is called a message should pop up
        super(msg);
    }
}

public class UserDefineException {
    // Logic to throw this exxception
    static void checkage(int age) throws InvalidAgeException{
        if(age<18) throw new InvalidAgeException("Bsdk uper meh toh chota hai");
        System.out.println("You are eligible");
    } 
    
    public static void main(String[] args) {
        try {
            checkage(75);
        } catch (InvalidAgeException e) {
            System.out.println("Caught you mfs :: " +e.getMessage()); // It will print the exception message
        }
    }
}
