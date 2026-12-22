package se.iths.alfred.mongodbgrupparbete4.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.mongodb.core.MongoTemplate;
import se.iths.alfred.mongodbgrupparbete4.model.Movie;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
public class MovieRepositoryTest {

@Autowired
    private MovieRepository movieRepository;
@Autowired
private MongoTemplate mongoTemplate;

@BeforeEach
    void setup(){
    IO.println("Ansluten databas: " + mongoTemplate.getDb().getName());
    assertEquals("mediashop_app_test",mongoTemplate.getDb().getName() );
    movieRepository.deleteAll();
}

@Test
    void saveAndGetMovie() {
        Movie movie = new Movie("Titanic", null);
        movieRepository.save(movie);

        Optional<Movie> optionalMovie = movieRepository.findById(movie.getId());
        assertTrue(optionalMovie.isPresent());

        Movie fromDatabase = optionalMovie.get();
        assertEquals(movie.getTitle(),fromDatabase.getTitle());
    }

@Test
    void nullTitleShouldThrowException(){
    Movie movie = new Movie(null,null);

    assertThrows(DataIntegrityViolationException.class,
            ()-> movieRepository.save(movie));
}
}
