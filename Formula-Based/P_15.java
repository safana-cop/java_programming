import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("r:");
    double r=sc.nextDouble();
    System.out.println("h:");
    double h=sc.nextDouble();

        System.out.println("The surface area of a cylinder is:"+(2*3.14*r*(r+h)));
        System.out.println("The volume of a cylinder is:"+(3.14*r*r*h));
       
    }
}
