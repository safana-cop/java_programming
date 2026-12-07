import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        System.out.println("Try clicking the Run button.");
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter the number N:");    
        int N=sc.nextInt();
        int fact=1;
        for(int i=1;i<=N;i++)
        fact=fact*i;
        System.out.println("The factorial of N is:"+fact);
        
    }
}
