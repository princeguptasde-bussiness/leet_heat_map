class Solution {
    public int[] shuffle(int[] nums, int n) {
        int [] arr1=new int[n];
        int[] arr2=new int[n];
         int count=0;
        for(int i=0;i<n;i++){
            arr1[i]=nums[i];
            arr2[i]=nums[n+i];
        }
        int[] ans=new int[2*n];
        for (int i=0;i<2*n ;i++){
            if (i%2==0){
                ans[i]=arr1[count];
                count++;
            }
            else{
                ans[i]=arr2[count-1];
            }
            



        }

        
        return ans;
    }
}