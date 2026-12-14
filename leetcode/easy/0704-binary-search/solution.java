class Solution {
    public int search(int[] nums, int target) {
        int s = nums.length;
        int low =0;
        int high = s-1;
        

        while(low <= high){ //= is important because of single element passes
        int mid = low + (high - low) /2;
            if(nums[mid] == target){
                return mid;
            }
            else if( nums[mid]  > target){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return -1;
    }
}