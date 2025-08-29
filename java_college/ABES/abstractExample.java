abstract class College{
    abstract void Register();
    abstract void Infrastructure();
    abstract void Student();
    abstract void Staff();

    void medicalfacility(){
        System.out.println("Medical facility are optional");
    }
}

class KIETT extends College{
    void Register(){
        System.out.println("kiet is reg with aktu");

    }
    void Infrastructure(){
        System.out.println("classroom and lab");
    }
    void Student(){
        System.out.println("add through couns.");
    }
    void Staff(){
        System.out.println("yes");
    }
    void medicalfacility(){
        System.out.println("y");

    }

}

public class abstractExample{
    public static void main(String[] args) {
        College cg;
        cg=new KIETT();
        cg.Register();
        cg.Infrastructure();
        cg.Student();
        cg.Staff();
        cg.medicalfacility();
    }
}