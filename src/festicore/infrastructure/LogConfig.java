package festicore.infrastructure;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.*;

//Configuration class for the application's logging system.

public class LogConfig {

    private Path logFilePath;
    private Level level;

    public LogConfig(String fileName, Level level) {
        this.logFilePath = Paths.get(fileName);
        this.level = level;
    }

    //Instantiates and configures a Logger according TO the set parameters
    public Logger buildLogger(String name){
        Logger logger = Logger.getLogger(name);

        try {
            // Ensure the directory exists before creating the log file
            if (logFilePath.getParent() != null) {
                Files.createDirectories(logFilePath.getParent());
            }

            // Create a FileHandler that appends to the file (true)
            FileHandler fileHandler = new FileHandler(logFilePath.toString(), true);
            fileHandler.setFormatter(new SimpleFormatter());

            // Apply configuration to the logger
            logger.addHandler(fileHandler);
            logger.setLevel(this.level);

            // Prevent logs from being sent to the parent console logger multiple times
            logger.setUseParentHandlers(true);

        } catch (IOException e) {
            System.err.println("Logger initialization failed: " + e.getMessage());
        }

        return logger;
    }
}