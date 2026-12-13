package exception_handling;

class DivisionByZeroException extends Exception {
    public DivisionByZeroException(String message) {
        super(message);
    }
}

public class PB1 {
    public static void main(String[] args) {
        System.out.println(divide(20, 0));

        try {
            divideUsingThrows(10, 0);
        } catch (DivisionByZeroException e) {
            System.out.println("exception handling from caller");
        }
        System.out.println("excution even after exception.");
    }

    public static int divide(int a, int b) {
        try{
            if(b==0) throw new DivisionByZeroException("Invalid argument, divide by Zero");
            return a/b;
        }catch (DivisionByZeroException e){
            System.out.println(e);
            return -1;
        }
    }

    public static void divideUsingThrows(int a, int b) throws DivisionByZeroException {
        if (b == 0)
            throw new DivisionByZeroException("Invalid argument");
        else System.out.println(a / b);
    }
}
