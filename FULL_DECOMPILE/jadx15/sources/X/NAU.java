package X;

import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAU implements Runnable {
    public static final String __redex_internal_original_name = "MusicNotesSnippetEditorComponent$render$2$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ TkS A01;

    public NAU(TkS tkS, long j) {
        this.A01 = tkS;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NotesMusicGrootComponent.Companion companion = Tk1.A07;
        String strValueOf = String.valueOf(this.A01.A06.A01);
        int i = (int) this.A00;
        PlayerOrigin playerOrigin = PlayerOrigin.A0i;
        NotesMusicGrootComponent.Companion.A04(playerOrigin, strValueOf, i);
        companion.A07(playerOrigin, (Integer) null, strValueOf);
    }
}
