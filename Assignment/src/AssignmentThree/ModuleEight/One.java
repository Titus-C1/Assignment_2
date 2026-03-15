package AssignmentThree.ModuleEight;

public class One {
    static void main(String[] args) {
        String n="HIH";
        StringBuilder bl=new StringBuilder(n);
        String b= String.valueOf(bl.reverse());
        if(n.equals(b)){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
    }
}
