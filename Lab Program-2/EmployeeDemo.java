package lab.programs;

class Employee{
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display(){
        System.out.println("Id:"+id);
        System.out.println("Name:"+name);
        System.out.println("salary:"+salary);
        System.out.println("--------------------------");
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee e1=new Employee(1,"Shrav",150000);
        Employee e2=new Employee(2,"Ganga",100000);
        Employee e3=new Employee(3,"Lovv",190000);

        e1.display();
        e2.display();
        e3.display();

    }
}