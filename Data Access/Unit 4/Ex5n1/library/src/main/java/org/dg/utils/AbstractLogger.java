package org.dg.utils;

public class AbstractLogger {

    protected final ApplicationLogger logger;

    public AbstractLogger(ApplicationLogger logger) {
        this.logger = logger;
    }

    protected void logInfo(String message) {
        logger.log(message, ApplicationLogger.LogLevel.INFO);
    }

    protected void logError(String message) {
        logger.log(message, ApplicationLogger.LogLevel.ERROR);
    }

    protected void logWarning(String message) {
        logger.log(message, ApplicationLogger.LogLevel.WARNING);
    }
}
