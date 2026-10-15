package at.kaisertorian.amositemusic.MetaData;

import java.io.*;
import java.util.*;

public class MetaData {

    String title = "";
    String artists = "";
    String album = "";
    String year = "0000";
    String genres = "";
    List<ImageData> images = new ArrayList<ImageData>();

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

    public String getGenres() {
        return genres;
    }

    public void setGenres(String genres) {
        this.genres = genres;
    }

    public List<ImageData> getImages() {
        return images;
    }

    public void setImages(List<ImageData> images) {
        this.images = images;
    }

    public void addImage(ImageData image) {
        this.images.add(image);
    }

    @Override
    public String toString() {
        return "MetaData{" +
                "title='" + title + '\'' +
                ", artists='" + artists + '\'' +
                ", album='" + album + '\'' +
                ", year=" + year +
                ", genres='" + genres + '\'' +
                ", images=" + images.size() +
                '}';
    }




}


