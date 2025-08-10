import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Prog_3 {
    public static void main(String[] args) {
        List<Employee> EmployeeList = new ArrayList<Employee>();
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("*******************************");
            Employee obj = new Employee();

            System.out.println("Enter the Details of the employee");
            System.out.printf("Id: ");
            obj.setId(sc.nextInt());

            System.out.printf("Name: ");
            obj.setName(sc.next());

            System.out.printf("Salary: ");
            obj.setSalary(sc.nextInt());

            System.out.printf("Dept: ");
            obj.setDept(sc.nextInt());

            System.out.printf("Location: ");
            obj.setLocation(sc.next());

            System.out.println("**************************");

            EmployeeList.add(obj);
            System.out.println("Are you want to add more detail: Y/N");
            if (sc.next().equals("N")){
                break;
            }

        }

        int i=1;
        for(Employee x:EmployeeList){
            System.out.println("-------------Employee"+ i++ +"Detail-----------");
            System.out.println("Id: "+x.getId()+"\nName: "+x.getName()+"\nSalary: "+x.getSalary()+"\ndept: "+x.getDept()+"\nLocation: "+x.getLocation());
        }
    }
}

class Employee{
    private int id;
    private String name;
    private int salary;
    private int dept;
    private String location;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getDept() {
        return dept;
    }

    public void setDept(int dept) {
        this.dept = dept;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}