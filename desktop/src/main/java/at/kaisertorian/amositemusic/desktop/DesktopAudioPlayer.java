package at.kaisertorian.amositemusic.desktop;

import at.kaisertorian.amositemusic.AmositeMusic;
import at.kaisertorian.amositemusic.interfaces.AudioPlayer;
import at.kaisertorian.amositemusic.interfaces.Platform;

import java.io.File;

public class DesktopAudioPlayer implements AudioPlayer {

    private final AmositeMusic amositeMusic;

    public DesktopAudioPlayer(AmositeMusic amositeMusic) {
        this.amositeMusic = amositeMusic;
    }

    @Override
    public void playAudio(File file) {

    }

    @Override
    public void pauseAudio() {

    }
}
