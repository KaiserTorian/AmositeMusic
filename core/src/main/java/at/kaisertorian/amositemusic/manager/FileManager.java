package at.kaisertorian.amositemusic.manager;


import at.kaisertorian.amositemusic.AmositeMusic;
import at.kaisertorian.amositemusic.MetaData.ImageData;
import at.kaisertorian.amositemusic.MetaData.MetaData;
import at.kaisertorian.amositemusic.Song;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class FileManager {

    private final AmositeMusic amositeMusic;


    public FileManager(AmositeMusic amositeMusic) {
        this.amositeMusic = amositeMusic;
    }


    public List<Song> scanFolder(File folder, boolean recursive){
        List<Song> songs = new ArrayList<>();

        for (File file : Objects.requireNonNull(folder.listFiles())) {
            if (file.isDirectory() && recursive){
                songs.addAll(scanFolder(file, true)) ;
                continue;
            }

            MetaDataManager metaDataManager = new MetaDataManager();
            MetaData metaData = metaDataManager.readFromFile(file);
            if (metaData == null) {
                continue;
            }
            Song song = new Song();
            song.setSoundFile(file);
            song.readMetaData(metaData);
            songs.add(song);
        }
        return songs;
    }


    public void updateDataBase(File folder, boolean recursive){
        List<Song> songs = scanFolder(folder,recursive);
        amositeMusic.getDatabaseManager().getSongsDao().insert_list(songs);
    }

}
