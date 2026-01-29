// ComputerTest.java
public class ComputerTest {

    public static void main(String[] args) {

        // Create first computer
        Computer comp1 = new Computer("Dell", "XPS 15", 1500);

        // Create static nested class (Processor)
        Computer.Processor cpu1 = new Computer.Processor("Intel i7", 3.6, 8);

        // Create inner class (Memory)
        Computer.Memory ram1 = comp1.new Memory(16, 512);

        // Display info
        System.out.println("---- Computer 1 ----");
        comp1.displayComputerInfo();
        cpu1.displayProcessorInfo();
        ram1.displayMemoryInfo();

        // Create second computer
        Computer comp2 = new Computer("Apple", "MacBook Pro", 2500);
        Computer.Processor cpu2 = new Computer.Processor("M1 Pro", 3.2, 10);
        Computer.Memory ram2 = comp2.new Memory(32, 1024);

        System.out.println("\n---- Computer 2 ----");
        comp2.displayComputerInfo();
        cpu2.displayProcessorInfo();
        ram2.displayMemoryInfo();
    }
}
