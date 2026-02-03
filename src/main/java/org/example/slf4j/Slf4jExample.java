package org.example.slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Slf4jExample {

    private static final Logger logger = LoggerFactory.getLogger(Slf4jExample.class);
    public static void main(String[] args) {
        logger.info("Application started");
        logger.debug("Debugging details...");
        logger.error("An error occurred");
    }
}
