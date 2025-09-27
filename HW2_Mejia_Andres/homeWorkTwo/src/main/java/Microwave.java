public class Microwave extends Device {
    private int maxTime; // subclass-specific field

    // Constructor: must call super(startPower) first to init inherited powerLevel
    public Microwave(int startPower, int maxCookingTime) {
        super(startPower);
        this.maxTime = maxCookingTime;
    }

    // Override: call superclass implementation first, then add Microwave-specific detail
    @Override
    public void printDescription() {
        super.printDescription();
        System.out.println("Max cooking time: " + maxTime + " seconds.");
    }

    // For downcasting demo
    public void heatFood() {
        System.out.println("Food is heating.");
    }
}