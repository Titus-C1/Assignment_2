package AssignmentThree.ModuleSix;

import java.util.Scanner;

public class Five {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of the array");
        int n=sc.nextInt();
        n+=1;
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=i;
        }
        arr[4]=0;
        for(int i=0;i<n;i++){
            int q=arr[i];
            if(arr[i]!=i){
                arr[i]=i;
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
