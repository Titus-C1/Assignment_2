package AssignmentTwo;

class Nine extends Thread {

    public void run() {
        System.out.println("Thread is running");
    }

    public static void main(String[] args) {

        Nine t = new Nine();

        // New State
        System.out.println("State after creation: " + t.getState());

        // Runnable State
        t.start();
        System.out.println("State after start(): " + t.getState());

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        // Terminated State (after execution)
        System.out.println("State after execution: " + t.getState());
    }
}