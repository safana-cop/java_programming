// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.Scanner;
public class Main {
    static void secmax(int n,int[]arr){
       
       
       
        int max=Integer.MIN_VALUE;
        int secmax=Integer.MIN_VALUE;
       
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                secmax=max;
                max=arr[i];
            }
            else if(arr[i]>secmax && arr[i]!=max){
                secmax=arr[i];
            }
           
        }
        System.out.println(secmax);
    }

    
public static void main(String[] args){
      Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
int arr[]=new int[n];
     for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
    
    
    secmax(n,arr);
    

}   
    }
