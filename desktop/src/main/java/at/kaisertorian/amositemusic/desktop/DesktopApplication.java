package at.kaisertorian.amositemusic.desktop;

import at.kaisertorian.amositemusic.AmositeMusic;
import at.kaisertorian.amositemusic.desktop.ui.MainScene;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class DesktopApplication extends Application {

    private static AmositeMusic amositeMusic;

    public static void launch(AmositeMusic amositeMusic){
        DesktopApplication.amositeMusic = amositeMusic;
        Application.launch(DesktopApplication.class);
    }

    @Override
    public void start(Stage stage) throws Exception {


        stage.setTitle("AmositeMusic");
        stage.setScene(new MainScene(new BorderPane(),amositeMusic));
        stage.setMinWidth(880);
        stage.setMinHeight(520);
        stage.show();


    }
}
