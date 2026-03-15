package AssignmentThree.ModuleEight;

public class Two {
    static void main(String[] args) {
        String s="titus";
        char[] arr=s.toCharArray();
        for(int i=0;i<arr.length;i++){
            int fr=1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    fr++;
                }
            }
            System.out.println(arr[i]+" appears "+fr+" times");
        }
    }
}
