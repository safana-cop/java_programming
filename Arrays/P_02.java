import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=0;
        System.out.println("Enter n:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
            for(int i=1;i<=n-1;i++){
            arr[i]=arr[i]+arr[i-1];
                
        
        }
 for(int i=0;i<=n-1;i++){
     System.out.print(arr[i]+" ");
 }
        
    }
}
