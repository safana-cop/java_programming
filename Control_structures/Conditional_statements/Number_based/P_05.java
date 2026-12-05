import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("n:");
    int n=sc.nextInt();
    if(n>=100 && n<=999)
    System.out.println("Its a 3 digit number");
    else
    System.out.println("Its not a 3 digit number");
        }
}
