package AssignmentOne;

public class Ten {

        static int number;

        static {
            number = 50;
            System.out.println("Static block executed");
        }

        public static void main(String[] args) {
            System.out.println("Value of number: " + number);
        }
    }