package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.NEe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6406NEe implements InterfaceC7028Nbx {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ Axc A01;
    public final /* synthetic */ Gq7 A02;

    public C6406NEe(ThreadKey threadKey, Axc axc, Gq7 gq7) {
        this.A02 = gq7;
        this.A00 = threadKey;
        this.A01 = axc;
    }

    public static final C5280Ml7 A00(C6406NEe c6406NEe) {
        Gq7 gq7 = c6406NEe.A02;
        2QH r0 = Gq7.A0g;
        FbUserSession fbUserSession = gq7.A02;
        5rq r1 = (5rq) 1DJ.A04(fbUserSession, 98618);
        ThreadKey threadKey = c6406NEe.A00;
        return NPT.A00(fbUserSession, threadKey, r1.A00(threadKey));
    }

    @Override // X.InterfaceC7028Nbx
    public void Eyk(Integer num) {
        C5280Ml7 c5280Ml7A00 = A00(this);
        AZ7 az7 = this.A01.A01;
        csz.A0q(az7, 0);
        C5280Ml7.A01(c5280Ml7A00, new LcV(((4w8) az7).A08, ((4w8) az7).A0A), new NOZ((String) null, num, 18), false);
    }
}
