package X;

import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAS implements Runnable {
    public static final String __redex_internal_original_name = "MusicPickerComponent$render$1$1";
    public final /* synthetic */ MusicData A00;
    public final /* synthetic */ boolean A01;

    public NAS(MusicData musicData, boolean z) {
        this.A00 = musicData;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MusicData musicData = this.A00;
        if (musicData == null || !this.A01) {
            return;
        }
        String strValueOf = String.valueOf(musicData.A01);
        Long l = musicData.A02;
        NotesMusicGrootComponent.Companion.A04(PlayerOrigin.A0i, strValueOf, l != null ? (int) l.longValue() : 0);
    }
}
