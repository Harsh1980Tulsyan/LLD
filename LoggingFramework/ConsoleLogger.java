package LLD.LoggingFramework;

public class ConsoleLogger implements LogObserver {
    public void log(String message) {
        System.out.println("Logging into Console: " + message);
    }
}
