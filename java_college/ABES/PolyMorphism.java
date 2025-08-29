class EmployeePloy {
    String Emp_name;

    void details() {
        System.out.println("Name: " + Emp_name);
        
    }

    void details(int salary) {
        System.out.println("Salary: " + salary);
    }

    void details(String company) {
        System.out.println("Institute name: " + company);
    }
}

public class PolyMorphism {
    public static void main(String[] args) {
        EmployeePloy ep = new EmployeePloy();
        
        ep.Emp_name = "Ranjan";
        ep.details();
        ep.details(100);
        ep.details("infpsysis");
    }
}
