package SearchingAndSortingProblems;

// nums = [4,5,6,7,0,1,2]
// target = 0
// Output = 4

public class SearchRotatedArray {

    //Brute-Force
    public static int searchBruteForce(int[] arr, int key) {
        int low = 0;
        int high = arr.length - 1;
        for(int i = low; i <= high; i++){
            if(arr[i] == key){
                return i;
            }
        }
        return -1;
    }


    //Modified Binary Search
    public static int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Case-1: found target
            if(nums[mid] == target) {
                return mid;
            }

            // Case-2: Left half is sorted
            if(nums[low] <= nums[mid]) {
                if(nums[low] <= target && target < nums[mid]) {
                    high = mid - 1;
                } else  {
                    low = mid + 1;
                }
            }
            // Case-3: right half is sorted
            else{
                if (nums[mid] < target && target <= nums[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }



        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {4,5,6,7,0,1,2};
        int target = 0;
        System.out.println(search(nums, target)); // Output: 4

        System.out.println(searchBruteForce(nums, target));
    }
}
