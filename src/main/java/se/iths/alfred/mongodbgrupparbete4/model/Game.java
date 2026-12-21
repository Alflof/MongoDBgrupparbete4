package se.iths.alfred.mongodbgrupparbete4.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "tv-spel")
public class Game {
    @Id
    private String id;
    @Field(name = "title")
    private String title;
    private String platform;

    public Game(String title) {
        this.title = title;
    }

    public Game() {
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getPlatform() {
        return platform;
    }

    @Override
    public String toString() {
        return "Game | ID: " + id + " | Title: " + title + " | Platform: " + platform;
    }
}
