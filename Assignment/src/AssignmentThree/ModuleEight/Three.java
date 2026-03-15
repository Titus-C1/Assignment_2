package AssignmentThree.ModuleEight;

import java.util.ArrayList;
import java.util.List;

public class Three {
    public static void main(String[] args) {

        String s = "titus";
        char[] n = s.toCharArray();

        List<Character> list = new ArrayList<>();

        for(int i = 0; i < n.length; i++){
            if(!list.contains(n[i])){  // check duplicate
                list.add(n[i]);
            }
        }

        System.out.println(list);
    }
}