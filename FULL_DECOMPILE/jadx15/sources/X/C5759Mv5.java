package X;

import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import java.io.FileDescriptor;
import java.io.IOException;

/* JADX INFO: renamed from: X.Mv5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5759Mv5 implements fpg {
    public final MediaPlayer A00 = new MediaPlayer();

    public PlaybackParams Cdb() {
        PlaybackParams playbackParams = this.A00.getPlaybackParams();
        csz.A0a(playbackParams);
        return playbackParams;
    }

    public void FMl() throws IOException {
        this.A00.prepare();
    }

    public void Fgm(FileDescriptor fileDescriptor) throws IOException {
        this.A00.setDataSource(fileDescriptor);
    }

    public void Fjg(eSt est) {
        MediaPlayer mediaPlayer = this.A00;
        mediaPlayer.setOnCompletionListener(new C5399Mnj(est, 2));
        mediaPlayer.setOnErrorListener(new C5402Mnm(est, 2));
    }

    public void Fm5(PlaybackParams playbackParams) {
        this.A00.setPlaybackParams(playbackParams);
    }

    public void FpU(Uri uri) {
    }

    public int getCurrentPosition() {
        return this.A00.getCurrentPosition();
    }

    public int getDuration() {
        try {
            return this.A00.getDuration();
        } catch (Exception unused) {
            return 0;
        }
    }

    public boolean isPlaying() {
        return this.A00.isPlaying();
    }

    public void pause() {
        this.A00.pause();
    }

    public void release() {
        this.A00.release();
    }

    public void seekTo(int i) {
        this.A00.seekTo(i);
    }

    public void start() {
        this.A00.start();
    }
}
