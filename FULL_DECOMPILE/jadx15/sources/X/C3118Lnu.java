package X;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lnu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3118Lnu extends 1NX {
    public int A00;
    public emx A01;
    public C2394LbH A02;
    public C2394LbH A03;
    public 2Qs A04;
    public 1S9 A05;
    public 1S9 A06;
    public 1S9 A07;
    public Integer A08;
    public String A09;

    /* JADX WARN: Code duplicated, block: B:29:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:36:0x010f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0117  */
    /* JADX WARN: Code duplicated, block: B:42:0x013e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0145 A[PHI: r2
      0x0145: PHI (r2v1 X.1S9) = (r2v4 X.1S9), (r2v5 X.1S9) binds: [B:28:0x00a7, B:26:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    public 1Jx render(2Gk r36) {
        CharSequence charSequenceA0I;
        1S9 r2;
        1S9 r0;
        long jA0b;
        C2394LbH c2394LbH;
        ArrayList arrayListA0z;
        1Jx r1;
        csz.A0q(r36, 0);
        long jA09 = 2J6.A09();
        Integer num = this.A08;
        if (num != null) {
            int iIntValue = num.intValue();
            1S9 r3 = this.A06;
            1S9 r4 = this.A05;
            String str = this.A09;
            String strA0I = str;
            if (str == null) {
                strA0I = 2ZT.A0I(r36, this.A00);
            }
            Drawable drawable = r36.A0D.A0B.getDrawable(iIntValue);
            charSequenceA0I = strA0I;
            if (drawable != null) {
                drawable.setBounds(0, 0, r3 != null ? r36.Fzs(r3.A00) : drawable.getIntrinsicWidth(), r4 != null ? r36.Fzs(r4.A00) : drawable.getIntrinsicHeight());
                SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(strA0I);
                spannableStringBuilderA0A.append((CharSequence) " \u200b");
                spannableStringBuilderA0A.setSpan(new ImageSpan(drawable, 1), spannableStringBuilderA0A.length() - 1, spannableStringBuilderA0A.length(), 17);
                charSequenceA0I = spannableStringBuilderA0A;
            }
        } else {
            String str2 = this.A09;
            charSequenceA0I = str2;
            if (str2 == null) {
                charSequenceA0I = 2ZT.A0I(r36, this.A00);
            }
        }
        2JS r23 = 2JS.A04;
        1S9 r19 = 1S9.A06(jA09);
        20X r6 = 1Rt.A02;
        ArrayList arrayListA0z2 = 001.A0z();
        C2394LbH c2394LbH2 = this.A02;
        if (c2394LbH2 != null) {
            ArrayList arrayListA0z3 = 001.A0z();
            1Jx r5 = c2394LbH2.A02;
            if (r5 != null) {
                arrayListA0z3.add(r5);
            }
            arrayListA0z2.add(Fv5.A0d(r6, arrayListA0z3, false));
        }
        1Rt r11 = 2QL.A0Q(r6, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        2Qs r7 = this.A04;
        2Qs r8 = 2Qs.A02;
        1S9 r9 = null;
        if (r7 == r8 && c2394LbH2 == null) {
            C2394LbH c2394LbH3 = this.A03;
            if (c2394LbH3 != null) {
                r2 = 4HX.A0R(Double.longBitsToDouble(c2394LbH3.A01) + Double.longBitsToDouble(jA09));
            } else {
                r2 = null;
            }
            if (this.A03 == null) {
                r9 = Fv8.A0o();
            } else if (c2394LbH2 != null) {
                r9 = 4HX.A0R(Double.longBitsToDouble(c2394LbH2.A01) + Double.longBitsToDouble(jA09));
            }
            1Rt r25 = 2H1.A0Y(r11, r2, r9);
            ArrayList arrayListA0z4 = 001.A0z();
            int iA00 = C4850Mch.A00(this.A01.A0O, 1js.A1h);
            r0 = this.A07;
            if (r0 != null) {
                jA0b = r0.A00;
            } else {
                jA0b = 2J6.A0b(18.0f);
            }
            1PS r10 = r36.A0D;
            arrayListA0z4.add(8hY.A0C(AbstractC1602L6v.A0N(r10.A0B, 4MF.A01(r10), MEL.HEADLINE3_EMPHASIZED), r36, r7, charSequenceA0I, iA00, jA0b));
            arrayListA0z2.add(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            c2394LbH = this.A03;
            if (c2394LbH != null) {
                arrayListA0z = 001.A0z();
                r1 = c2394LbH.A02;
                if (r1 != null) {
                    arrayListA0z.add(r1);
                }
                arrayListA0z2.add(new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
            }
            return new 2JV(r6, r19, (1S9) null, (1S9) null, (2JS) null, r23, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        }
        r2 = Fv8.A0o();
        if (r7 != r8) {
            r9 = Fv8.A0o();
        } else if (this.A03 == null) {
            r9 = Fv8.A0o();
        } else if (c2394LbH2 != null) {
            r9 = 4HX.A0R(Double.longBitsToDouble(c2394LbH2.A01) + Double.longBitsToDouble(jA09));
        }
        1Rt r26 = 2H1.A0Y(r11, r2, r9);
        ArrayList arrayListA0z5 = 001.A0z();
        int iA01 = C4850Mch.A00(this.A01.A0O, 1js.A1h);
        r0 = this.A07;
        if (r0 != null) {
            jA0b = r0.A00;
        } else {
            jA0b = 2J6.A0b(18.0f);
        }
        1PS r12 = r36.A0D;
        arrayListA0z5.add(8hY.A0C(AbstractC1602L6v.A0N(r12.A0B, 4MF.A01(r12), MEL.HEADLINE3_EMPHASIZED), r36, r7, charSequenceA0I, iA01, jA0b));
        arrayListA0z2.add(new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
        c2394LbH = this.A03;
        if (c2394LbH != null) {
            arrayListA0z = 001.A0z();
            r1 = c2394LbH.A02;
            if (r1 != null) {
                arrayListA0z.add(r1);
            }
            arrayListA0z2.add(new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
        }
        return new 2JV(r6, r19, (1S9) null, (1S9) null, (2JS) null, r23, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
    }
}
