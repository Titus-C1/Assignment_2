package AssignmentTwo;

class Seven implements Runnable {

    public void run() {
        System.out.println("Thread is running using Runnable interface");
    }

    public static void main(String[] args) {
        Seven obj = new Seven();
        Thread t = new Thread(obj);
        t.start();
    }
}