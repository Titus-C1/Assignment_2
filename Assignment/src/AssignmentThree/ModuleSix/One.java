package AssignmentThree.ModuleSix;

import java.util.Scanner;

public class One {
    static void main(String[] args) {
        int temp=0;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the length of the array:");
        int length = input.nextInt();
        int[] arr = new int[length];
        System.out.println("Enter the elements of the array one bby one:");
        for (int i = 0; i < length; i++) {
            arr[i] = input.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i]<arr[j]) {
                    temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println(" ");
        System.out.println("The highest number is "+arr[0]);
        System.out.println("The lowest number is "+arr[arr.length-1]);
    }
}
