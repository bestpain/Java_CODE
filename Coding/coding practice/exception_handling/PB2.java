package exception_handling;

class InvalidAgeException extends Exception{
    InvalidAgeException(String msg){
        super(msg);
    }
}

public class PB2 {
    public static void main(String[] args) {
        System.out.println(validateAge(20));
        System.out.println(validateAge(10));

        System.out.println("----------");

        try {
            System.out.println(validateAgeUsingThrows(10));
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
//            throw new RuntimeException(e);
        }
    }

    public static boolean validateAge(int age){
        try{
            if(age < 18) throw new InvalidAgeException("Not eligible to vote.");
            return true;
        }catch (Exception e){
            System.out.println(e);
            return false;
        }
    }

    public static boolean validateAgeUsingThrows(int age) throws InvalidAgeException{
        if(age<18) throw new InvalidAgeException("Not eligible to vote.");
        return true;
    }
}
