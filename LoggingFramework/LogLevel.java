package LLD.LoggingFramework;

public enum LogLevel {
    INFO(1),
    ERROR(2),
    DEBUG(3);

    private final int level;

    LogLevel(int value) {
        this.level = value;
    }

    public int getLevel() {
        return level;
    }
}
