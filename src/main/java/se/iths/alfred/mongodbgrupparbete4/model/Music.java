package se.iths.alfred.mongodbgrupparbete4.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class Music {

    @Id
    private String id;
    private String genre;
    private String artist;
    private String title;

    public Music() {

    }

    public Music(String genre, String artist, String title) {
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
        return "Music{" +
                "id='" + id + '\'' +
                ", genre='" + genre + '\'' +
                ", artist='" + artist + '\'' +
                ", title='" + title + '\'' +
                '}';
    }
}
