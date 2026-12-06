package X;

import android.text.SpannableString;

/* JADX INFO: renamed from: X.Lj5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2819Lj5 extends 1NX {
    public int A00;
    public int A01;
    public String A02;

    public 1Jx render(2Gk r13) {
        csz.A0q(r13, 0);
        float fA00 = AbstractC5346Mmq.A00(r13, MGT.A0U);
        r13.A09(1085599932, 0);
        try {
            AU3 au3A00 = NMA.A00(r13, new Object[]{Float.valueOf(fA00)}, fA00, 18);
            int i = this.A00;
            int i2 = this.A01;
            float fA01 = i2 <= 0 ? 0.0f : Dhg.A00(i, i2);
            Integer numValueOf = Integer.valueOf(i);
            Integer numValueOf2 = Integer.valueOf(i2);
            String strA0y = Fv5.A0y(r13, numValueOf, numValueOf2, 2132038753);
            r13.A09(1085599933, 0);
            SpannableString spannableString = (SpannableString) 2Gp.A00(r13, new C6508NKh(strA0y, 8), new Object[]{strA0y});
            1Rt r1 = 20Y.A0L(Fv3.A0T(), au3A00);
            MGY mgy = MGY.A0N;
            String str = this.A02;
            return new 2IM(2Jv.A07(2Jv.A0B(2QL.A0F(AbstractC5346Mmq.A0H(r13, r1, mgy, str), Fv7.A0w(fA00), AbstractC5346Mmq.A06(r13, MGY.A1N, str), 9221401712017801217L), true), Fv5.A0y(r13, numValueOf, numValueOf2, 2132038749)), (2JS) null, (2JR) null, new NOM(spannableString, this, fA01, 6));
        } finally {
            r13.A07();
        }
    }
}
