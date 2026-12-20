package at.kaisertorian.amositemusic.desktop.ui.tabs;

import at.kaisertorian.amositemusic.AmositeMusic;
import at.kaisertorian.amositemusic.Song;
import at.kaisertorian.amositemusic.utils.Utils;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TreeView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

import java.io.File;
import java.util.List;

public class FolderTab extends SplitPane {
    private final AmositeMusic amositeMusic;

    private final VBox songsVBox = new VBox();
    private final ScrollPane songListScrollPane = new ScrollPane(songsVBox);
    private final TreeView<String> folderTreeView = new TreeView<String>();
    private final ScrollPane folderScrollPane = new ScrollPane(folderTreeView);

    public FolderTab(AmositeMusic amositeMusic) {
        this.amositeMusic = amositeMusic;
        createUI();
        addSongs(amositeMusic.getFileManager().scanFolder(new File("/home/asbest/music"),true));
    }

    private void createUI(){
        songListScrollPane.setFitToWidth(true);

        folderScrollPane.setFitToWidth(true);
        folderScrollPane.setFitToHeight(true);
        folderScrollPane.setPrefWidth(100);
        folderScrollPane.setMinWidth(50);
        folderScrollPane.setMaxWidth(300);


        getItems().add(folderScrollPane);
        getItems().add(songListScrollPane);
//        getChildren().add(songListScrollPane);


    }

    private void addSongs(List<Song> songs){

        for (Song song : songs) {
            songsVBox.getChildren().add(new SongListItem(song));
        }
    }



//TODO: Time is not in the Song data
    class SongListItem extends BorderPane {
        private final Song song;

        private final Text title;
        private final Text artist;
        private final Text duration;
        private final Rectangle thumbnailRectangle = new Rectangle(64,64);

        public SongListItem(Song song) {
            this.song = song;
            title = new Text(song.getTitle());
            artist = new Text(song.getArtists());
            duration = new Text(String.valueOf(song.getDuration()));

            VBox leftVBox = new VBox(title,artist);
            leftVBox.setAlignment(Pos.CENTER_LEFT);
            leftVBox.setPadding(new Insets(0,0,0,10));

            thumbnailRectangle.setFill(Color.rgb(Utils.RandI(0,255), Utils.RandI(0,255), Utils.RandI(0,255)));

            setPadding(new Insets(5,10,5,10));
            setLeft(thumbnailRectangle);
            setCenter(leftVBox);
            setRight(duration);
        }
    }
}
