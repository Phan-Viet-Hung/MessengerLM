package app.hushmessenger.extension;

import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Build;
import android.view.Surface;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class CallOpus implements CallMix.Sink {
    private static final int BITS_PER_SECOND = 24000;
    private static final int FRAME = 320;
    static final String MIME = "audio/opus";
    private static final int WAIT_MICROS = 20000;
    private final int channels;
    private boolean done;
    private final MediaCodec encoder;
    private boolean ended;
    private final ByteBuffer frame;
    private final MediaMuxer muxer;
    private boolean muxing;
    private final MediaCodec.BufferInfo out;
    private long queued;
    private int track;

    static boolean available() {
        return available(1);
    }

    static boolean available(int i) {
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        try {
            return new MediaCodecList(0).findEncoderForFormat(wanted(i)) != null;
        } catch (RuntimeException e) {
            return false;
        }
    }

    private static MediaFormat wanted(int i) {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MIME, 16000, i);
        mediaFormatCreateAudioFormat.setInteger("bitrate", i * BITS_PER_SECOND);
        return mediaFormatCreateAudioFormat;
    }

    CallOpus(FileDescriptor fileDescriptor) throws IOException {
        this(fileDescriptor, 1);
    }

    CallOpus(FileDescriptor fileDescriptor, int i) throws IOException {
        this.out = new MediaCodec.BufferInfo();
        this.track = -1;
        this.channels = i != 2 ? 1 : 2;
        this.frame = ByteBuffer.allocate(this.channels * 640).order(ByteOrder.nativeOrder());
        this.encoder = MediaCodec.createEncoderByType(MIME);
        try {
            this.encoder.configure(wanted(this.channels), (Surface) null, (MediaCrypto) null, 1);
            this.encoder.start();
            this.muxer = new MediaMuxer(fileDescriptor, 4);
        } catch (IOException | RuntimeException e) {
            this.encoder.release();
            throw e;
        }
    }

    @Override // app.hushmessenger.extension.CallMix.Sink
    public void write(long j, ByteBuffer byteBuffer) throws IOException {
        while (byteBuffer.hasRemaining()) {
            int iMin = Math.min(byteBuffer.remaining(), this.frame.remaining());
            int iLimit = byteBuffer.limit();
            this.frame.put(byteBuffer);
            if (!this.frame.hasRemaining()) {
                hand(false);
            }
        }
    }

    @Override // app.hushmessenger.extension.CallMix.Sink
    public void finish() throws IOException {
        if (this.done) {
            return;
        }
        while (this.frame.position() > 0 && this.frame.hasRemaining()) {
            this.frame.putShort((short) 0);
        }
        hand(true);
        drain(true);
        release();
    }

    @Override // app.hushmessenger.extension.CallMix.Sink
    public void release() {
        if (this.done) {
            return;
        }
        this.done = true;
        try {
            this.encoder.stop();
        } catch (RuntimeException e) {
        }
        this.encoder.release();
        try {
            if (this.muxing) {
                this.muxer.stop();
            }
        } catch (RuntimeException e2) {
        }
        this.muxer.release();
    }

    private void hand(boolean z) throws IOException {
        int iDequeueInputBuffer;
        int iDequeueInputBuffer2 = this.encoder.dequeueInputBuffer(20000L);
        if (iDequeueInputBuffer2 >= 0) {
            iDequeueInputBuffer = iDequeueInputBuffer2;
        } else {
            drain(false);
            iDequeueInputBuffer = this.encoder.dequeueInputBuffer(20000L);
        }
        if (iDequeueInputBuffer < 0) {
            throw new IOException("The Opus encoder took nothing");
        }
        int iRemaining = this.frame.remaining();
        ByteBuffer inputBuffer = this.encoder.getInputBuffer(iDequeueInputBuffer);
        if (inputBuffer == null) {
            throw new IOException("The Opus encoder gave no buffer");
        }
        inputBuffer.put(this.frame);
        this.encoder.queueInputBuffer(iDequeueInputBuffer, 0, iRemaining, (this.queued * 1000000) / 16000, z ? 4 : 0);
        this.queued += (long) (iRemaining / (this.channels * 2));
        drain(false);
    }

    private void drain(boolean z) throws IOException {
        while (!this.ended) {
            int iDequeueOutputBuffer = this.encoder.dequeueOutputBuffer(this.out, z ? WAIT_MICROS : 0);
            if (iDequeueOutputBuffer == -1) {
                if (!z) {
                    return;
                }
            } else if (iDequeueOutputBuffer == -2) {
                this.track = this.muxer.addTrack(this.encoder.getOutputFormat());
                this.muxer.start();
                this.muxing = true;
            } else if (iDequeueOutputBuffer >= 0) {
                ByteBuffer outputBuffer = this.encoder.getOutputBuffer(iDequeueOutputBuffer);
                if (!((this.out.flags & 2) != 0) && this.out.size > 0 && this.muxing && outputBuffer != null) {
                    this.muxer.writeSampleData(this.track, outputBuffer, this.out);
                }
                this.encoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((this.out.flags & 4) != 0) {
                    this.ended = true;
                }
            }
        }
    }
}
