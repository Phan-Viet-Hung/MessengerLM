package X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.music.snippeteditor.MusicNotesLyricsEditorComponent$LyricsLayoutManager;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LzH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3820LzH extends 2Ah {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C4690MZx A01;
    public final /* synthetic */ 2np A02;
    public final /* synthetic */ 2np A03;
    public final /* synthetic */ C3532Lub A04;
    public final /* synthetic */ List A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3820LzH(Context context, C4690MZx c4690MZx, 2np r3, 2np r4, C3532Lub c3532Lub, List list, int i, boolean z, boolean z2) {
        super(context, i, z, z2);
        this.A00 = context;
        this.A04 = c3532Lub;
        this.A05 = list;
        this.A03 = r3;
        this.A01 = c4690MZx;
        this.A02 = r4;
    }

    public 6C7 C3Q() {
        Context context = this.A00;
        csz.A0p(context);
        C3532Lub c3532Lub = this.A04;
        MigColorScheme migColorScheme = c3532Lub.A01;
        int iA03 = C3532Lub.A03(c3532Lub.A02, c3532Lub);
        List list = this.A05;
        2np r6 = this.A03;
        C4690MZx c4690MZx = this.A01;
        2np r1 = this.A02;
        C6616NOn c6616NOnA02 = C6616NOn.A02(r1, c3532Lub, 124);
        C6616NOn c6616NOnA03 = C6616NOn.A02(r1, c3532Lub, 125);
        4HW.A1H(1, migColorScheme, list, r6);
        csz.A0i(c4690MZx);
        MusicNotesLyricsEditorComponent$LyricsLayoutManager musicNotesLyricsEditorComponent$LyricsLayoutManager = new MusicNotesLyricsEditorComponent$LyricsLayoutManager(context, 1, false);
        musicNotesLyricsEditorComponent$LyricsLayoutManager.A03 = migColorScheme;
        musicNotesLyricsEditorComponent$LyricsLayoutManager.A00 = iA03;
        musicNotesLyricsEditorComponent$LyricsLayoutManager.A04 = list;
        musicNotesLyricsEditorComponent$LyricsLayoutManager.A02 = r6;
        musicNotesLyricsEditorComponent$LyricsLayoutManager.A01 = c4690MZx;
        musicNotesLyricsEditorComponent$LyricsLayoutManager.A06 = c6616NOnA02;
        musicNotesLyricsEditorComponent$LyricsLayoutManager.A05 = c6616NOnA03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return musicNotesLyricsEditorComponent$LyricsLayoutManager;
    }
}
