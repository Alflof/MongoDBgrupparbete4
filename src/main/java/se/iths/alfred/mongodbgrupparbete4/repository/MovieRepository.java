package se.iths.alfred.mongodbgrupparbete4.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.alfred.mongodbgrupparbete4.model.Movie;

public interface MovieRepository extends MongoRepository<Movie,String> {
}
