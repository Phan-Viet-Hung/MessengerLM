package X;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: renamed from: X.LtS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3462LtS extends 1NX {
    public final int A00;
    public final TextUtils.TruncateAt A01;
    public final 1Rt A02;
    public final 2Qs A03;
    public final 2QN A04;
    public final 1S9 A05;
    public final MGR A06;
    public final MGS A07;
    public final CharSequence A08;
    public final Integer A09;
    public final Integer A0A;
    public final boolean A0B;

    public C3462LtS(TextUtils.TruncateAt truncateAt, 1Rt r2, 2Qs r3, 2QN r4, 1S9 r5, MGR mgr, MGS mgs, CharSequence charSequence, Integer num, Integer num2, int i, boolean z) {
        this.A08 = charSequence;
        this.A06 = mgr;
        this.A07 = mgs;
        this.A0A = num;
        this.A05 = r5;
        this.A03 = r3;
        this.A04 = r4;
        this.A01 = truncateAt;
        this.A00 = i;
        this.A0B = z;
        this.A02 = r2;
        this.A09 = num2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c8  */
    public 1Jx render(2Gk r38) {
        long jA0b;
        1S9 r19;
        csz.A0q(r38, 0);
        r38.A09(709440370, 0);
        try {
            MGS mgs = this.A07;
            if (mgs == null) {
                mgs = MGS.A0T;
            }
            1S9 r4 = null;
            int iA00 = AbstractC4939Me9.A00(r38, mgs);
            r38.A09(709440371, 0);
            MGR mgr = this.A06;
            if (mgr == null) {
                mgr = MGR.A02;
            }
            NTV ntv = (NTV) AbstractC1601L6u.A0y(r38, AbstractC4597MVw.A01);
            csz.A0f(ntv);
            C4663MYl c4663MYlG1J = ntv.G1J(mgr);
            r38.A07();
            Typeface typefaceA00 = mgr != null ? C5067MgN.A00.A00(r38.A0D.A0B, c4663MYlG1J) : Typeface.DEFAULT;
            1S9 r2 = this.A05;
            if (r2 != null) {
                jA0b = r2.A00;
            } else {
                jA0b = mgr != null ? 2J6.A0b(c4663MYlG1J.A00) : 2J6.A05();
            }
            Integer num = this.A09;
            Integer num2 = 0Rv.A01;
            if (num == num2 || mgr == null || r2 != null) {
                r19 = null;
            } else {
                2RC r3 = c4663MYlG1J.A03;
                if (r3 instanceof 2RC) {
                    r19 = 1S9.A06(2J6.A0b(r3.A00));
                } else {
                    r19 = null;
                }
            }
            if (num == num2) {
                TextPaint textPaint = new TextPaint();
                textPaint.setTypeface(typefaceA00);
                textPaint.setTextSize(Fv3.A00(r38, jA0b));
                r4 = ANT.A0U(r38.Fzs(2J6.A01()) - textPaint.getFontMetricsInt(null));
            }
            return 8hY.A01(typefaceA00, this.A01, (5dD) null, (1PX) null, r38, this.A02, this.A03, this.A04, r19, r4, this.A08, (CharSequence) null, (String) null, 0.0f, 0.0f, 4HW.A04(this.A0A, iA00), 0, this.A00, 0, -46103600, 255, jA0b, false, this.A0B, false);
        } catch (Throwable th) {
            r38.A07();
            throw th;
        }
    }
}
