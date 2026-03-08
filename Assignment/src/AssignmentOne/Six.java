package AssignmentOne;

public class Six {
    String name;
    int usn;
    static String college="Sap";
    Six(String name,int usn){
        this.name=name;
        this.usn=usn;
    }

    void display(){
        System.out.println("Name: "+name);
        System.out.println("Usn: "+usn);
        System.out.println("College: "+college);
    }
}

class driver6{
    public static void main(String[] args) {

        Six s1=new Six("rr",4);
        Six s2=new Six("tt",9);
        s1.display();
        s2.display();
    }
}
