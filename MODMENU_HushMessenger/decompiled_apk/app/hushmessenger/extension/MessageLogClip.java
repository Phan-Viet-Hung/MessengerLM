package app.hushmessenger.extension;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioAttributes;
import android.media.MediaDataSource;
import android.media.MediaPlayer;
import android.view.Surface;
import java.io.IOException;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class MessageLogClip {
    private static Runnable onStop;
    private static MediaPlayer playing;
    private static String playingName;

    private MessageLogClip() {
    }

    static synchronized boolean playing(String str) {
        return (playing == null || str == null || !str.equals(playingName)) ? false : true;
    }

    static boolean play(Context context, String str, Runnable runnable) {
        return play(context, str, null, null, runnable);
    }

    static boolean play(Context context, String str, Surface surface, BiConsumer<Integer, Integer> biConsumer, Runnable runnable) throws PackageManager.NameNotFoundException {
        try {
            byte[] bArrOpen = MessageLogMedia.open(context, str);
            if (bArrOpen == null || bArrOpen.length == 0) {
                return false;
            }
            stop();
            MediaPlayer mediaPlayer = new MediaPlayer();
            try {
                mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(surface == null ? 1 : 3).build());
                if (surface != null) {
                    mediaPlayer.setSurface(surface);
                }
                mediaPlayer.setDataSource(new Bytes(bArrOpen));
                mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: app.hushmessenger.extension.MessageLogClip$$ExternalSyntheticLambda0
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer2) {
                        MessageLogClip.stop();
                    }
                });
                mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: app.hushmessenger.extension.MessageLogClip$$ExternalSyntheticLambda1
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                        return MessageLogClip.lambda$1(mediaPlayer2, i, i2);
                    }
                });
                mediaPlayer.prepare();
                if (biConsumer != null) {
                    biConsumer.accept(Integer.valueOf(mediaPlayer.getVideoWidth()), Integer.valueOf(mediaPlayer.getVideoHeight()));
                }
                synchronized (MessageLogClip.class) {
                    playing = mediaPlayer;
                    playingName = str;
                    onStop = runnable;
                }
                mediaPlayer.start();
                return true;
            } catch (Throwable th) {
                mediaPlayer.release();
                Settings.hookFailedPrivately("message_log", "Can't play a message's media in the log", th);
                return false;
            }
        } catch (Exception e) {
            Settings.hookFailedPrivately("message_log", "Can't open a message's media in the log", e);
            return false;
        }
    }

    static /* synthetic */ boolean lambda$1(MediaPlayer mediaPlayer, int i, int i2) {
        stop();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void stop() {
        MediaPlayer mediaPlayer;
        Runnable runnable;
        synchronized (MessageLogClip.class) {
            mediaPlayer = playing;
            runnable = onStop;
            playing = null;
            playingName = null;
            onStop = null;
        }
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
            } catch (IllegalStateException e) {
            }
            mediaPlayer.release();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    private static final class Bytes extends MediaDataSource {
        private final byte[] clip;

        Bytes(byte[] bArr) {
            this.clip = bArr;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
            if (j < 0 || j >= this.clip.length) {
                return -1;
            }
            int iMin = (int) Math.min(i2, ((long) this.clip.length) - j);
            System.arraycopy(this.clip, (int) j, bArr, i, iMin);
            return iMin;
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return this.clip.length;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
