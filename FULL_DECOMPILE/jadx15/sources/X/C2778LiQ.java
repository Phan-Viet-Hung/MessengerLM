package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LiQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2778LiQ extends 1NX {
    public Function0 A00;
    public Function0 A01;
    public boolean A02;

    public 1Jx render(2Gk r26) {
        MEB meb;
        MMQ mmq;
        csz.A0q(r26, 0);
        String strA0I = 2ZT.A0I(r26, 2132033268);
        if ((18l.A09(r26.A0D.A0B).uiMode & 48) == 32) {
            meb = MEB.A04;
        } else {
            meb = this.A02 ? MEB.A02 : MEB.A03;
        }
        L82 l82A01 = null;
        C5044Mfv c5044Mfv = new C5044Mfv(false);
        C5087Mgl c5087Mgl = new C5087Mgl(strA0I, C6611NOi.A03(this, 58));
        boolean z = this.A02;
        if (z) {
            C6611NOi c6611NOiA03 = C6611NOi.A03(this, 59);
            mmq = new MMQ();
            mmq.A00 = strA0I;
            mmq.A01 = c6611NOiA03;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            mmq = null;
            l82A01 = L82.A01(21);
        }
        EnumC4109MCe enumC4109MCe = EnumC4109MCe.A02;
        MJY mjy = new MJY();
        mjy.A00 = enumC4109MCe;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        LHM lhm = new LHM(mjy, c5044Mfv, meb, null, mmq, c5087Mgl, strA0I, l82A01);
        if (z) {
            return lhm;
        }
        return new 2IP(5H5.A00(Fv6.A0H(0.5f), 1Rt.A02), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(lhm), false);
    }
}
