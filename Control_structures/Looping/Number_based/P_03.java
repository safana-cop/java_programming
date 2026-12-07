class Solution {
    public boolean isStrong(int n) {
        if(n<=0)
        return false;
        int org=n;
        int sum=0;
        
         while(n>0){
              int digit = n % 10;
         int fact=1;
        for(int i=1;i<=digit;i++){
        fact=fact*i;
        }
        sum=sum+fact;
        n=n/10;
         }
         return sum==org;
        
        
    }
}
