package festicore.infrastructure;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;
import java.util.logging.*;

/**
 * Configures Java logging system with file output and level from properties.
 * 
 * Reads log level from properties file and creates file handlers with
 * automatic directory creation. Falls back to INFO level if configuration
 * cannot be loaded.
 */
public class LogConfig {

    private Path logFilePath;
    private Level level;

    /**
     * Creates log configuration from file path and properties.
     * 
     * Automatically creates parent directories if needed. Reads log level
     * from properties file (defaults to INFO if missing or invalid).
     * 
     * @param logFileName Path where log file will be written
     * @param propertiesPath Path to config.properties file containing log.level
     */
    public LogConfig(String logFileName, String propertiesPath) {
        this.logFilePath = Paths.get(logFileName);
        this.level = loadLevelFromProperties(propertiesPath);
    }

    private Level loadLevelFromProperties(String path) {
        Properties props = new Properties();
        try (InputStream input = new FileInputStream(path)) {
            props.load(input);
            String levelString = props.getProperty("log.level", "INFO");
            return Level.parse(levelString.toUpperCase());
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Could not load config, defaulting to INFO: " + e.getMessage());
            return Level.INFO;
        }
    }

    /**
     * Builds a configured logger with file handler and level.
     * 
     * Creates directories if needed, adds file handler with simple formatter,
     * and applies the configured log level. Returns logger even if file handler
     * creation fails (errors are logged to stderr).
     * 
     * @param name Logger name (typically class name)
     * @return Configured Logger instance with file handler attached
     */
    public Logger buildLogger(String name) {
        Logger logger = Logger.getLogger(name);
        try {
            if (logFilePath.getParent() != null) {
                Files.createDirectories(logFilePath.getParent());
            }

            FileHandler fileHandler = new FileHandler(logFilePath.toString(), true);
            fileHandler.setFormatter(new SimpleFormatter());

            logger.addHandler(fileHandler);
            logger.setLevel(this.level);
            logger.setUseParentHandlers(true);

        } catch (IOException e) {
            System.err.println("Logger initialization failed: " + e.getMessage());
        }
        return logger;
    }
}