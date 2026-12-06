package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.eastereggs.NotesEasterEggManager$fetchServerConfigs$$inlined$CoroutineExceptionHandler$1;
import dalvik.annotation.optimization.NeverInline;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWW implements 1L3 {
    public final 0MK A00;
    public final Context A01;
    public final FbUserSession A02;

    @NeverInline
    public KWW(FbUserSession fbUserSession, Context context) {
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = 1DJ.A01(fbUserSession, 114723);
    }

    public String DKz() {
        return "NotesEasterEggSyncHandler";
    }

    public void DtC(5JK r7, String str) {
        csz.A0o(str);
        if (!str.equals(18j.A00(53))) {
            throw 18n.A0M(str);
        }
        Object objDRE = this.A00.DRE();
        1G9.A06(new NotesEasterEggManager$fetchServerConfigs$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new Kf7(objDRE, null, 41), 1EX.A08());
    }
}
