package LLD.LoggingFramework;

public class DebugLogger extends LoggerHandler {

    public DebugLogger(LogLevel level) {
        this.level = level;
    }

    @Override
    public void publishLog(String message, LogSinkSubject logSinkSubject) {
        String msg = "Debug: " + message;
        logSinkSubject.notifyObservers(LogLevel.DEBUG, msg);
    }
}
