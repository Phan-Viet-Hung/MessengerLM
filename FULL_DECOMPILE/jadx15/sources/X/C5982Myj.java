package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Myj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5982Myj implements Hm9 {
    public final FbUserSession A00;
    public final 38y A01;
    public final ThreadKey A02;

    public C5982Myj(FbUserSession fbUserSession, 38y r2, ThreadKey threadKey) {
        this.A02 = threadKey;
        this.A00 = fbUserSession;
        this.A01 = r2;
    }

    public void Dis(Context context, Bwn bwn) {
        C2551Lea c2551Lea;
        Long l;
        csz.A0o(bwn);
        if (!(bwn instanceof C2551Lea) || (l = (c2551Lea = (C2551Lea) bwn).A02) == null) {
            return;
        }
        long jLongValue = l.longValue();
        Long l2 = c2551Lea.A01;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            C5226Mk5 c5226Mk5 = (C5226Mk5) 195.A02(131304);
            C5226Mk5.A01(EnumC4236MHl.ADMIN_TEXT, EnumC4233MHi.ADMIN_MESSAGE, this.A00, this.A02, c5226Mk5, l, Long.valueOf(jLongValue2));
        }
        C5217Mjv.A00(this.A00, this.A02, new NNB(0, jLongValue, this.A01.requireContext(), this));
    }
}
