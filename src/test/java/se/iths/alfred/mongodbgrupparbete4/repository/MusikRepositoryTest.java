package se.iths.alfred.mongodbgrupparbete4.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.mongodb.core.MongoTemplate;
import se.iths.alfred.mongodbgrupparbete4.model.Musik;

import java.util.Optional;

//import static jdk.jfr.internal.tool.Command.title;
import static org.junit.jupiter.api.Assertions.*;


@DataMongoTest
    public class MusikRepositoryTest {


        @Autowired
        private MongoTemplate mongoTemplate;
        @Autowired
        private MusikRepository musikRepository;


        @BeforeEach
        void Setup() {
            musikRepository.deleteAll();
            IO.println("Ansluten databas: " +
                    mongoTemplate.getDb().getName());


        }

        @Test
        void SaveAndVerifyMessageSaved() {

            // String genre = "Dandsband";
            // String artist = "LasseStefanz";
            String title = "Peppelinos bar";

            Musik musik = new Musik(title);
            musikRepository.save(musik);
            Optional<Musik> optional = musikRepository.findById(musik.getId());
            assertTrue(optional.isPresent());
            Musik fromDatabase = optional.get();
            assertEquals(title, fromDatabase.getTitle());

        }
            @Test
            void nullTitleShouldThrowException() {
            Musik musik = new Musik(null);
            assertThrows(DataIntegrityViolationException.class, () -> musikRepository.save(musik));



            }
            }





