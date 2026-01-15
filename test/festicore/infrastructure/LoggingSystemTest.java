package festicore.infrastructure;

import org.junit.jupiter.api.Test;
import java.util.logging.Logger;
import java.util.logging.Handler;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.File;
import java.io.FileWriter;

public class LoggingSystemTest {

    @Test
    public void T07_shouldFilterLogsAccordingToPropertiesFile() throws Exception {
        // ARRANGE
        String propsPath = "test_config.properties";
        String logPath = "logs/test_output.log";

        // file created only for WARNING
        FileWriter writer = new FileWriter(propsPath);
        writer.write("log.level=WARNING");
        writer.close();

        LogConfig logConfig = new LogConfig(logPath, propsPath);
        Logger logger = logConfig.buildLogger("TestLogger");

        //ACT
        // Two message wrote
        logger.info("THIS_SHOULD_BE_INVISIBLE");
        logger.warning("THIS_SHOULD_BE_RECORDED");

        // Important: Close the “register” to force writing to disk.
        for (Handler h : logger.getHandlers()) {
            h.close();
        }

        //ASSERT
        String logContent = Files.readString(Paths.get(logPath));

        // Verify if the important message are marked
        if (!logContent.contains("THIS_SHOULD_BE_RECORDED")) {
            throw new Exception("T07 FAILED: The WARNING message was not found in the file!");
        }

        // Verify if the important message is missing (filter)
        if (logContent.contains("THIS_SHOULD_BE_INVISIBLE")) {
            throw new Exception("T07 FAILED: The INFO message was recorded but it should have been filtered!");
        }

        System.out.println("T07 SUCCESS: The .properties file correctly controls the log level.");

        // --- CLEANUP ---
        new File(propsPath).delete();
        new File(logPath).delete();
    }
}