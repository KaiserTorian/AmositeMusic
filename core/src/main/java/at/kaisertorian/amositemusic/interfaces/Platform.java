package at.kaisertorian.amositemusic.interfaces;

import at.kaisertorian.amositemusic.AmositeMusic;

public interface Platform {
    AudioPlayer getAudioPlayer();
    GuiManager getGuiManager();
    AmositeMusic getAmusiteMusic();
}
