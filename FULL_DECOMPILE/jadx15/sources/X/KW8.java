package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KW8 implements Hm9 {
    public 0YG A00;
    public FbUserSession A01;
    public ThreadKey A02;

    public void Dis(Context context, Bwn bwn) {
        0YG r2;
        Long l;
        csz.A0n(context);
        csz.A0o(bwn);
        if (!(bwn instanceof IsH) || (r2 = this.A00) == null || (l = ((IsH) bwn).A01) == null) {
            return;
        }
        long jLongValue = l.longValue();
        JkT jkT = (JkT) 190.A03(115750);
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKey = this.A02;
        csz.A0n(fbUserSession);
        csz.A0h(threadKey);
        ((UwF) 19I.A0F(jkT.A00)).A08(fbUserSession, threadKey, jLongValue);
        19I.A0G(jkT.A01).execute(new RunnableC0374Kbv(context, r2, new SharedAlbumArgs(threadKey, 0Rv.A01, (String) null, jLongValue)));
    }
}
