import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("l:");
    double l =sc.nextInt();
    System.out.println("w:");
    double w =sc.nextInt();
    System.out.println("h:");
    double h =sc.nextInt();
        System.out.println("The surface area of a cuboid is:"+(2*(l*w+l*h+w*h)));
        System.out.println("The volume of a cuboid is:"+(l*w*h));
       
    }
}
