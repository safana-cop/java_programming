import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int count=0;
        System.out.println("Enter n:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
            
            for(int i=0;i<n;i++){
                if(arr[i]==0){
                 count++;
                
                }

                } 
       System.out.print("The number of zeros in a array:"+count);
                }
             
            

 
        
    }  
