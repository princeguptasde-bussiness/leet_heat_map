class Solution {
    public boolean checkDivisibility(int n) {
        int x=n;
        int sum=0;
        int product=1;
        Boolean ans=false;
        while(x!=0){
            int a=x%10;
            sum=sum+a;
            product=product*a;
            x=x/10;
        }
        int d=sum+product;
        if(n%d==0){
           ans=true;
        }
        return ans;
        
    }
}