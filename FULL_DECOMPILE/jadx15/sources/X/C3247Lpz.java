package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lpz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3247Lpz extends 1NX {
    public final 1Jx A00;
    public final MJB A01;

    public C3247Lpz(1Jx r1, MJB mjb) {
        this.A00 = r1;
        this.A01 = mjb;
    }

    public 1Jx render(2Gk r7) {
        csz.A0q(r7, 0);
        r7.A09(1148399203, 0);
        try {
            7eu r4 = (7eu) C6568NMq.A00(r7, this, new Object[]{this.A01}, 38);
            r7.A07();
            C3248Lq0 c3248Lq0 = new C3248Lq0(MEJ.Default, C6562NMk.A04(this, 31));
            csz.A0q(r4, 1);
            C3647LwT c3647LwT = new C3647LwT();
            c3647LwT.A00 = c3248Lq0;
            c3647LwT.A02 = r4;
            c3647LwT.A01 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3647LwT;
        } catch (Throwable th) {
            r7.A07();
            throw th;
        }
    }
}
