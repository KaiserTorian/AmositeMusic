package at.kaisertorian.amositemusic.manager;

import at.kaisertorian.amositemusic.AmositeMusic;
import at.kaisertorian.amositemusic.daos.PlaylistDAO;
import at.kaisertorian.amositemusic.daos.SongsDAO;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class DatabaseManager {
    private static final String FOLDER_LOCATION = "data";
    private static final String DB_FILENAME = "chrysotile.db";
    private static final String URL = "jdbc:sqlite:";
    private final SongsDAO songsDao = new SongsDAO(this);
    private final PlaylistDAO playlistDAO = new PlaylistDAO();

    private final AmositeMusic amositeMusic;

    public DatabaseManager(AmositeMusic amositeMusic) {
        this.amositeMusic = amositeMusic;
        songsDao.createTable();
    }

    public SongsDAO getSongsDao() {
        return songsDao;
    }

    public PlaylistDAO getPlaylistDAO() {
        return playlistDAO;
    }

    public interface SQLConsumer{
        void accept(Connection connection) throws SQLException;
    }

    public void connect(SQLConsumer conn){

        File dbFile = new File(FOLDER_LOCATION + "/" + DB_FILENAME);
        if (!dbFile.exists()){
            try {
                dbFile.getParentFile().mkdirs();
                dbFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }

        }

        try (Connection connection = DriverManager.getConnection(URL + FOLDER_LOCATION + "/" + DB_FILENAME)) {
            conn.accept(connection);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
