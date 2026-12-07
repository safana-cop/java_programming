class Solution {
    public boolean armstrongNumber(int n) {      
        int count=0;
        int og=n;
        while(n>0){
            count++;
            n=n/10;
        }
        int temp=og;
        double sum=0;
        while(temp>0){
            int digi=temp%10;
            sum=sum+Math.pow(digi,count);
            temp=temp/10;

        }
    return sum==og;

    }
}
