package at.kaisertorian.amositemusic.utils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class Id3Reader implements AutoCloseable {
    private final InputStream in;
    private long index = 0;

    public Id3Reader(InputStream in) {
        this.in = in;
    }

    public long getIndex(){
        return index;
    }


    public long skip(long n) throws IOException {
        index += n;
        return in.skip(n);
    }

    public short readShort(boolean synchsafe) throws IOException {
        short v = 0;
        int shift = synchsafe ? 7 : 8;
        byte[] data = in.readNBytes(2);
        for (byte b : data) {
            v = (short) ((v << shift) | (short) (Byte.toUnsignedInt(b)));
        }

        index += 2;
        return v;
    }

    public int readInt(boolean synchsafe) throws IOException {
        int v = 0;
        int shift = synchsafe ? 7 : 8;
        byte[] data = in.readNBytes(4);
        for (byte b : data) {
            v = (v << shift) | (Byte.toUnsignedInt(b));
        }

        index += 4;
        return v;
    }


    public String readString(int n) throws IOException {
        byte[] data = in.readNBytes(n);

        index += n;
        return new String(data);
    }

    public byte[] readBytes(int n) throws IOException {
        index += n;
        return in.readNBytes(n);
    }

    public byte readByte() throws IOException {
        index ++;
        return (byte) in.read();
    }

    public long readLong(boolean synchsafe) throws IOException {
        long v = 0;
        int shift = synchsafe ? 7 : 8;
        byte[] data = in.readNBytes(8);
        for (byte b : data) {
            v = (v << shift) | (Byte.toUnsignedInt(b));
        }
        index += 8;
        return v;
    }

    public long readLong(int n,boolean synchsafe) throws IOException {
        long v = 0;
        int shift = synchsafe ? 7 : 8;
        byte[] data = in.readNBytes(n);
        for (byte b : data) {
            v = (v << shift) | (Byte.toUnsignedInt(b));
        }
        index += n;
        return v;
    }

    public String readString(int length, Charset encoding) throws IOException {
        byte[] data = in.readNBytes(length);
        index += length;
        return new String(data, encoding);
    }

    public String readNullTerminatedString(Charset encoding) throws IOException {
        int terminatorBytes = isFixedWidth16Bit(encoding) ? 2 : 1;
        ByteArrayOutputStream bos = new ByteArrayOutputStream();

        while (true) {
            int b = in.read();
            index ++;
            if (b == -1) break;
            if (b == 0) {
                if (terminatorBytes == 1) break;
                int b2 = in.read();
                index ++;
                if (b2 == 0) break;
                bos.write(b);
                bos.write(b2);
            } else {
                bos.write(b);
            }
        }

        return bos.toString(encoding);
    }

    private static boolean isFixedWidth16Bit(Charset encoding) {
        return encoding.equals(StandardCharsets.UTF_16)
                || encoding.equals(StandardCharsets.UTF_16BE)
                || encoding.equals(StandardCharsets.UTF_16LE);
    }

    @Override
    public void close() throws Exception {
        in.close();
    }
}