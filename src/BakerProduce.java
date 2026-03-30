// The supermarket now sells on-site freshly made Egg Tarts, prepared in real-time:

// One producer thread represents the baker making Egg Tarts.
// Two consumer threads represent two customers trying to buy Egg Tarts concurrently.
// Rules:

// The baker produces one Egg Tart every 3 seconds.

public class BakerProduce {
    public void startBaking() {
        EggTartStock stock = new EggTartStock();
        // producing thread
        Thread bakerThread = new Thread(() -> {
            try {
                while (true) {
                    stock.produce();
                    Thread.sleep(3000); 
                    // The baker produces one Egg Tart every 3 seconds.
                    // Simulate time taken to bake an Egg Tart
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Baker");

        // consuming threads
        Thread EggtartCheckout = new Thread(() -> {
            try {
                while (true) {
                    stock.consume("Customer 1");
                    Thread.sleep(5000); // Simulate time taken for a customer to buy an Egg Tart
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Customer 1");
        bakerThread.start();
        EggtartCheckout.start();
    }
}

class EggTartStock {
    private int stock = 0;

    // Production pauses when the stock reaches 6 tarts, and resumes once the number falls below 6.
    public synchronized void produce() throws InterruptedException {
        while (stock >= 6) {
            wait();
        }
        stock++;
        System.out.println("Baker produced an Egg Tart. Current stock: " + stock);
        notifyAll();
    }
    // Each customer thread tries to buy one Egg Tart at a time.
    // If no Egg Tarts are available, the customer waits until one is baked.
    public synchronized void consume(String customerName) throws InterruptedException {
        while (stock <= 0) {
            wait();
        }
        stock--;
        System.out.println(customerName + " bought an Egg Tart. Current stock: " + stock);
        notifyAll();
    }
}
