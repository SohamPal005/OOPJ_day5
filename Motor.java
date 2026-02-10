package LAB_5;

interface Motor {

    final int CAPACITY = 10;

    void run();
    void consume();
}

class WashingMachine implements Motor {

    public void run() {
        System.out.println("Washing machine is running");
    }

    public void consume() {
        System.out.println("Washing machine is consuming water.");
    }
}

class MotorDriver {
    public static void main (String[] args) {
        Motor ws = new WashingMachine();
        System.out.println("Capacity of the motor is: " + ws.CAPACITY);
    }
}
