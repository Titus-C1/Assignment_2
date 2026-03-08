package AssignmentTwo;

class Six extends Thread {

    public void run() {
        System.out.println("Thread running using Thread class");
    }

    public static void main(String[] args) {
        Six t = new Six();
        t.start();   // start() belongs to Thread class
    }
}