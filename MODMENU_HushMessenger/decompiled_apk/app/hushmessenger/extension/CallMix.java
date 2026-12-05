package app.hushmessenger.extension;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class CallMix {
    private static final int CHUNK = 3200;
    static final int HEADER_BYTES = 44;
    private static final int HEADER_EVERY = 80000;
    static final int LAG_MILLIS = 300;
    static final long MOST_SAMPLES = 2147483629;
    static final int RATE = 16000;
    private final int channels;
    final Side mine;
    private final short[] mineChunk;
    private final ByteBuffer samples;
    private final Sink sink;
    final Side theirs;
    private final short[] theirsChunk;
    private long written;

    interface Sink {
        void finish() throws IOException;

        void write(long j, ByteBuffer byteBuffer) throws IOException;

        default void pumped() throws IOException {
        }

        default long most() {
            return Long.MAX_VALUE;
        }

        default void release() {
        }
    }

    CallMix(FileChannel fileChannel) throws IOException {
        this(new Wav(fileChannel), 1);
    }

    CallMix(Sink sink) {
        this(sink, 1);
    }

    CallMix(Sink sink, int i) {
        this.mineChunk = new short[CHUNK];
        this.theirsChunk = new short[CHUNK];
        this.mine = new Side();
        this.theirs = new Side();
        this.sink = sink;
        this.channels = i != 2 ? 1 : 2;
        this.samples = ByteBuffer.allocate(this.channels * 6400).order(ByteOrder.LITTLE_ENDIAN);
    }

    long written() {
        return this.written;
    }

    void release() {
        this.sink.release();
    }

    boolean full() {
        return this.written >= this.sink.most();
    }

    boolean heard() {
        return this.mine.heard() || this.theirs.heard();
    }

    void pump(long j) throws IOException {
        writeUpTo(((j - 300) * 16000) / 1000);
    }

    void finish(long j) throws IOException {
        writeUpTo((j * 16000) / 1000);
        this.sink.finish();
    }

    private void writeUpTo(long j) throws IOException {
        long jMin = Math.min(j, this.sink.most());
        while (this.written < jMin) {
            int iMin = (int) Math.min(jMin - this.written, 3200L);
            this.mine.read(this.written, iMin, this.mineChunk);
            this.theirs.read(this.written, iMin, this.theirsChunk);
            for (int i = 0; i < iMin; i++) {
                if (this.channels == 2) {
                    this.samples.putShort(this.mineChunk[i]).putShort(this.theirsChunk[i]);
                } else {
                    this.samples.putShort((short) Math.max(-32768, Math.min(32767, this.mineChunk[i] + this.theirsChunk[i])));
                }
            }
            this.sink.write(this.written, this.samples);
            this.written += (long) iMin;
        }
        this.sink.pumped();
    }

    static final class Wav implements Sink {
        private final int channels;
        private final FileChannel file;
        private long headerAt;
        private long written;

        Wav(FileChannel fileChannel) throws IOException {
            this(fileChannel, 1);
        }

        Wav(FileChannel fileChannel, int i) throws IOException {
            this.file = fileChannel;
            this.channels = i != 2 ? 1 : 2;
            writeHeader();
        }

        @Override // app.hushmessenger.extension.CallMix.Sink
        public long most() {
            return CallMix.MOST_SAMPLES / ((long) this.channels);
        }

        @Override // app.hushmessenger.extension.CallMix.Sink
        public void write(long j, ByteBuffer byteBuffer) throws IOException {
            long jWrite = (2 * j * ((long) this.channels)) + 44;
            this.written = j + ((long) (byteBuffer.remaining() / (this.channels * 2)));
            while (byteBuffer.hasRemaining()) {
                jWrite += (long) this.file.write(byteBuffer, jWrite);
            }
        }

        @Override // app.hushmessenger.extension.CallMix.Sink
        public void pumped() throws IOException {
            if (this.written - this.headerAt >= 80000) {
                writeHeader();
            }
        }

        @Override // app.hushmessenger.extension.CallMix.Sink
        public void finish() throws IOException {
            writeHeader();
        }

        private void writeHeader() throws IOException {
            long j = this.written * 2 * ((long) this.channels);
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put(new byte[]{82, 73, 70, 70}).putInt((int) (36 + j)).put(new byte[]{87, 65, 86, 69, 102, 109, 116, 32});
            byteBufferOrder.putInt(16).putShort((short) 1).putShort((short) this.channels).putInt(CallMix.RATE).putInt(this.channels * 32000).putShort((short) (this.channels * 2)).putShort((short) 16);
            byteBufferOrder.put(new byte[]{100, 97, 116, 97}).putInt((int) j);
            long jWrite = 0;
            while (byteBufferOrder.hasRemaining()) {
                jWrite += (long) this.file.write(byteBufferOrder, jWrite);
            }
            this.headerAt = this.written;
        }
    }

    static final class Side {
        private static final int CAPACITY = 48000;
        private static final int SLACK = 1600;
        private int boxCount;
        private int boxSum;
        private int carry;
        private boolean heard;
        private int last;
        private int rate;
        private final short[] ring = new short[CAPACITY];
        private short[] converted = new short[320];
        private short[] incoming = new short[320];
        private long tail = -1;

        Side() {
        }

        synchronized boolean heard() {
            return this.heard;
        }

        synchronized void offer(ByteBuffer byteBuffer, int i, int i2, int i3, long j) throws Throwable {
            Throwable th;
            if (byteBuffer == null || i <= 0 || i2 <= 0) {
                return;
            }
            try {
                ByteBuffer byteBufferOrder = byteBuffer.duplicate().order(ByteOrder.nativeOrder());
                int iMin = Math.min(i, byteBufferOrder.capacity()) / 2;
                if (this.incoming.length < iMin) {
                    try {
                        this.incoming = new short[iMin];
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                int i4 = 0;
                while (i4 < iMin) {
                    int i5 = i2;
                    int i6 = i3;
                    long j2 = j;
                    try {
                        this.incoming[i4] = byteBufferOrder.getShort(i4 * 2);
                        i4++;
                        i2 = i5;
                        i3 = i6;
                        j = j2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                offer(this.incoming, iMin / i2, i2, i3, j);
            } catch (Throwable th4) {
                th = th4;
            }
        }

        synchronized void offer(short[] sArr, int i, int i2, int i3, long j) {
            if (sArr == null || i <= 0 || i2 <= 0 || i3 <= 0) {
                return;
            }
            int iMin = Math.min(i, sArr.length / i2);
            if (i3 != this.rate) {
                this.rate = i3;
                this.carry = 0;
                this.boxCount = 0;
                this.boxSum = 0;
            }
            int iConvert = convert(sArr, iMin, i2);
            if (iConvert == 0) {
                return;
            }
            long j2 = iConvert;
            long j3 = ((j * 16000) / 1000) - j2;
            if (this.tail < 0 || Math.abs(j3 - this.tail) > 1600) {
                move(Math.max(0L, j3));
            }
            for (int i4 = 0; i4 < iConvert; i4++) {
                this.ring[(int) ((this.tail + ((long) i4)) % 48000)] = this.converted[i4];
                if (this.converted[i4] != 0) {
                    this.heard = true;
                }
            }
            this.tail += j2;
        }

        private void move(long j) {
            if (this.tail >= 0) {
                long jMin = Math.min(j - this.tail, 48000L);
                for (long j2 = 0; j2 < jMin; j2++) {
                    this.ring[(int) ((this.tail + j2) % 48000)] = 0;
                }
            }
            this.tail = j;
        }

        synchronized void read(long j, int i, short[] sArr) {
            for (int i2 = 0; i2 < i; i2++) {
                long j2 = ((long) i2) + j;
                sArr[i2] = (this.tail < 0 || j2 >= this.tail || j2 < this.tail - 48000) ? (short) 0 : this.ring[(int) (j2 % 48000)];
            }
        }

        private int convert(short[] sArr, int i, int i2) {
            int iMax = ((int) ((((long) i) * ((long) Math.max(CallMix.RATE, this.rate))) / ((long) this.rate))) + 2;
            if (this.converted.length < iMax) {
                this.converted = new short[iMax];
            }
            int i3 = 0;
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = 0;
                for (int i6 = 0; i6 < i2; i6++) {
                    i5 += sArr[(i4 * i2) + i6];
                }
                int i7 = i5 / i2;
                if (this.rate >= CallMix.RATE) {
                    this.boxSum += i7;
                    this.boxCount++;
                    this.carry += CallMix.RATE;
                    if (this.carry >= this.rate) {
                        this.carry -= this.rate;
                        this.converted[i3] = (short) (this.boxSum / this.boxCount);
                        this.boxCount = 0;
                        this.boxSum = 0;
                        i3++;
                    }
                } else {
                    while (this.carry < CallMix.RATE) {
                        this.converted[i3] = (short) (this.last + (((i7 - this.last) * this.carry) / CallMix.RATE));
                        this.carry += this.rate;
                        i3++;
                    }
                    this.carry -= CallMix.RATE;
                    this.last = i7;
                }
            }
            return i3;
        }
    }
}
