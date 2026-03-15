package AssignmentThree.ModuleSix;

import java.util.Scanner;

public class Four {
    static void main(String[] args) {
        int temp=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of the array");
        int length=sc.nextInt();
        int[] arr=new int[length];
        System.out.println("Enter the elements of the array");
        for(int i=0;i<length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<length;i++){
            for(int j=i+1;j<length;j++){
                if(arr[i]<arr[j]){
                    temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println("The second largest is "+arr[1]);
    }
}
