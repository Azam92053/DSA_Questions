// stablity and time complexity of merge sort is O(n log n) in all cases, because we are dividing the array into two halves and then merging them back together, the time complexity of dividing the array is O(log n) and the time complexity of merging the two halves is O(n), so the overall time complexity is O(n log n). Merge sort is a stable sorting algorithm because it preserves the relative order of equal elements, this means that if two elements are equal, they will remain in the same order after sorting as they were before sorting. 
// In comparison to quick sort, merge sort is more efficient for sorting large datasets because it has a better worst-case time complexity of O(n log n) compared to quick sort's worst-case time complexity of O(n^2). However, quick sort is generally faster than merge sort for small datasets because it has a smaller constant factor and better cache performance.


public class MergeSort {
    public void main(String args[]){
        
        int arr[] = {38, 27, 43, 3, 9, 82, 10};


        mergeSort(arr, 0, arr.length - 1);
    }

    public void mergeSort(int[] arr, int left, int right){
        if(left > right){
            return;
        }

        int mid = left + (right - left)/ 2;

        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);

        merge(arr,left, mid, right);

    }

    public void merge(int[] arr, int left, int mid, int right){
        // why temp arr length is right - left + 1? because we are merging two subarrays, the first subarray is from left to mid and the second subarray is from mid + 1 to right, so the total number of elements in the merged array will be (mid - left + 1) + (right - mid) = right - left + 1, this is the reason why we need to create a temp array of size right - left + 1 to store the merged result.
        int temp[] = new int[right -left + 1];
        int i = left;
        int j = mid + 1;
        int k = 0; 
        while(i <= mid && j <= right){
            if(arr[i] < arr[j]){
                temp[k++] = arr[i++];
            }
            else{
                temp[k++] = arr[j++];
            }
        }
        while(i <= mid){
            temp[k++] = arr[i++];
        }
        while(j <= right){
            temp[k++] = arr[j++];
        }
        // why this loop? because we are merging in temp array, we need to copy back to original array, we can also do merging in original array but that will be more complex and less efficient, so we use temp array to store the merged result and then copy back to original array, this is a common technique used in merge sort algorithm, it helps to keep the code simple and easy to understand, it also helps to avoid overwriting the original array while merging, which can lead to incorrect results.
        // why left + l? because we are merging in temp array, we need to copy back to original array, we need to start copying from left index of original array, so we use left + l to get the correct index in original array, if we use l alone it will start copying from index 0 of original array which is not correct, we need to start copying from left index of original array, so we use left + l to get the correct index in original array.
        for(int l = 0; l < temp.length; l++){
            arr[left + l] = temp[l];
        }

    }
}
