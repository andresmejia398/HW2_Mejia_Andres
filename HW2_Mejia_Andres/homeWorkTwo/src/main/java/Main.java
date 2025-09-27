public class Main {
    public static void attemptToChangePrimitive(int val) {
        System.out.println("Inside method, parameter 'val' starts as: " + val);
        val = 99; // Local change
        System.out.println("Inside method, parameter 'val' is now: " + val);
    }

    public static void resetPoint(Point p){
	// Mutating the same object would be visible to caller (here move(0,0) does nothing)
        p.move(0, 0);

        // Reassigning the parameter only changes the local reference
        p = new Point(0, 0);
    }

    // Used for Exercise 5
    public static int sumCoordinates(Point... points) {
        // Implementation needed for Exercise 5
	int sum = 0;
        for (Point pt : points) {
            sum += pt.x;
        }
        return sum;
    }

    public static void main(String[] args) {
        // --- Implement all exercises here ---
        System.out.println("Hello World!");
	
	// Exercise 1: Object creation & state access
        Point startPoint;                       // declare
        startPoint = new Point(10, 20);         // instantiate
        System.out.println("startPoint.x = " + startPoint.x); // direct field access
        startPoint.move(5, -3);
        System.out.print("startPoint after move: ");
        startPoint.printState();

        // Exercise 2: Parameter passing by value
        int originalValue = 50;
        attemptToChangePrimitive(originalValue);
        System.out.println("originalValue after return = " + originalValue);
        // Java always passes by value: primitives are copied, so changes in the method don't affect the caller.

        Point refPoint = new Point(7, 9);
        resetPoint(refPoint);
        System.out.print("refPoint after resetPoint: ");
        refPoint.printState();
        // Mutating the same object would be visible; reassigning the parameter is not.

        // Exercise 3: Constructor chaining test (Point() -> this(0))
        Point zeroPoint = new Point();
        System.out.print("zeroPoint (expected (0, 0)): ");
        zeroPoint.printState();

        // Exercise 4: Inheritance + super(...)
        Microwave mw = new Microwave(800, 120);
        System.out.println("Microwave constructed with super(startPower).");

        // Exercise 5: Varargs calls
        Point p1 = new Point(1, 2), p2 = new Point(3, 4), p3 = new Point(5, 6);
        System.out.println("sumCoordinates(p1, p2, p3) = " + sumCoordinates(p1, p2, p3));
        Point[] arr = { new Point(10, 0), new Point(20, 0), new Point(30, 0) };
        System.out.println("sumCoordinates(arr) = " + sumCoordinates(arr));

        // Exercise 6: Overriding
        System.out.println("Microwave printDescription():");
        mw.printDescription();

        // Exercise 7: Polymorphism (upcasting)
        Device d1 = new Device(100);
        Microwave m1 = new Microwave(900, 180);
        Device polyDevice = m1; // implicit upcast
        System.out.println("polyDevice.printDescription():");
        polyDevice.printDescription();
        // Dynamic dispatch: runtime type is Microwave, so Microwave.printDescription() runs.

        // Exercise 8: Safe downcasting
        // polyDevice.heatFood(); // would NOT compile: Device doesn't declare heatFood()
        if (polyDevice instanceof Microwave) {
            Microwave casted = (Microwave) polyDevice; // safe downcast
            casted.heatFood();
        }

        System.out.println("=== End Exercises ===");

    }

}
