package X;

import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import java.util.TimerTask;

/* JADX INFO: renamed from: X.NFb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6429NFb extends TimerTask {
    public static final String __redex_internal_original_name = "NotesSnippetPlayer$render$1$1$run$$inlined$schedule$1";
    public final /* synthetic */ C3105Lnh A00;

    public C6429NFb(C3105Lnh c3105Lnh) {
        this.A00 = c3105Lnh;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        C3105Lnh c3105Lnh = this.A00;
        NotesMusicGrootComponent.Companion.A00(c3105Lnh.A03, c3105Lnh.A07);
    }
}
