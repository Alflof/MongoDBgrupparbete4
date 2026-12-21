package se.iths.alfred.mongodbgrupparbete4.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.alfred.mongodbgrupparbete4.model.Game;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
public class GameRepositoryTest {

    @Autowired
    private GameRepository gameRepository;

    @BeforeEach
    void setUp() {
        gameRepository.deleteAll();
    }

    @Test
    void saveAndVerifyMessageSaved() {
        String title = "Ocarina of Time";
        Game game = new Game(title);
        gameRepository.save(game);
        Optional<Game> optional = gameRepository.findById(game.getId());
        assertTrue(optional.isPresent());
        Game fromDatabase = optional.get();
        assertEquals(title, fromDatabase.getTitle());
    }

    @Test
    void nullTitleShouldThrowException() {
        Game game = new Game(null);
        assertThrows(DataIntegrityViolationException.class, () -> gameRepository.save(game));
    }
}
