package AssignmentThree.ModuleSeven;

public class Five {

    // Linear Search Method
    static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i; // return index if found
            }
        }
        return -1; // if element not found
    }

    // Binary Search Method (Array must be sorted)
    static int binarySearch(int[] arr, int key) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = (start + end) / 2;

            if (arr[mid] == key) {
                return mid; // element found
            }
            else if (arr[mid] < key) {
                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return -1; // element not found
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60, 70};
        int key = 40;

        int linearResult = linearSearch(arr, key);
        int binaryResult = binarySearch(arr, key);

        if (linearResult != -1)
            System.out.println("Linear Search: Element found at index " + linearResult);
        else
            System.out.println("Linear Search: Element not found");

        if (binaryResult != -1)
            System.out.println("Binary Search: Element found at index " + binaryResult);
        else
            System.out.println("Binary Search: Element not found");
    }
}