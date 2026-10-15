package at.kaisertorian.amositemusic.desktop.ui;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class SongInfo extends VBox {

    private Image songCover;

    private Text songTitle = new Text("Song Title");
    private Text songArtist = new Text("Song Artist");
    private Text songAlbum = new Text("Song Album");
    private Text songGenre = new Text("Song Genre");


    public SongInfo() {
        setId("song_info_panel");
        setAlignment(Pos.TOP_LEFT);

        getChildren().addAll( songTitle, songArtist, songAlbum, songGenre);
    }
}
