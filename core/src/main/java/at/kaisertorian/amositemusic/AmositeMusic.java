package at.kaisertorian.amositemusic;

import at.kaisertorian.amositemusic.interfaces.Platform;
import at.kaisertorian.amositemusic.manager.DatabaseManager;
import at.kaisertorian.amositemusic.manager.FileManager;
import at.kaisertorian.amositemusic.manager.QueueManager;

public class AmositeMusic {

    private final Platform platform;
    private final QueueManager queueManager = new QueueManager(this);
    private final FileManager fileManager = new FileManager(this);
    private final DatabaseManager databaseManager = new DatabaseManager(this);


    public AmositeMusic(Platform platform) {
        this.platform = platform;
    }

    public Platform getPlatform() {
        return platform;
    }
    public QueueManager getQueueManager() {
        return queueManager;
    }
    public FileManager getFileManager() {
        return fileManager;
    }
    public DatabaseManager getDatabaseManager() {
        return databaseManager;
    }
}
