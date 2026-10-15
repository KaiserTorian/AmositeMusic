package at.kaisertorian.amositemusic.MetaData.mp3;

import at.kaisertorian.amositemusic.MetaData.ImageData;
import at.kaisertorian.amositemusic.MetaData.MetaData;
import at.kaisertorian.amositemusic.utils.Id3Reader;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Mp3Reader {

    public MetaData readMetaData(File mp3File){
        MetaData metaData = new MetaData();

        try (BufferedInputStream fileInputStream = new BufferedInputStream(new FileInputStream(mp3File))) {
            Id3Reader id3Reader = new Id3Reader(fileInputStream);

            String id = id3Reader.readString(3);
            if (!id.equals("ID3")) {
                System.err.printf("No readable ID3 in: %s%n", mp3File.getName());
                return metaData;
            }

            byte majorVersion = id3Reader.readByte();
            byte minorVersion = id3Reader.readByte();

            String version = String.format("ID3v2.%s.%s",majorVersion + "",minorVersion + "");

            switch (version) {
                case "ID3v2.2.0" -> readV22(id3Reader, metaData);
                case "ID3v2.3.0" -> readV23(id3Reader, metaData);
                case "ID3v2.4.0" -> readV24(id3Reader, metaData);
            }


        } catch (IOException e) {
            System.err.println(e);
            e.printStackTrace();
        }

        return metaData;
    }


    private void readV22(Id3Reader reader, MetaData metaData) throws IOException {

        boolean extended = (reader.readByte() & 0x40) != 0;


        int end = reader.readInt(false) + 10;
        if (extended) {
            reader.skip(reader.readInt(false));
        }

        while (reader.getIndex() + 6 < end) {

            String frame = reader.readString(3);
            long frameSize = reader.readLong(3,false);


            switch (frame) {
                case "TT2" -> metaData.setTitle(readTextFrame(reader, frameSize));
                case "TP1" -> metaData.setArtists(readTextFrame(reader, frameSize));
                case "TAL" -> metaData.setAlbum(readTextFrame(reader, frameSize));
                case "TYE" -> metaData.setYear(readTextFrame(reader, frameSize));
                case "TCO" -> metaData.setGenres(readTextFrame(reader, frameSize));
                case "PIC" -> metaData.addImage(readImageFrame(reader, frameSize));
                default -> reader.skip(frameSize);
            }
        }
    }


    private void readV23(Id3Reader reader, MetaData metaData) throws IOException {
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
                case "TIT2" -> metaData.setTitle(readTextFrame(reader, frameSize));
                case "TPE1" -> metaData.setArtists(readTextFrame(reader, frameSize));
                case "TALB" -> metaData.setAlbum(readTextFrame(reader, frameSize));
                case "TYER" -> metaData.setYear(readTextFrame(reader, frameSize));
                case "TCON" -> metaData.setGenres(readTextFrame(reader, frameSize));
                case "APIC" -> metaData.addImage(readImageFrame(reader, frameSize));
                default -> reader.skip(frameSize);
            }
        }
    }


    private void readV24(Id3Reader reader, MetaData metaData) throws IOException {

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
                case "TIT2" -> metaData.setTitle(readTextFrame(reader, frameSize));
                case "TPE1" -> metaData.setArtists(readTextFrame(reader, frameSize));
                case "TALB" -> metaData.setAlbum(readTextFrame(reader, frameSize));
                case "TDRC" -> metaData.setYear(readTextFrame(reader, frameSize));
                case "TCON" -> metaData.setGenres(readTextFrame(reader, frameSize));
                case "APIC" -> metaData.addImage(readImageFrame(reader, frameSize));
                default -> reader.skip(frameSize);
            }
        }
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
    };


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
