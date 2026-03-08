package AssignmentTwo;



public class Four {

    static void checkNumber(int num) throws MyException {
        if (num < 0) {
            throw new MyException("Number should not be negative");
        } else {
            System.out.println("Valid number: " + num);
        }
    }

    public static void main(String[] args) {
        try {
            checkNumber(-5);
        }
        catch (MyException e) {
            System.out.println("Custom Exception Caught: " + e.getMessage());
        }
    }
}

class MyException extends Exception {
    MyException(String message) {
        super(message);
    }
}