package Recursion;

public class BinarySearch {
    // Array Should be Sorted for binary search
    //Iterative Binary Search
    public static int binarySearchIterative(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;


        while(start <= end){
            int mid = start + (end - start)/2;

            if(arr[mid] == target){
                return mid;
            } else if(target < arr[mid]){
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }

    // Recursive Binary Search
    public static int binarySearchRecursive(int[] arr, int target, int start, int end){
        if(start > end){
            return -1;
        }
        int mid = start + (end - start)/2;
        if(arr[mid] == target){
            return mid;
        } else if(target < arr[mid]){
            return binarySearchRecursive(arr, target, start, mid - 1);
        } else {
            return binarySearchRecursive(arr, target, mid + 1, end);
        }

    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 9, 16, 25, 35, 39};
        int target = 16;
//        System.out.println(binarySearchIterative(arr, target));
        System.out.println(binarySearchRecursive(arr, target, 0, arr.length - 1));

    }
}
