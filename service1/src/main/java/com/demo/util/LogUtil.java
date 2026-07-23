package com.demo.util;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;

@Slf4j
public class LogUtil {

    public static void info(Logger logger, String method, String correlationId, String message){
        logger.info("Method: {}, Correlation ID: {}, Message: {}", method, correlationId, message);
    }

    public static void debug(Logger logger, String method, String correlationId, String message){
        logger.debug("Method: {}, Correlation ID: {}, Message: {}", method, correlationId, message);
    }

    public static void error(Logger logger, String method, String correlationId, String message){
        logger.error("Method: {}, Correlation ID: {}, Message: {}", method, correlationId, message);
    }
}
