package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MV2 {
    public static volatile boolean A00;

    public static final void A00(FbUserSession fbUserSession, String str) {
        RG9 rg9;
        csz.A0n(fbUserSession);
        if (A00 || (rg9 = (RG9) 1DJ.A02(fbUserSession, 492).orNull()) == null) {
            return;
        }
        A00 = true;
        rg9.A00(new RTK(str, 0Rv.A00));
    }
}
