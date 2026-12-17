import java.util.*;
class Employee{
    int e_id;
    String e_name;
    int salary;
    void display(){
        System.out.println("Employee ID:"+e_id);
        System.out.println("Employee_name:"+e_name);
        System.out.println("Salary:"+salary);
    }
}
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Employee e[]=new Employee[n];
        for(int i=0;i<n;i++){
            int e_id=sc.nextInt();
            String e_name=sc.next();
            int salary=sc.nextInt();
            e[i]=new Employee();
            e[i].e_id=e_id;
            e[i].e_name=e_name;
            e[i].salary=salary;
            
            
        }
        for(Employee i:e){
            i.display();
        }
    }
}
