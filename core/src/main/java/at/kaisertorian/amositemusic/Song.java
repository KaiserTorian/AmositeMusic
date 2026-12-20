package at.kaisertorian.amositemusic;

import at.kaisertorian.amositemusic.MetaData.ImageData;
import at.kaisertorian.amositemusic.MetaData.mp3.Mp3Reader;

import java.io.File;
import java.util.ArrayList;
import java.util.List;


// TODO: add getTile() that falls back to the file name
public class Song {

    private int id;
    private File musicFile;

    private float duration;

    private String title = "";
    private String artists = "";
    private String album = "";
    private String year = "0000";
    private String genres = "";
    private List<ImageData> images = new ArrayList<ImageData>();

    private int playCount;
    private int playDate; // Timestamp

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public File getMusicFile() {
        return musicFile;
    }

    public void setMusicFile(File musicFile) {
        this.musicFile = musicFile;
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

    public float getDuration(){
        return duration;
    }

    public void setDuration(float duration) {
        this.duration = duration;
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

    public Song(){
    }

    public Song(File file){
        this.musicFile = file;
        readMetaData();
    }

    public void readMetaData(){
        Mp3Reader mp3Reader = new Mp3Reader();
        String fileName = musicFile.getName();

        if (fileName.endsWith(".mp3")) {
            mp3Reader.readMetaData(this);
        }

    }
}
