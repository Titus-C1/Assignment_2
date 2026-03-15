package AssignmentThree.ModuleNine;

import java.util.Scanner;

public class Two {
    static int fact(int a){
        if(a==0){
            return 1;
        }
        System.out.println(fact(a));
        int result = a * fact(a-1);
        System.out.println(result);
        return result;
    }

    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = input.nextInt();
        fact(n);
    }
}
