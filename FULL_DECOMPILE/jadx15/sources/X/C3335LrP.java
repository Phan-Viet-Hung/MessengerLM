package X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LrP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3335LrP extends 1NX {
    public static final Integer A04 = 0Rv.A02;
    public 1Rt A00;
    public MOO A01;
    public C4813Mc5 A02;
    public fum A03;

    /* JADX WARN: Code duplicated, block: B:17:0x00e0  */
    public 1Jx render(2Gk r47) {
        String str;
        csz.A0q(r47, 0);
        C5123MhN c5123MhN = this.A02.A01;
        long jA04 = Fv3.A04(c5123MhN.A00);
        if (r47.A0D.A0L(7HR.class) != null) {
            str = "".length() <= 0 ? null : "";
        }
        1Rt r36 = C6612NOj.A01(Fv7.A0W(this.A00), r47, 136);
        ArrayList arrayListA0z = 001.A0z();
        MOO moo = this.A01;
        C4813Mc5 c4813Mc5 = this.A02;
        20X r8 = 1Rt.A02;
        arrayListA0z.add(new iDK(Fv6.A0X(r8, jA04), moo, c4813Mc5, this.A03));
        if (c5123MhN.A02) {
            arrayListA0z.add(new iDQ(MGY.A1N, MGX.A0O));
            String strA0I = 2ZT.A0I(r47, 2132038522);
            String strA0I2 = 2ZT.A0I(r47, 2132038521);
            if (str == null) {
                str = "https://www.facebook.com/privacy/genai";
            }
            SpannableString spannableStringA0I = AbstractC1600L6t.A0I(strA0I);
            int iA0V = QJX.A0V(strA0I, strA0I2, 0, false);
            if (iA0V != -1) {
                int length = strA0I2.length() + iA0V;
                spannableStringA0I.setSpan(new LB1(str, this, 3), iA0V, length, 33);
                spannableStringA0I.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r47, MGY.A1x, null)), iA0V, length, 33);
            }
            arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0X(r8, jA04), 1QN.A07, null, 1RT.A03, MGY.A0u, MGV.A05, GqK.A00, spannableStringA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        }
        return new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
