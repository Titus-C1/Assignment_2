package AssignmentOne;

public interface Two {
    void start();
}

class car implements Two{
    public void start(){
        System.out.println("Your car is old");
    }
}

class driver2{
    public static void main(String[] args) {
        car n=new car();
        n.start();
    }
}