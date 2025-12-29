package Recursion;

public class RecursionMedium {

    public static void main(String[] args) {
        int[] arr = {4, 9, 12, 15, 6};
        System.out.println(search(arr, 9));
        System.out.println(search(arr, 12));
    }

    // maximum value in an array


    // Linear Search
    static int search(int[] arr, int target) {

        for (int i = 0; i <= arr.length - 1; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    //
}
