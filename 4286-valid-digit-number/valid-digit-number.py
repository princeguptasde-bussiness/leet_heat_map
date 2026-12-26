class Solution:
    def validDigit(self, n: int, x: int) -> bool:
        list=[]
        c=0
        if(n==0):
            return False
        while(n!=0):
            a=n%10
            list.append(a) 
            n=n//10
            c+=1
        if(list[c-1]==x):
            return False
        for i in range(c-1):
            if (list[i]==x):
                return True

        return False    

        