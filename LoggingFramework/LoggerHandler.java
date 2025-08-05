package LLD.LoggingFramework;

public abstract class LoggerHandler {

    private LoggerHandler nextLoggerHandler;

    public LogLevel level;


    public void setNextLoggerHandler(LoggerHandler nextLoggerHandler) {
        this.nextLoggerHandler = nextLoggerHandler;
    }

    public void log(LogLevel logLevel, String message, LogSinkSubject logSinkSubject) {
        if (this.level.getLevel() == logLevel.getLevel()) {
            publishLog(message, logSinkSubject);
        }

        if (nextLoggerHandler != null) {
            nextLoggerHandler.log(logLevel, message, logSinkSubject);
        }
    }


    public abstract void publishLog(String message, LogSinkSubject logSinkSubject);

}
