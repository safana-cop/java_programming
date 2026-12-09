import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sum=0;
        System.out.println("Enter n:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
            
            for(int i=0;i<n;i++){
                if(i%2==0){
                 sum=sum+arr[i];
                }
                  else{
                  sum=sum-arr[i];
                }    
                }
              System.out.print(sum+" ");
            

 }
        
    }  
