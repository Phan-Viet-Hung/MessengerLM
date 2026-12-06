package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* JADX INFO: renamed from: X.LgF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2643LgF extends 1NX {
    public 1Rt A00;

    public 1Jx render(2Gk r7) {
        String strA05;
        csz.A0n(r7);
        Object objA0L = r7.A0D.A0L(InterfaceC6707NSb.class);
        if (objA0L == null) {
            throw 001.A0P();
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSession) ((InterfaceC6707NSb) objA0L);
        User userA00 = ((1zr) 1DJ.A06(fbUserSessionImpl, 65594)).A00(UserKey.A01(fbUserSessionImpl.A00));
        if (userA00 != null) {
            strA05 = userA00.A1X;
            if (strA05 == null) {
                strA05 = userA00.A05();
            }
        } else {
            strA05 = null;
        }
        return new C3354Lri(8f3.A04(strA05, (java.util.Map) null), this.A00, null, null, null);
    }
}
