import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorServer {

    public static void main(String[] args) {

        try {

            // Create the remote calculator object
            CalculatorImplementation calculator =
                    new CalculatorImplementation();

            // Start the RMI Registry on port 1099
            Registry registry =
                    LocateRegistry.createRegistry(1099);

            // Register the calculator object
            registry.rebind("CalculatorService", calculator);

            System.out.println("Calculator Server Started!");
            System.out.println("Waiting for client requests...");

        } catch (Exception e) {

            System.out.println("Server Error: " + e.getMessage());
            e.printStackTrace();

        }
    }
}