class Solution {
    public int firstSearch(int[] arr, int k) {
        // Code Here
        int low = 0;
        int high = arr.length - 1;
        int ans = -1;
        while(low <= high)
        {
            int mid = low + (high - low)/2;
            
            if(k < arr[mid])
            {
                high = mid - 1;
            }
            else
            if(k > arr[mid])
            {
                low = mid + 1;
            }
            else
            {
                 ans = mid;
                high = mid - 1;
            }
        }
        return ans;
    }
}
