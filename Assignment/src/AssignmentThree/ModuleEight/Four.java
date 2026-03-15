package AssignmentThree.ModuleEight;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Four {
    static void main(String[] args) {
      Scanner input = new Scanner(System.in);
        System.out.println("Enter the first String");
      String s1=input.nextLine();
        System.out.println("Enter the second String");
      String s2=input.nextLine();
      char[] n1=s1.toCharArray();
      char[] n2=s2.toCharArray();
      List<Character> list1=new ArrayList<>();
      List<Character> list2=new ArrayList<>();
      for(int i=0;i<n1.length;i++){
          list1.add(n1[i]);
      }
      for(int i=0;i<n2.length;i++){
          list2.add(n2[i]);
      }
    if(n1.length==n2.length || list1.contains(list2)){
        System.out.println("Yesssssssssssssssssssss");
    }
    else{
        System.out.println("no");
    }

    }
}
