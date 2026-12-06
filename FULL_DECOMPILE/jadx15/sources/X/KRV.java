package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRV implements InterfaceC0806Kpw {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public KRV(FbUserSession fbUserSession, 1PS r2, Jas jas, InterfaceC0747Koy interfaceC0747Koy, String str, int i) {
        this.$t = i;
        this.A03 = jas;
        this.A01 = fbUserSession;
        this.A04 = str;
        this.A02 = interfaceC0747Koy;
        this.A00 = r2;
    }

    @Override // X.InterfaceC0806Kpw
    public final void FEB() {
        int i = this.$t;
        FbUserSession fbUserSession = (FbUserSession) this.A01;
        String str = this.A04;
        0Iz r1 = 1Nf.A00(fbUserSession);
        if (i != 0) {
            0K2 r2 = r1.A5Z(18j.A00(2558));
            if (r2.isSampled()) {
                HqA.A1B(r2);
                HqE.A16(r2, new Hxm(), str);
            }
        } else {
            0K2 r3 = r1.A5Z(18j.A00(2555));
            if (r3.isSampled()) {
                HqA.A1B(r3);
                HqE.A16(r3, new Hxj(), str);
            }
        }
        ((InterfaceC0747Koy) this.A02).EZe((1PS) this.A00);
    }
}
