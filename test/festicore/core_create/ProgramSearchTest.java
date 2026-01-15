package festicore.core_create;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.time.ZoneId;

public class ProgramSearchTest {

    @Test
    public void T03_shouldFilterConcertsByDateAndStage() throws Exception {
        //ARRANGE
        // Setup the festival environment
        LocalDate start = LocalDate.of(2025, 7, 15);
        LocalDate end = LocalDate.of(2025, 7, 17);
        Festival festival = new Festival("Festicore 2025", start, end, Locale.FRANCE, ZoneId.of("Europe/Paris"));

        // Setup Stages
        Stage mainStage = new Stage("Main Stage", 5000);
        Stage greenStage = new Stage("Green Stage", 2000);
        festival.addStage(mainStage);
        festival.addStage(greenStage);

        // Setup Artists
        Artist daftPunk = new Artist("Daft Punk", 100);
        Artist justice = new Artist("Justice", 90);

        // Create Concerts
        // Target: 15/07/2025 on Main Stage
        Concert targetConcert = new Concert(
                LocalDateTime.of(2025, 7, 15, 20, 0),
                Duration.ofHours(2),
                daftPunk,
                mainStage
        );

        // Noise 1: Same date, wrong stage
        Concert noise1 = new Concert(
                LocalDateTime.of(2025, 7, 15, 21, 0),
                Duration.ofHours(1),
                justice,
                greenStage
        );

        // Noise 2: Wrong date, same stage
        Concert noise2 = new Concert(
                LocalDateTime.of(2025, 7, 16, 20, 0),
                Duration.ofHours(2),
                daftPunk,
                mainStage
        );

        festival.scheduleConcert(targetConcert);
        festival.scheduleConcert(noise1);
        festival.scheduleConcert(noise2);

        // ACT
        // Searching for 15/07/2025 on "Main Stage"
        LocalDate searchDate = LocalDate.of(2025, 7, 15);
        String searchStage = "Main Stage";

        List<Concert> results = festival.searchProgram(searchDate, searchStage);

        //ASSERT
        // Check if we found exactly 1 concert
        if (results.size() != 1) {
            throw new Exception("T03 FAILED: Expected 1 concert but found " + results.size());
        }

        Concert found = results.get(0);

        //verify composition: can we reach the Artist name and Stage name?
        if (!found.getArtist().getName().equals("Daft Punk")) {
            throw new Exception("T03 FAILED: Artist name mismatch!");
        }

        if (!found.getStage().getName().equals("Main Stage")) {
            throw new Exception("T03 FAILED: Stage name mismatch!");
        }

        System.out.println("T03 SUCCESS | Search Results for " + searchDate + " on " + searchStage + ":");
        System.out.println("   -> Found: " + found.getArtist().getName() + " (Composition Verified)");
    }
}