package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LkO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2900LkO extends 1NX {
    public 1Rt A00;
    public C6403NEb A01;
    public N5W A02;
    public Function0 A03;

    public 1Jx render(2Gk r70) {
        csz.A0q(r70, 0);
        r70.A09(471928500, 0);
        try {
            N5W n5w = this.A02;
            List listA15 = Fv6.A15(r70, C6562NMk.A04(this, 23), new Object[]{n5w});
            C6403NEb c6403NEb = this.A01;
            if (c6403NEb.A1R || listA15.isEmpty()) {
                return null;
            }
            String strA0I = n5w.A01;
            if (strA0I == null || QJX.A19(strA0I)) {
                strA0I = 2ZT.A0I(r70, 2132038761);
            }
            String quantityString = r70.A0D.A0B.getResources().getQuantityString(2131886505, listA15.size(), 7Bs.A0i(listA15));
            csz.A0a(quantityString);
            float fA00 = AbstractC5346Mmq.A00(r70, MGT.A0U);
            r70.A09(471928501, 0);
            AU3 au3A00 = NMA.A00(r70, new Object[]{Float.valueOf(fA00)}, fA00, 14);
            Y8I y8iA00 = AbstractC4961MeV.A00(r70);
            1Rt r17 = 2Jv.A07(Fv3.A0U(2QR.A07(2H1.A02(this.A00), C6607NOe.A02(40), 0.0f, 0.0f)), Fv5.A0y(r70, HqB.A0i(strA0I), quantityString, 2132038714));
            20X r7 = 1Rt.A02;
            1Rt r2 = 20Y.A0L(r7, au3A00);
            MGY mgy = MGY.A0N;
            String str = c6403NEb.A0S;
            1Rt r59 = 2Jv.A01(AbstractC5346Mmq.A0H(r70, r2, mgy, str));
            ArrayList arrayListA0z = 001.A0z();
            1Rt r3 = 2H1.A02(r7);
            float fA02 = AbstractC5346Mmq.A02(r70, MGW.A1L);
            MGX mgx = MGX.A1d;
            arrayListA0z.add(new 2tA(Fv6.A0J(r3, fA02 + AbstractC5346Mmq.A03(r70, mgx)), new NPU(strA0I, this, 6)));
            long jA09 = AbstractC5346Mmq.A09(r70, mgx);
            2JS r47 = 2JS.A04;
            1Rt r42 = 2H1.A0W(2H1.A0C(r7, AbstractC5346Mmq.A08(r70, MGW.A1U)), AbstractC5346Mmq.A0K(r70, mgx));
            1S9 r43 = 1S9.A06(jA09);
            ArrayList arrayListA0z2 = 001.A0z();
            2JR r25 = 2JR.A03;
            MGW mgw = MGW.A1T;
            1Rt r20 = AbstractC5346Mmq.A0H(r70, 20Y.A0L(2QL.A0Q(AbstractC5346Mmq.A0J(r70, AbstractC5346Mmq.A0I(r70, r7, mgw), mgw), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), au3A00), MGY.A07, str);
            ArrayList arrayListA0z3 = 001.A0z();
            7HS r9 = 7HS.A1B;
            MGY mgy2 = MGY.A2p;
            Integer numA0N = AbstractC5346Mmq.A0N(r70, mgy2, str);
            MGW mgw2 = MGW.A1S;
            AbstractC1601L6u.A1R(AbstractC5346Mmq.A0J(r70, AbstractC5346Mmq.A0I(r70, r7, mgw2), mgw2), r9, numA0N, arrayListA0z3);
            Float fA0a = AbstractC1604L6x.A0a(new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, r47, r25, (5tT) null, (String) null, arrayListA0z3, false), arrayListA0z2);
            1Rt r49 = 2QL.A0Q(r7, Fv8.A0o(), fA0a, fA0a, (Float) null);
            ArrayList arrayListA0z4 = 001.A0z();
            MGV mgv = MGV.A13;
            MGY mgy3 = MGY.A2d;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            1QN r23 = 1QN.A07;
            1RT r26 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z4.add(new C3489Ltt(truncateAt, null, null, r23, null, r26, mgy3, mgv, gqK, strA0I, null, null, null, null, str, 1, 0, 0, false, false, false, false));
            arrayListA0z4.add(new C3489Ltt(null, null, null, r23, null, r26, mgy2, MGV.A14, gqK, 2ZT.A0J(r70, quantityString, 2132038715), null, null, null, null, str, 0, 0, 0, false, false, false, false));
            arrayListA0z2.add(new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z.add(new 2JV(r42, r43, (1S9) null, (1S9) null, (2JS) null, r47, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return AbstractC1600L6t.A0c(new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r17, y8iA00, C6612NOj.A03(this, 149), null);
        } catch (Throwable th) {
            r70.A07();
            throw th;
        }
    }
}
