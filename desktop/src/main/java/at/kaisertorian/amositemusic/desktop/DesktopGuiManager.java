package at.kaisertorian.amositemusic.desktop;

import at.kaisertorian.amositemusic.AmositeMusic;
import at.kaisertorian.amositemusic.interfaces.GuiManager;
import at.kaisertorian.amositemusic.interfaces.Platform;
import javafx.application.Application;

import java.awt.*;
import java.io.IOException;

public class DesktopGuiManager implements GuiManager {

    private final AmositeMusic amositeMusic;

    public DesktopGuiManager(AmositeMusic amositeMusic) {
        this.amositeMusic = amositeMusic;
    }

    @Override
    public void startUI() throws IOException {
        DesktopApplication.launch(amositeMusic);
    }
}

