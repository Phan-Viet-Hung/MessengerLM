package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LGX extends LH3 {
    public 5nA A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        csz.A0n(c4439MPo);
        1PW r1 = super.A03;
        String strA0A = r1.A0A(2132017939);
        String strA0A2 = r1.A0A(2132017940);
        2Ib r7 = 2IW.A00(super.A02);
        boolean z = this.A01;
        boolean z2 = this.A03;
        boolean z3 = this.A02;
        C6610NOh c6610NOhA03 = C6610NOh.A03(this, 92);
        int iA00 = c4439MPo.A00(1js.A2O);
        int iA01 = c4439MPo.A00(1js.A2Q);
        int iA02 = c4439MPo.A00(1js.A2P);
        int iA03 = c4439MPo.A00(1js.A2R);
        C2415Lbc c2415Lbc = new C2415Lbc();
        c2415Lbc.A02 = iA00;
        c2415Lbc.A03 = iA01;
        c2415Lbc.A00 = iA02;
        c2415Lbc.A01 = iA03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3663Lwj c3663Lwj = new C3663Lwj();
        c3663Lwj.A04 = z;
        c3663Lwj.A06 = z2;
        c3663Lwj.A05 = z3;
        c3663Lwj.A02 = strA0A;
        c3663Lwj.A01 = strA0A2;
        c3663Lwj.A03 = c6610NOhA03;
        c3663Lwj.A00 = c2415Lbc;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r7.A24(c3663Lwj);
        return r7;
    }
}
