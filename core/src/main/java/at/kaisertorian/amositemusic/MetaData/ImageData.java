package at.kaisertorian.amositemusic.MetaData;

public class ImageData {

    public enum ImageType {
        OTHER(0),
        PIXEL_ICON(1),
        OTHER_ICON(2),
        COVER_FRONT(3),
        COVER_BACK(4),
        LEAFLET(5),
        MEDIA(6),
        LEAD_ARTIST(7),
        ARTIST(8),
        CONDUCTOR(9),
        BAND(10),
        COMPOSER(11),
        LYRICIST(12),
        RECORDING_LOCATION(13),
        RECORDING(14),
        PERFORMANCE(15),
        VIDEO_SCREEN_CAPTURE(16),
        A_BRIGHT_COLOURED_FISH(17),
        ILLUSTRATION(18),
        ARTIST_LOGO(19),
        STUDIO_LOGO(20)
        ;

        private final int id;
        ImageType(int id) {
            this.id = id;
        }

        public static ImageType bytesToPictureType(short id){

            for (ImageType value : ImageType.values()) {
                if (value.id == id){
                    return value;
                }
            }

            return null;
        }
    }


    public String mimeType;
    public ImageType imageType;
    public String description;
    public byte[] image;

    @Override
    public String toString() {
        return "ImageData{" +
                "mimeType='" + mimeType + '\'' +
                ", imageType=" + imageType +
                ", description='" + description + '\'' +
                ", image=" + image +
                '}';
    }
}
