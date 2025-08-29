public class EmployeeCopyConstructor {
    int Emp_id;
    String Emp_name;

    EmployeeCopyConstructor(int i, String name) {
        Emp_id = i;
        Emp_name = name;
    }

    // Copy Constructor
    EmployeeCopyConstructor(EmployeeCopyConstructor e) {
        Emp_id = e.Emp_id;
        Emp_name = e.Emp_name;
    }

    void printInfo() {
        System.out.println("Details of Employee are: " + Emp_id + " " + Emp_name);
    }

    public static void main(String[] args) {
        EmployeeCopyConstructor ecc = new EmployeeCopyConstructor(101, "ranjan");
        ecc.printInfo();

        // Copying using copy constructor
        EmployeeCopyConstructor copy = new EmployeeCopyConstructor(ecc);
        copy.printInfo();
    }
}