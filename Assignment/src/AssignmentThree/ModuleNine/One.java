package AssignmentThree.ModuleNine;

import java.util.Scanner;

public class One {
    static void print(int a){
        if(a==0){
            return;
        }
        print(a-1);
        System.out.println(a);
    }

    static void main(String[] args) {
        System.out.println("Enter n:");
        Scanner input = new Scanner(System.in);
        int b=input.nextInt();
        print(b);
    }
}
