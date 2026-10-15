package at.kaisertorian.amositemusic.desktop;


import at.kaisertorian.amositemusic.AmositeMusic;
import at.kaisertorian.amositemusic.interfaces.AudioPlayer;
import at.kaisertorian.amositemusic.interfaces.GuiManager;
import at.kaisertorian.amositemusic.interfaces.Platform;

import java.io.IOException;

public class DesktopPlatform implements Platform{

    private final AmositeMusic amositeMusic = new AmositeMusic(this) ;
    private final AudioPlayer audioPlayer = new DesktopAudioPlayer(amositeMusic);
    private final GuiManager guiManager = new DesktopGuiManager(amositeMusic);

    @Override
    public AmositeMusic getAmusiteMusic() {
        return amositeMusic;
    }

    @Override
    public AudioPlayer getAudioPlayer() {
        return audioPlayer;
    }

    @Override
    public GuiManager getGuiManager() {
        return guiManager;
    }

    public static void main(String[] args) throws IOException {
        DesktopPlatform platform = new DesktopPlatform();
        platform.getGuiManager().startUI();
    }
}
