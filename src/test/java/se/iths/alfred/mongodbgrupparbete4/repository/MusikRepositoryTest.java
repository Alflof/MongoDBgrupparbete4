package se.iths.alfred.mongodbgrupparbete4.repository;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;

public class MusikRepositoryTest {

    @DataMongoTest
    public static class MusicRepositoryTest {


        @Autowired
        private MusikRepository musikRepository;


        @BeforeEach
        void Setup() {
            //message delete all


        }
    }
}
