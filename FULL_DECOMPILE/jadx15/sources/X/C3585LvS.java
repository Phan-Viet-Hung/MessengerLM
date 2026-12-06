package X;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.LvS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3585LvS extends 1NX {
    public static final Integer A03 = 0Rv.A07;
    public List A00;
    public fum A01;
    public fum A02;

    public static final 2JV A03(65P r11) {
        return new 2JV(AbstractC5346Mmq.A0H(r11, Fv5.A0U(1Rt.A02, 1), MGY.A3N, null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
    }

    public static final 2JV A04(65P r34, CharSequence charSequence) {
        2JS r30 = 2JS.A06;
        1Rt r25 = 2Jv.A0A(2H1.A0j(1Rt.A02, AbstractC5346Mmq.A0K(r34, MGX.A0Z), AbstractC5346Mmq.A0K(r34, MGX.A0Y)), true);
        ArrayList arrayListA0z = 001.A0z();
        MGV mgv = MGV.A1I;
        arrayListA0z.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2p, mgv, GqK.A00, charSequence, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        return new 2JV(r25, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r30, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r29) {
        csz.A0q(r29, 0);
        r29.A09(-769042747, 0);
        try {
            List listA15 = Fv6.A15(r29, C6562NMk.A04(this, 9), new Object[]{this.A00});
            r29.A09(-769042746, 0);
            List listA16 = Fv6.A15(r29, C6562NMk.A04(listA15, 10), new Object[]{listA15});
            r29.A09(-769042745, 0);
            List listA17 = Fv6.A15(r29, C6562NMk.A04(listA15, 8), new Object[]{listA15});
            20X r6 = 1Rt.A02;
            1Rt r18 = 2QR.A04(2H1.A02(r6), C6615NOm.A04(r29, this, 137));
            ArrayList arrayListA0z = 001.A0z();
            NPT nptA01 = NPT.A01(38);
            L8U l8uA00 = L8U.A00(listA17, listA16, this, r29, 52);
            long jA07 = ANS.A07();
            arrayListA0z.add(AbstractC5327MmX.A07(r29, r6, l8uA00, nptA01, null, jA07, jA07, false, false, true, true));
            return new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r29.A07();
            throw th;
        }
    }
}
