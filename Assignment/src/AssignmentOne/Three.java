package AssignmentOne;

public class Three {
    static void main(String[] args) {
        String b="Java";
        System.out.println("before:"+b);
        b.concat("coffee");
        System.out.println("after:"+b);
        b=b.concat(" coffee");
        System.out.println("after proper:"+b);
    }
}
