package X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import kotlin.Unit;

/* JADX INFO: renamed from: X.Lrb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3347Lrb extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public hVi A03;
    public 4O7 A04;

    public static final 1Rq A03(2Gk r15, C3347Lrb c3347Lrb, float f, int i) {
        int iFzs;
        long jA03 = Fv3.A03(18.0f * f);
        String strA0I = 2ZT.A0I(r15, c3347Lrb.A02);
        int iA00 = 2ZT.A00(r15, c3347Lrb.A01);
        long jA04 = Fv3.A03(14.0f * f);
        if (f > 1.0f) {
            iFzs = Integer.MAX_VALUE;
        } else {
            iFzs = i / r15.Fzs(jA03);
            if (iFzs < 1) {
                iFzs = 1;
            }
        }
        return 8hY.A03((Typeface) null, TextUtils.TruncateAt.END, r15, 2H1.A0B(1Rt.A02, 2J6.A0d(310)), 2Qs.A02, 1S9.A06(jA03), strA0I, iA00, 0, iFzs, -11617296, jA04);
    }

    public 1Jx render(2Gk r13) {
        1PS r3 = Fv3.A0N(r13);
        float f = 18l.A09(r3.A0B).fontScale;
        r13.A09(-750897982, 0);
        try {
            Drawable drawableA06 = Fv6.A06(r13, C1617L7k.A04(this, 51), new Object[]{this.A04});
            float fA02 = r3.A0E.A02(2132410372);
            r13.A09(-750897981, 0);
            1PX r6 = Fv7.A0Q(r13, 0.0f);
            r13.A09(-750897980, 0);
            2np r7 = L75.A00(r13, 96);
            r13.A09(-750897979, 0);
            2Vw.A00(r13, new C6569NMr(r6, r7, 162), new Object[]{Unit.INSTANCE});
            r13.A07();
            hVi hvi = this.A03;
            return AbstractC1600L6t.A0T(new NPA(drawableA06, r13, r6, r7, this, f, fA02, hvi != null ? hvi.A0G + hvi.A07 : this.A00));
        } catch (Throwable th) {
            r13.A07();
            throw th;
        }
    }
}
