package LLD.LoggingFramework;

public class ErrorLogger extends LoggerHandler {

    public ErrorLogger(LogLevel level) {
        this.level = level;
    }

    @Override
    public void publishLog(String message, LogSinkSubject logSinkSubject) {
        String msg = "Error: " + message;
        logSinkSubject.notifyObservers(LogLevel.ERROR, msg);

    }
}
