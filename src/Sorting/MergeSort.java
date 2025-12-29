package Sorting;

import java.util.Arrays;

public class MergeSort {

    public static void mergeSort(int[] arr,  int left, int right) {
        if(left < right) {
            int mid = (left + right)/2;

            // sort left half
            mergeSort(arr, left, mid);

            // sort right half
            mergeSort(arr, mid + 1, right);

            // merge both half
            merge(arr, left, mid, right);
        }

    }

    public static void merge(int[] arr,  int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        //copy data
        for (int i = 0; i < n1; i++) {
            L[i] = arr[left+i];
        }

        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid+1+j];
        }

        int i = 0, j = 0, k = left;

        while(i < n1 && j < n2){
            if(L[i] <= R[j]){
                arr[k] = L[i];
                i++;
            } else{
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while(i < n1){
            arr[k] = L[i];
            i++; k++;
        }
        while(j < n2){
            arr[k] = R[j];
            j++; k++;
        }

    }


    public static void main(String[] args) {
        int[] arr = {39, 3, 48 ,205, 32, 19, 23};
        mergeSort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));

    }
}
