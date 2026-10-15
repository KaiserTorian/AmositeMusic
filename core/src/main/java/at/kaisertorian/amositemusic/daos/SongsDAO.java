package at.kaisertorian.amositemusic.daos;

import at.kaisertorian.amositemusic.Song;
import at.kaisertorian.amositemusic.manager.DatabaseManager;
import at.kaisertorian.amositemusic.manager.MetaDataManager;

import java.io.File;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;


//TODO: maybe save all meta data into db so i dont have to read the file.
//And i should save a thumbnail not the whole images so it does not uses MB of memory
public class SongsDAO {

    private final DatabaseManager databaseManager;

    public SongsDAO(DatabaseManager databaseManager) {
        this.databaseManager = databaseManager;
    }

    public void createTable() {
        databaseManager.connect(connection -> {
            connection.prepareStatement("""
                    CREATE TABLE IF NOT EXISTS song_list (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        path TEXT NOT NULL UNIQUE,
                        title TEXT,
                        artist TEXT,
                        album TEXT,
                        year TEXT,
                        genre TEXT,
                        play_count INTEGER,
                        play_date INTEGER
                    )
                    """).execute();
        });
    }

    public void deleteTable(){
        databaseManager.connect(connection -> {
            connection.prepareStatement("""
                    DROP TABLE song_list""").execute();
        });
    }


    public void insert(Song song){
        databaseManager.connect(connection -> {

            PreparedStatement preparedStatement = connection.prepareStatement("""
                    INSERT OR REPLACE INTO song_list 
                        (path, title, artist, album, year, genre, play_count, play_date) 
                        VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                    """);

            preparedStatement.setString(1,song.getSoundFile().getAbsolutePath());
            preparedStatement.setString(2,song.getTitle());
            preparedStatement.setString(3,song.getArtists());
            preparedStatement.setString(4,song.getAlbum());
            preparedStatement.setString(5,song.getYear());
            preparedStatement.setString(6,song.getGenre());
            preparedStatement.setInt(7,0);
            preparedStatement.setInt(8,0);

            preparedStatement.execute();

        });
    }


    public void insert_list(List<Song> songs){
        databaseManager.connect(connection -> {
            connection.setAutoCommit(false);

            for (Song song : songs) {
                PreparedStatement preparedStatement = connection.prepareStatement("""
                    INSERT OR REPLACE INTO song_list 
                        (path, title, artist, album, year, genre, play_count, play_date) 
                        VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                    """);

                preparedStatement.setString(1,song.getSoundFile().getAbsolutePath());
                preparedStatement.setString(2,song.getTitle());
                preparedStatement.setString(3,song.getArtists());
                preparedStatement.setString(4,song.getAlbum());
                preparedStatement.setString(5,song.getYear());
                preparedStatement.setString(6,song.getGenre());
                preparedStatement.setInt(7,0);
                preparedStatement.setInt(8,0);

                preparedStatement.execute();
            }
            connection.commit();
        });
    }

    public Song fetchByPath(File file){
        Song song = new Song();
        databaseManager.connect(connection -> {

            PreparedStatement preparedStatement = connection.prepareStatement("""
                    SELECT * FROM song_list WHERE path = ? LIMIT 1
                    """);
            preparedStatement.setString(1,file.getAbsolutePath());
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next())
            {
                int id = resultSet.getInt(1);
                File songFile = new File(resultSet.getString(2));
                String title = resultSet.getString(3);
                String artist = resultSet.getString(4);
                String album = resultSet.getString(5);
                String year = resultSet.getString(6);
                String genre = resultSet.getString(7);
                int playCount = resultSet.getInt(8);
                int playDate = resultSet.getInt(9);

                song.setId(id);
                song.setSoundFile(songFile);
                song.setTitle(title);
                song.setArtists(artist);
                song.setAlbum(album);
                song.setYear(year);
                song.setGenre(genre);
                song.setPlayCount(playCount);
                song.setPlayDate(playDate);


            }
        });
        return song;

    }

    public Song fetchById(int id){
       Song song = new Song();

        databaseManager.connect(connection -> {

            PreparedStatement preparedStatement = connection.prepareStatement("""
                    SELECT * FROM song_list WHERE id = ? LIMIT 1
                    """);
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next())
            {
                File songFile = new File(resultSet.getString(2));
                String title = resultSet.getString(3);
                String artist = resultSet.getString(4);
                String album = resultSet.getString(5);
                String year = resultSet.getString(6);
                String genre = resultSet.getString(7);
                int playCount = resultSet.getInt(8);
                int playDate = resultSet.getInt(9);

                song.setId(id);
                song.setSoundFile(songFile);
                song.setTitle(title);
                song.setArtists(artist);
                song.setAlbum(album);
                song.setYear(year);
                song.setGenre(genre);
                song.setPlayCount(playCount);
                song.setPlayDate(playDate);
            }
        });
        return song;
    }

    public List<Song> fetchFullFolder(File folder){
        List<Song> songs = new ArrayList<Song>();
        databaseManager.connect(connection -> {
            PreparedStatement preparedStatement = connection.prepareStatement("""
                SELECT * FROM song_list WHERE path LIKE ? AND path NOT LIKE ? 
                """);
            preparedStatement.setString(1,"'" + folder.getAbsolutePath() + "/%'");
            preparedStatement.setString(2,"'" + folder.getAbsolutePath() + "/%/%'");

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next())
            {
                int id = resultSet.getInt(1); //TODO: use cool strings no numbis
                File songFile = new File(resultSet.getString(2));
                String title = resultSet.getString(3);
                String artist = resultSet.getString(4);
                String album = resultSet.getString(5);
                String year = resultSet.getString(6);
                String genre = resultSet.getString(7);
                int playCount = resultSet.getInt(8);
                int playDate = resultSet.getInt(9);

                Song song = new Song();
                song.setId(id);
                song.setSoundFile(songFile);
                song.setTitle(title);
                song.setArtists(artist);
                song.setAlbum(album);
                song.setYear(year);
                song.setGenre(genre);
                song.setPlayCount(playCount);
                song.setPlayDate(playDate);
                songs.add(song);
            }
        });

        return songs;

    }


}
