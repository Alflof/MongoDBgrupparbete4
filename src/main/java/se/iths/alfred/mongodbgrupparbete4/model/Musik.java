package se.iths.alfred.mongodbgrupparbete4.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "musik")
public class Musik {

    @Id
    private String id;
    private String genre;
    private String title;
    private String artist;

    public Musik(){

    }


    public Musik(String title) {
    this.title = title;

    }

    public Musik(String genre, String artist, String title) {
        this.genre = genre;
        this.artist = artist;
        this.title = title;
    }



    public String getId() {
        return id;
    }

    public String getGenre() {
        return genre;
    }

    public String getArtist() {
        return artist;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return "Musik{" +
                "id='" + id + '\'' +
                ", genre='" + genre + '\'' +
                ", artist='" + artist + '\'' +
                ", title='" + title + '\'' +
                '}';
    }
}
