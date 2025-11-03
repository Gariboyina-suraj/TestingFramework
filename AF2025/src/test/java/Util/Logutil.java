package Util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Logutil {
    private static Logger logger;

    // Initialize logger for a given class
    public static Logger getLogger(Class<?> clazz) {
        if (logger == null) {
            logger = LogManager.getLogger(clazz);
        }
        return logger;
    }

    // Sample log methods (Optional)
    public static void info(String message) {
        logger.info(message);
    }

    public static void error(String message) {
        logger.error(message);
    }

    public static void warn(String message) {
        logger.warn(message);
    }

    public static void debug(String message) {
        logger.debug(message);
    }
    
}
