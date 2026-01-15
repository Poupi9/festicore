package festicore.infrastructure;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;
import java.util.logging.*;

public class LogConfig {

    private Path logFilePath;
    private Level level;

    /**
     * @param logFileName The path where the log file will be written.
     * @param propertiesPath The path to the config.properties file.
     */
    public LogConfig(String logFileName, String propertiesPath) {
        this.logFilePath = Paths.get(logFileName); //memorize the name of the log file
        this.level = loadLevelFromProperties(propertiesPath); //read the level (INFO/WARNING) in the .properties file.
    }

    // Helper method to read the .properties file
    private Level loadLevelFromProperties(String path) {
        Properties props = new Properties();
        try (InputStream input = new FileInputStream(path)) {
            props.load(input);
            String levelString = props.getProperty("log.level", "INFO");
            // Level.parse converts the String (e.g., "WARNING") into a Level object
            return Level.parse(levelString.toUpperCase());
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Could not load config, defaulting to INFO: " + e.getMessage());
            return Level.INFO;
        }
    }

    public Logger buildLogger(String name) {
        Logger logger = Logger.getLogger(name);
        try {
            if (logFilePath.getParent() != null) {
                Files.createDirectories(logFilePath.getParent());
            }

            FileHandler fileHandler = new FileHandler(logFilePath.toString(), true);
            fileHandler.setFormatter(new SimpleFormatter());

            logger.addHandler(fileHandler);
            logger.setLevel(this.level); // The level loaded from the file is applied here
            logger.setUseParentHandlers(true);

        } catch (IOException e) {
            System.err.println("Logger initialization failed: " + e.getMessage());
        }
        return logger;
    }
}