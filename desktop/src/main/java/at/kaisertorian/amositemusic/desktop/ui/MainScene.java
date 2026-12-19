package at.kaisertorian.amositemusic.desktop.ui;

import at.kaisertorian.amositemusic.AmositeMusic;
import at.kaisertorian.amositemusic.desktop.ui.tabs.FolderTab;
import at.kaisertorian.amositemusic.desktop.ui.tabs.HomeTab;
import javafx.geometry.Insets;
import javafx.geometry.Side;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;

public class MainScene extends Scene{
    private final AmositeMusic amositeMusic;

    public MainScene(Parent root, AmositeMusic amositeMusic) {
        super(root);
        this.amositeMusic = amositeMusic;
        createUI();
    }

    public void createUI(){

        BorderPane root = (BorderPane) getRoot();
        if (root == null){
            System.err.println("Root in MainScene is null");
            return;
        }

        root.setPadding(Insets.EMPTY);

        TabPane tabPane = new TabPane();
        tabPane.setId("tab-pane");
        tabPane.setSide(Side.LEFT);

        Tab homeTab = new Tab();
        homeTab.setId("tab");
        homeTab.setText("Home");
        homeTab.setContent(new HomeTab());
        homeTab.setClosable(false);
//        tabPane.getTabs().add(homeTab);

        Tab folderTab = new Tab();
        homeTab.setId("tab");
        folderTab.setText("Folder");
        folderTab.setContent(new FolderTab(amositeMusic));
        folderTab.setClosable(false);
        tabPane.getTabs().add(folderTab);

        root.setCenter(tabPane);

        root.setBottom(new SongControlls());
        root.setRight(new SongInfo());


    }
    
}
