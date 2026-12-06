package X;

import com.facebook.auth.usersession.FbUserSession;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MYE {
    public final long A00;
    public final C4327MKy A01;
    public final C5020MfT A02;

    public MYE(FbUserSession fbUserSession, long j) {
        C4327MKy c4327MKy = new C4327MKy();
        c4327MKy.A01 = fbUserSession;
        c4327MKy.A00 = j;
        c4327MKy.A02 = 0Uz.A01(L7B.A06(167));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5020MfT c5020MfT = (C5020MfT) 1DJ.A06(fbUserSession, 131274);
        csz.A0f(c5020MfT);
        this.A00 = j;
        this.A01 = c4327MKy;
        this.A02 = c5020MfT;
    }
}
