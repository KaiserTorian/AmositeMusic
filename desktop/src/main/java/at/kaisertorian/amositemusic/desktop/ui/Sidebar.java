package at.kaisertorian.amositemusic.desktop.ui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class Sidebar extends VBox{
    private final Button homeTab = new Button("Home");
    private final Button folderTab = new Button("Folder");
    private final Button playlistTab = new Button("Playlist");




    public Sidebar() {

        setFillWidth(false);
        getChildren().addAll(homeTab, folderTab, playlistTab);
    }
}
