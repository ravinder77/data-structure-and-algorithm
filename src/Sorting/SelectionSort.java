package Sorting;

import java.util.Arrays;

public class SelectionSort {

    /*
    📌 Core Idea
      “Find the minimum element and put it in the beginning.”
      The array is divided into two parts:
      Sorted part (left side)
      Unsorted part (right side)
      At every step, the sorted part grows by one element.
     */

    public static void selectionSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int min = i;

            // find the minimum element in the unsorted part
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }

            // swap the found min element with the first element
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }

    // Recursion Solution
    public static void selectionSort2(int[] arr, int start) {
        if(start == arr.length - 1){
            return;
        }
        // find index of minimum element
        int minIndex = findMinIndex(arr, start, start);

        int temp = arr[start];
        arr[start] = arr[minIndex];
        arr[minIndex] = temp;

        selectionSort2(arr, start + 1);

    }

    // find index of minimum element
    public static int findMinIndex(int[] arr, int current, int minIndex) {
        if(current == arr.length){
            return minIndex;
        }
        if(arr[current] < arr[minIndex]){
            minIndex = current;
        }
        return findMinIndex(arr, current + 1, minIndex);
    }

    public static void main(String[] args) {
        int[] arr = new int[]{32, 21, 41, 65, 76, 14};
//        selectionSort(arr);
        selectionSort2(arr, 0);
        System.out.println(Arrays.toString(arr));

    }
}
