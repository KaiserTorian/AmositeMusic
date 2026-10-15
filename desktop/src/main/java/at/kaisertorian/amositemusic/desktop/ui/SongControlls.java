package at.kaisertorian.amositemusic.desktop.ui;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class SongControlls extends BorderPane {

    private Button backButton = new Button("Back");
    private Button pauseButton = new Button("Pause");
    private Button frontButton = new Button("Next");

    private Text songTitle = new Text("Song title");
    private Text songArtist = new Text("SongArtist");

    private Button volumenButton = new Button("Volumen");
    private Button shuffleButton = new Button("Shuffle");
    private Button loopButton = new Button("Loop");

    public SongControlls() {
        setId("song_controlls_panel");

        HBox leftControlls = new HBox();
        leftControlls.getChildren().addAll(backButton, pauseButton, frontButton);
        setLeft(leftControlls);

        VBox centerControlls = new VBox();
        centerControlls.setAlignment(Pos.CENTER);
        centerControlls.getChildren().addAll(songTitle, songArtist);
        setCenter(centerControlls);

        HBox rightControlls = new HBox();
        rightControlls.getChildren().addAll(volumenButton, shuffleButton, loopButton);
        setRight(rightControlls);
    }

}
