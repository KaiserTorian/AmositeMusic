package at.kaisertorian.amositemusic.manager;

import at.kaisertorian.amositemusic.AmositeMusic;
import at.kaisertorian.amositemusic.Song;

import java.util.ArrayList;
import java.util.List;

public class QueueManager {
    private AmositeMusic amositeMusic;

    private List<Song> queue = new ArrayList<>();
    private int queuePos = -1;


    public QueueManager(AmositeMusic amositeMusic) {
        this.amositeMusic = amositeMusic;
    }

    public List<Song> getQueue() {
        return queue;
    }

    public void setQueue(List<Song> queue) {
        this.queue = queue;
    }

    public int getQueuePos() {
        return queuePos;
    }

    public void addSong(Song song, int index){
        queue.add(index,song);
    }

    public Song getCurrentSong(){
        try {
            return queue.get(queuePos);
        } catch (IndexOutOfBoundsException e) {
            return null;
        }
    }

    public void play(int index){
        amositeMusic.getPlatform().getAudioPlayer().pauseAudio();
        queuePos = index;
//        amositeMusic.getPlatform().getAudioPlayer().playAudio(queue.get(index).getSoundFile());
    }

    public void pause(){
        amositeMusic.getPlatform().getAudioPlayer().pauseAudio();
    }



}
