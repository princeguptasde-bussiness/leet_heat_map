class Solution {
    public int repeatedNTimes(int[] nums) {
        int n=nums.length;
        int ans=0;

        outer:
        for(int i =0;i<n;i++){
            
            for (int j=i+1;j<n;j++){
                if (nums[i]==nums[j]){
                    ans=nums[i];
                    break outer; 

                }
            }
           
        }
        return ans;
        
    }
}