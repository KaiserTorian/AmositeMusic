package at.kaisertorian.amositemusic.manager;

import at.kaisertorian.amositemusic.MetaData.MetaData;
import at.kaisertorian.amositemusic.MetaData.mp3.Mp3Reader;

import java.io.File;

public class MetaDataManager {

    private final Mp3Reader mp3Reader = new Mp3Reader();


    public MetaData readFromFile(File musicFile) {
        String fileName = musicFile.getName();

        if (fileName.endsWith(".mp3")) {
            return mp3Reader.readMetaData(musicFile);
        }

        return null;
    }

}
