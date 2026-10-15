package at.kaisertorian.amositemusic.desktop.ui.tabs;

import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class HomeTab extends VBox {
    private final Button homeTab = new Button("Home");
    private final Button folderTab = new Button("Folder");
    private final Button playlistTab = new Button("Playlist");


    public HomeTab() {


        getChildren().addAll(homeTab, folderTab, playlistTab);
    }
}
