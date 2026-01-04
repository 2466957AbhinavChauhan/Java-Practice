class Employee {
    private String name;

    // public Employee(){

    // }
    public Employee(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void getDetail(){
        System.out.println("Name: "+this.name);
    }
}

class Manager extends Employee {

    // private String name;
    private int salary ;

    public Manager(String name ,int salary){
        super(name);
       /*
       this.name=name;
       */
        this.salary= salary;
    }

    public int getSalary(){
        return this.salary;
    }

    @Override
    public void getDetail(){
        System.out.println("Name: "+getName()+" Salary: "+this.salary);
        // System.out.println("Name: "+this.name+" Salary: "+this.salary);
    }

}

public class Inheritance {
    public static void main(String[] args) {
        
        Employee e = new Employee("Abhi");
        Employee em = new Manager("Rana", 1000000 );

        e.getDetail();
        em.getDetail();
    }
}
