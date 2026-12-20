package at.kaisertorian.amositemusic.MetaData.mp3;

import at.kaisertorian.amositemusic.MetaData.ImageData;
import at.kaisertorian.amositemusic.Song;
import at.kaisertorian.amositemusic.utils.Id3Reader;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class Mp3Reader {

    public void readMetaData(Song song){
        try (BufferedInputStream fileInputStream = new BufferedInputStream(new FileInputStream(song.getMusicFile()))) {
            Id3Reader id3Reader = new Id3Reader(fileInputStream);

            String id = id3Reader.readString(3);
            if (!id.equals("ID3")) {
                System.err.printf("No readable ID3 in: %s%n", song.getMusicFile().getName());
                return;
            }

            byte majorVersion = id3Reader.readByte();
            byte minorVersion = id3Reader.readByte();

            String version = String.format("ID3v2.%s.%s",majorVersion + "",minorVersion + "");

            switch (version) {
                case "ID3v2.2.0" -> readV22(id3Reader, song);
                case "ID3v2.3.0" -> readV23(id3Reader, song);
                case "ID3v2.4.0" -> readV24(id3Reader, song);
            }

            readDuration(song);

        } catch (IOException | UnsupportedAudioFileException e) {
            e.printStackTrace();
        }
    }


    private void readV22(Id3Reader reader, Song song) throws IOException {

        boolean extended = (reader.readByte() & 0x40) != 0;


        int end = reader.readInt(false) + 10;
        if (extended) {
            reader.skip(reader.readInt(false));
        }

        while (reader.getIndex() + 6 < end) {

            String frame = reader.readString(3);
            long frameSize = reader.readLong(3,false);


            switch (frame) {
                case "TT2" -> song.setTitle(readTextFrame(reader, frameSize));
                case "TP1" -> song.setArtists(readTextFrame(reader, frameSize));
                case "TAL" -> song.setAlbum(readTextFrame(reader, frameSize));
                case "TYE" -> song.setYear(readTextFrame(reader, frameSize));
                case "TCO" -> song.setGenres(readTextFrame(reader, frameSize));
                case "PIC" -> song.addImage(readImageFrame(reader, frameSize));
                default -> reader.skip(frameSize);
            }
        }
    }


    private void readV23(Id3Reader reader, Song song) throws IOException {
        boolean extended = (reader.readByte() & 0x40) != 0;


        int end = reader.readInt(true) + 10;
        if (extended) {
            reader.skip(reader.readInt(false));
        }

        while (reader.getIndex() + 10 < end) {

            String frame = reader.readString(4);
            long frameSize = reader.readInt(false);
            reader.skip(2);

            switch (frame) {
                case "TIT2" -> song.setTitle(readTextFrame(reader, frameSize));
                case "TPE1" -> song.setArtists(readTextFrame(reader, frameSize));
                case "TALB" -> song.setAlbum(readTextFrame(reader, frameSize));
                case "TYER" -> song.setYear(readTextFrame(reader, frameSize));
                case "TCON" -> song.setGenres(readTextFrame(reader, frameSize));
                case "APIC" -> song.addImage(readImageFrame(reader, frameSize));
                default -> reader.skip(frameSize);
            }
        }
    }


    private void readV24(Id3Reader reader, Song song) throws IOException {

        boolean extended = (reader.readByte() & 0x40) != 0;


        int end = reader.readInt(true) + 10;
        if (extended) {
            reader.skip(reader.readInt(true));
        }

        while (reader.getIndex() + 10 < end) {

            String frame = reader.readString(4);
            long frameSize = reader.readInt(true);
            reader.skip(2);

            switch (frame) {
                case "TIT2" -> song.setTitle(readTextFrame(reader, frameSize));
                case "TPE1" -> song.setArtists(readTextFrame(reader, frameSize));
                case "TALB" -> song.setAlbum(readTextFrame(reader, frameSize));
                case "TDRC" -> song.setYear(readTextFrame(reader, frameSize));
                case "TCON" -> song.setGenres(readTextFrame(reader, frameSize));
                case "APIC" -> song.addImage(readImageFrame(reader, frameSize));
                default -> reader.skip(frameSize);
            }
        }
    }


    private void readDuration(Song song) throws UnsupportedAudioFileException, IOException {
        File file = song.getMusicFile();
        AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file);
        AudioFormat format = audioInputStream.getFormat();
        long fileLength = file.length();
        int frameSize = format.getFrameSize();
        float frameRate = format.getFrameRate();
        song.setDuration(fileLength / (frameSize * frameRate));

    }


    private ImageData readImageFrame(Id3Reader reader, long frameSize) throws IOException {
        ImageData imageData = new ImageData();
        long startingPos = reader.getIndex();

        byte encoding = reader.readByte();
        imageData.mimeType = reader.readNullTerminatedString(StandardCharsets.UTF_8);

        byte pictureType = reader.readByte();
        imageData.imageType = ImageData.ImageType.bytesToPictureType(pictureType);

        imageData.description = readEncodetString(reader,encoding);

        imageData.image = reader.readBytes((int) (frameSize - (reader.getIndex() - startingPos)));

        return imageData;
    }


    private String readTextFrame(Id3Reader reader,long frameSize) throws IOException {
        byte encoding = reader.readByte();
        return (switch (encoding) {
            case 0 -> reader.readString((int) (frameSize - 1), StandardCharsets.ISO_8859_1);
            case 1 -> reader.readString((int) (frameSize - 1), StandardCharsets.UTF_16);
            case 2 -> reader.readString((int) (frameSize - 1), StandardCharsets.UTF_16BE);
            case 3 -> reader.readString((int) (frameSize - 1), StandardCharsets.UTF_8);
            default -> throw new IOException();
        }).replace("\0","");
    }

    private String readEncodetString(Id3Reader reader, byte encoding) throws IOException {
        return switch (encoding) {
            case 0 -> reader.readNullTerminatedString(StandardCharsets.ISO_8859_1);
            case 1 -> reader.readNullTerminatedString(StandardCharsets.UTF_16);
            case 2 -> reader.readNullTerminatedString(StandardCharsets.UTF_16BE);
            case 3 -> reader.readNullTerminatedString(StandardCharsets.UTF_8);
            default -> throw new IOException();
        };
    }
}
