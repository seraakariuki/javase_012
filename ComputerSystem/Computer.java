// Computer.java
public class Computer {

    private String brand;
    private String model;
    private double price;

    // Constructor
    public Computer(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    // Display basic computer info
    public void displayComputerInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: $" + price);
    }

    // -------- Static Nested Class --------
    public static class Processor {

        private String type;
        private double speed; // in GHz
        private int cores;

        public Processor(String type, double speed, int cores) {
            this.type = type;
            this.speed = speed;
            this.cores = cores;
        }

        public void displayProcessorInfo() {
            System.out.println("Processor Type: " + type);
            System.out.println("Speed: " + speed + " GHz");
            System.out.println("Cores: " + cores);
        }
    }

    // -------- Inner Class --------
    public class Memory {

        private int ram; // in GB
        private int storage; // in GB

        public Memory(int ram, int storage) {
            this.ram = ram;
            this.storage = storage;
        }

        public void displayMemoryInfo() {
            System.out.println("RAM: " + ram + " GB");
            System.out.println("Storage: " + storage + " GB");
        }
    }
}
