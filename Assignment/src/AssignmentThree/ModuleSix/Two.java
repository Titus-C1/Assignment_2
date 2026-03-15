package AssignmentThree.ModuleSix;

import java.util.Scanner;

public class Two {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the length of the array");
        int length = input.nextInt();
        int[] arr= new int[length];
        int[] brr = new int[length];
        System.out.println("Enter the elements of the array");
        for (int i = 0; i < length; i++) {
            arr[i] = input.nextInt();
        }

        int l=length-1;
        int k=0;
//        for (int i = 0; i < length; i++) {
//            arr[i] = input.nextInt();
//        }
        while (l>=0 && k<length) {
            brr[k]=arr[l];
            l--;
            k++;
        }
        for (int i = 0; i < length; i++) {
            System.out.print(brr[i]+" ");
        }
    }
}
