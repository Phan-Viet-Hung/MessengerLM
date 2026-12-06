package X;

import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.Timer;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAT implements Runnable {
    public static final String __redex_internal_original_name = "NotesSnippetPlayer$render$1$1";
    public final /* synthetic */ 2np A00;
    public final /* synthetic */ C3105Lnh A01;

    public NAT(2np r1, C3105Lnh c3105Lnh) {
        this.A01 = c3105Lnh;
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NotesMusicGrootComponent.Companion companion = Tk1.A07;
        C3105Lnh c3105Lnh = this.A01;
        String str = c3105Lnh.A07;
        int i = (int) c3105Lnh.A01;
        PlayerOrigin playerOrigin = c3105Lnh.A03;
        NotesMusicGrootComponent.Companion.A04(playerOrigin, str, i);
        companion.A07(playerOrigin, (Integer) null, str);
        Timer timer = (Timer) Fv3.A0u(this.A00);
        if (timer != null) {
            timer.schedule(new C6429NFb(c3105Lnh), c3105Lnh.A00);
        }
    }
}
