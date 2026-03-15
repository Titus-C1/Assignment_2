package AssignmentThree.ModuleSeven;

public class Four {
    static void SelectionSorting(int[] arr1){
        for(int i = 0; i < arr1.length-1; i++){
            int min=i;
            for(int j = i+1; j < arr1.length; j++){
                if(arr1[j]<arr1[min]){
                    min=j;
                }
            }
            int temp=arr1[i];
            arr1[i]=arr1[min];
            arr1[min]=temp;
        }
    }
    public static void main(String[] args) {
        int[] arr1={5,4,3,2,1};
        SelectionSorting(arr1);
        for(int i = 0; i < arr1.length; i++){
            System.out.print(arr1[i]+" ");
        }
    }
}
