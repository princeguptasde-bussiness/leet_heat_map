class Solution {
    public int searchInsert(int[] nums, int target) {
        int ans=0;
        int n=nums.length;
        if( n==1){
            if (target>nums[0]){
                ans=1;
                return ans;
            }
            else{
                return ans;
            }
            
        }
        
        for (int i =0;i<n ;i++){
            if (nums[i]==target){
                ans=i;
                return ans ;
            }


        }
        for (int j=0;j<n-1; j++){
            if (target>nums[j] & target<nums[j+1]){
                ans=j+1;
                return ans;
            } else if(target>nums[n-1]){
                ans=n;
    
            }
        }
        return ans;

        
    }
}