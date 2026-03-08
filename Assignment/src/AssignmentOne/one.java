package AssignmentOne;

abstract public class one {
    abstract void dis();
}

class to extends one{
    void dis(){
        System.out.println("hi");
    }
}

class driver1{
    static void main(String[] args) {
        to sc=new to();
        sc.dis();
    }
}