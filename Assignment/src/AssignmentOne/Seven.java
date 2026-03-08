package AssignmentOne;

public class Seven {
     public void finalize(){
        System.out.println("gc is garbbage collector");
    }

    public static void main(String[] args) {
        Seven n=new Seven();
        n=null;
        System.gc();
    }
}