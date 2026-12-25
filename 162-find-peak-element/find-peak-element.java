class Solution {
    public int findPeakElement(int[] nums) {
        int n=nums.length;
        // j be the index of peak element
        int j=0;
        if(n==1){
            j=0;
        }
        else if(nums[0]>nums[1]){
           j=0;


        }
        else if (nums[n-1] > nums[n-2]){
            j=n-1;

            
        }else{
            for (int i=1;i<n-1;i++){
                if (nums[i]>nums[i-1] && nums[i]>nums[i+1]){
                    j=i;
                }
            }
        }
        return j;
    }
}