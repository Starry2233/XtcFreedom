package com.xtc.log;

public interface ILogger {
    void close();
    void flush();
    void log(Level level, String tag, String msg, Throwable tr);

    enum Level {
        Verbose("V"),
        Debug("D"),
        Info("I"),
        Warning("W"),
        Error("E"),
        Assert("A"),
        None("");

        public final String consoleName;

        Level(String consoleName) {
            this.consoleName = consoleName;
        }

        public static Level intToLevel(int i) throws NoSuchLevelException {
            try {
                return values()[i];
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new NoSuchLevelException(i);
            }
        }

        public static class NoSuchLevelException extends Exception {
            NoSuchLevelException(int i) {
                super("No such log level: " + i);
            }
        }
    }
}
