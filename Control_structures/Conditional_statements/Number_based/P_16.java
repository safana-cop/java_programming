import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("n:");
    int n=sc.nextInt();
    if(n%2==0 && n%5==0){
        if(n%8!=0)
    System.out.println("It is divisble by both 2 and 5 and not by 8");
        else
    System.out.println("It is  divisble by both 2 and 5 and divisble by 8");
    }
    else
    System.out.println("It is  not divisble by both 2 and 5" );
    
    
    }
}
