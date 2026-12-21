package se.iths.alfred.mongodbgrupparbete4.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "filmer")
public class Movie {

    @Id
    private String id;
    private String title;
    private String genre;

    public Movie() {
    }

    public Movie(String title, String genre) {
        this.title = title;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }

    public String getGenre() {
        return genre;
    }

    @Override
    public String toString() {
        return "Film: " + title + " " +
                "Genre:" + genre + " " +
                "Id: " + id;

    }
}
