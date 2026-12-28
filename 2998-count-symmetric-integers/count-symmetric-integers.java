class Solution {
    public int countSymmetricIntegers(int low, int high) {
       int ans=0;
            int l=low;
            int h=high;
    	for (int i=l; i<=h;i++){
    		int c=0;
    		int d=i;
    		while (d!=0){
    			c ++;
    			d=d/10;

    		}
    		if (c%2!=0){
    			continue;

    		}
    		int e=i;
    		int sumfirst=0;
    		int sumend=0;

    		for (int k=1; k<=c/2;k++){
    			int x=e%10;
    			sumend=sumend+x;
    			e=e/10;


    		}
    		for (int z=1; z<=c/2;z++){
    			int y=e%10;
    			sumfirst=sumfirst+y;
    			e=e/10;
    		}
    		if (sumfirst==sumend){
    			ans++;
    		}





    	}
    	return ans; 
    }
}