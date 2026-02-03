package org.example.logback;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogbackExample {

    private static final Logger logger = LoggerFactory.getLogger(LogbackExample.class);
    public static void main(String[] args) {
        logger.info("Application started");
        logger.debug("Debugging details...");
        logger.error("An error occurred");
    }
}
