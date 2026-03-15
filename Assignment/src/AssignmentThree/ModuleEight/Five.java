package AssignmentThree.ModuleEight;

import java.util.Scanner;

public class Five {
    static void main(String[] args) {
        int count=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter length of list");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter list of integers");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            if(arr[i]==1){
                count++;
            }
        }
        System.out.println("The list contains "+count+" set bits");
        System.out.println("and "+(n-count)+" zeros");
    }
}
