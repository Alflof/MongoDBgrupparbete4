package se.iths.alfred.mongodbgrupparbete4;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.alfred.mongodbgrupparbete4.model.Game;
import se.iths.alfred.mongodbgrupparbete4.model.Movie;
import se.iths.alfred.mongodbgrupparbete4.model.Musik;
import se.iths.alfred.mongodbgrupparbete4.repository.GameRepository;
import se.iths.alfred.mongodbgrupparbete4.repository.MovieRepository;
import se.iths.alfred.mongodbgrupparbete4.repository.MusikRepository;

@SpringBootApplication
public class MongoDBgrupparbete4Application implements CommandLineRunner {
    @Value("${app.run.enabled:true}")
    private boolean runEnabled;

    private final GameRepository gameRepository;
    private final MovieRepository movieRepository;
    private final MusikRepository musikRepository;

    public MongoDBgrupparbete4Application(GameRepository gameRepository, MovieRepository movieRepository, MusikRepository musikRepository) {
        this.gameRepository = gameRepository;
        this.movieRepository = movieRepository;
        this.musikRepository = musikRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(MongoDBgrupparbete4Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        if (!runEnabled) {
            return;
        }

        Game game = new Game("The Last of Us");
        Movie movie = new Movie("Titanic 2", "Drama");
        Musik musik = new Musik("Dansband", "Lasse Stefans", "Peppelinos Bar");

        gameRepository.save(game);
        movieRepository.save(movie);
        musikRepository.save(musik);

        for (Game g : gameRepository.findAll()) {
            IO.println(game);
        }

        for (Movie m : movieRepository.findAll()) {
            IO.println(m);
        }

        for (Musik m : musikRepository.findAll()) {
            IO.println(m);
        }

    }
}
