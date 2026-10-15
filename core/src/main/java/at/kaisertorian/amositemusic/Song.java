package at.kaisertorian.amositemusic;

import at.kaisertorian.amositemusic.MetaData.ImageData;
import at.kaisertorian.amositemusic.MetaData.MetaData;

import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;


// TODO: add getTile() that falls back to the file name
public class Song {

    private int id;
    private File soundFile;

    private String title;
    private String artists;
    private String album;
    private String year;
    private String genre;
    private byte[] thumbnail;

    private int playCount;
    private int playDate; // Timestamp

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public File getSoundFile() {
        return soundFile;
    }

    public void setSoundFile(File soundFile) {
        this.soundFile = soundFile;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtists() {
        return artists;
    }

    public void setArtists(String artists) {
        this.artists = artists;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getPlayCount() {
        return playCount;
    }

    public void setPlayCount(int playCount) {
        this.playCount = playCount;
    }

    public int getPlayDate() {
        return playDate;
    }

    public void setPlayDate(int playDate) {
        this.playDate = playDate;
    }

    public void readMetaData(MetaData metadata){
        title =  metadata.getTitle();
        artists =  metadata.getArtists();
        album =  metadata.getAlbum();
        year =  metadata.getYear();
        genre = metadata.getGenres();
    }
}
