package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lg9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2637Lg9 extends 1NX {
    public LDO A00;

    public 1Jx render(2Gk r55) {
        20X r3;
        C3389LsH c3389LsH;
        csz.A0q(r55, 0);
        r55.A09(-790365267, 0);
        try {
            LDO ldo = this.A00;
            C5242MkQ c5242MkQ = (C5242MkQ) 4a9.A01(r55, ldo.A0A);
            r55.A07();
            r55.A09(-790365266, 0);
            r55.A09(-1420588355, 0);
            try {
                2Vu r9 = 2Vk.A01(r55, C6564NMm.A05(41), 1OA.A00);
                r55.A07();
                Object objA0L = r55.A0D.A0L(NR8.class);
                C6024MzY c6024MzY = objA0L instanceof C6024MzY ? (C6024MzY) objA0L : null;
                r55.A09(-1420588354, 0);
                2Vw.A00(r55, new C6570NMs(r9, c6024MzY, 107), new Object[]{c6024MzY});
                MNW mnw = (MNW) Fv4.A0i(r55, r9);
                r55.A07();
                r55.A09(-790365265, 0);
                L9P l9pA00 = AbstractC4943MeD.A00(r55);
                r55.A09(-790365264, 0);
                List listA15 = Fv6.A15(r55, C6558NMg.A02(c5242MkQ, 102), new Object[]{c5242MkQ.A01});
                r55.A09(-790365263, 0);
                Function0 function0A11 = Fv3.A11(r55, C6570NMs.A00(l9pA00, this, 105));
                Yod yod = c5242MkQ.A02;
                if (yod == null || yod.isEmpty()) {
                    NIU niuA14 = AbstractC1600L6t.A14(ldo, 108);
                    2JS r42 = 2JS.A04;
                    2JR r43 = 2JR.A03;
                    r3 = 1Rt.A02;
                    1Rt r38 = 2H1.A0U(Fv7.A0W(r3), Fv5.A0o());
                    ArrayList arrayListA0z = 001.A0z();
                    String strA0I = 2ZT.A0I(r55, 2132029779);
                    arrayListA0z.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A02, GqK.A00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    String strA0I2 = 2ZT.A0I(r55, 2132029272);
                    Integer num = 0Rv.A00;
                    Integer num2 = 0Rv.A01;
                    Integer numA0w = AbstractC1600L6t.A0w();
                    arrayListA0z.add(new C3485Ltp(null, null, null, null, null, null, null, null, strA0I2, num, num, num2, numA0w, numA0w, niuA14, true, false));
                    c3389LsH = new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, r42, r43, (5tT) null, (String) null, arrayListA0z, false);
                } else {
                    long j = C3389LsH.A08;
                    int i = mnw.A00;
                    NIY niyA13 = AbstractC1600L6t.A13(ldo, 88);
                    NKM nkm = new NKM(ldo, 27);
                    r3 = 1Rt.A02;
                    csz.A0h(function0A11);
                    c3389LsH = new C3389LsH();
                    c3389LsH.A05 = yod;
                    c3389LsH.A00 = i;
                    c3389LsH.A03 = niyA13;
                    c3389LsH.A04 = nkm;
                    c3389LsH.A02 = function0A11;
                    c3389LsH.A01 = r3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                1Rt r13 = C6613NOk.A00(AbstractC5346Mmq.A0H(r55, Fv5.A0Q(r3, 100.0f), MGY.A3K, null), this, 146);
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(C6208N6m.A00(new C5341Mml(AbstractC1603L6w.A0G(r3), null, null, null, 2ZT.A0I(r55, 2132029209), null, null, 1073740782, false), this, 1));
                arrayListA0z2.add(new 2IM(2QL.A0Q(2H1.A08(r3, 100.0f), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), (2JS) null, (2JR) null, new NNX(17, listA15, mnw, l9pA00, this, c3389LsH, c5242MkQ)));
                return new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            } catch (Throwable th) {
                r55.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r55.A07();
            throw th2;
        }
    }
}
