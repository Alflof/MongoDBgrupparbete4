package se.iths.alfred.mongodbgrupparbete4.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.alfred.mongodbgrupparbete4.model.Musik;

public interface MusikRepository extends MongoRepository<Musik, String> {


}
