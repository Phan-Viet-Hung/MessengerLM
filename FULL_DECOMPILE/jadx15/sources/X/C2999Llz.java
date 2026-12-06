package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Llz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2999Llz extends 1NX {
    public Long A00;
    public Long A01;
    public String A02;
    public String A03;
    public Function0 A04;
    public boolean A05;

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:65:0x0133  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x0202  */
    /* JADX WARN: Code duplicated, block: B:89:0x0206  */
    /* JADX WARN: Code duplicated, block: B:90:0x020a  */
    /* JADX WARN: Code duplicated, block: B:91:0x020e  */
    public 1Jx render(2Gk r26) {
        7IE r1;
        boolean z;
        boolean z2;
        int i;
        String strA0I;
        String strA0i;
        String strA01;
        Function0 function0;
        int i2;
        L78 l78A0R;
        CharSequence charSequence;
        csz.A0q(r26, 0);
        String str = this.A03;
        7IE r8 = null;
        if (str != null) {
            try {
                r1 = 7IE.valueOf(str);
            } catch (Throwable th) {
                r1 = 4HW.A1C(th);
            }
            r8 = r1 instanceof 04K ? null : r1;
        }
        if (!this.A05) {
            z = r8 == 7IE.A02;
        }
        if (str == null && !z && this.A01 == null) {
            return null;
        }
        Long l = this.A01;
        if (l != null) {
            z2 = l.longValue() > ((0qG) 195.A02(196624)).now();
        }
        1PS r11 = r26.A0D;
        0BZ r10 = Fv6.A0F(r11);
        if (z) {
            i = 2132033268;
            strA0I = 2ZT.A0I(r26, i);
        } else if (r8 == 7IE.A03) {
            String str2 = this.A02;
            if (str2 != null) {
                strA0I = HqB.A0i(str2);
            } else {
                switch (r8.ordinal()) {
                    case TonePalette.NEUTRAL /* 1 */:
                        i = 2132033268;
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        i = 2132038381;
                        break;
                    case 3:
                        i = 2132038382;
                        break;
                    case 4:
                    default:
                        i = 2132038383;
                        break;
                    case 5:
                        i = 2132033285;
                        break;
                    case 6:
                        i = 2132038384;
                        break;
                }
                strA0I = 2ZT.A0I(r26, i);
            }
        } else if (r8 == null) {
            strA0I = null;
        } else {
            switch (r8.ordinal()) {
                case TonePalette.NEUTRAL /* 1 */:
                    i = 2132033268;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    i = 2132038381;
                    break;
                case 3:
                    i = 2132038382;
                    break;
                case 4:
                default:
                    i = 2132038383;
                    break;
                case 5:
                    i = 2132033285;
                    break;
                case 6:
                    i = 2132038384;
                    break;
            }
            strA0I = 2ZT.A0I(r26, i);
        }
        if (z2) {
            long jLongValue = l.longValue();
            Long l2 = this.A00;
            if (l2 == null) {
                l2 = l;
            }
            strA0i = 4HX.A0i(r11.A0B.getResources(), Math.max(1, (int) Math.round((jLongValue - l2.longValue()) / 3600000.0d)), 2131886428);
        } else {
            strA0i = null;
        }
        if (strA0I != null) {
            if (z) {
                Context context = r11.A0B;
                Drawable drawable = context.getDrawable(2132476140);
                if (drawable == null) {
                    SpannableString spannableStringValueOf = SpannableString.valueOf(strA0I);
                    csz.A0p(spannableStringValueOf);
                    int length = spannableStringValueOf.length();
                    charSequence = spannableStringValueOf;
                    if (length > 0) {
                        spannableStringValueOf.setSpan(AbstractC1600L6t.A0J(1), 0, spannableStringValueOf.length(), 33);
                        charSequence = spannableStringValueOf;
                    }
                } else {
                    int iA04 = 0AL.A04(18l.A0A(context), 2RK.A04.textSizeSp);
                    drawable.setBounds(0, 0, iA04, iA04);
                    String strA0b = 0SF.A0b(strA0I, " \u200b");
                    SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(strA0b);
                    StyleSpan styleSpanA0J = AbstractC1600L6t.A0J(1);
                    int length2 = strA0I.length();
                    spannableStringBuilderA0A.setSpan(styleSpanA0J, 0, length2, 33);
                    spannableStringBuilderA0A.setSpan(new BqV(drawable, 2), length2 + 1, strA0b.length(), 33);
                    charSequence = spannableStringBuilderA0A;
                }
            } else {
                SpannableString spannableStringValueOf2 = SpannableString.valueOf(strA0I);
                csz.A0p(spannableStringValueOf2);
                int length3 = spannableStringValueOf2.length();
                charSequence = spannableStringValueOf2;
                if (length3 > 0) {
                    spannableStringValueOf2.setSpan(AbstractC1600L6t.A0J(1), 0, spannableStringValueOf2.length(), 33);
                    charSequence = spannableStringValueOf2;
                }
            }
            if (strA0i != null) {
                r10.A02(2ZT.A0I(r26, 2132037506));
                r10.A05("[[subject]]", charSequence);
                r10.A05("[[expiration]]", strA0i);
                strA01 = 3C9.A0H(3C9.A0H(2ZT.A0I(r26, 2132037506), "[[subject]]", strA0I), "[[expiration]]", strA0i);
            } else {
                r10.A02(2ZT.A0I(r26, 2132037507));
                r10.A05("[[subject]]", charSequence);
                r10.A02(".");
            }
            function0 = z ? this.A04 : null;
            SpannableString spannableStringA0H = 4HW.A0H(r10);
            5Hc r21 = 5Hc.A06;
            1js r19 = 1js.A2C;
            if (z && r8 == 7IE.A03) {
                i2 = this.A02 == null ? 1 : 2;
            }
            C2496Ld7 c2496Ld7 = new C2496Ld7(null, null, null, null, null, null, i2, 524223, 0L, false, false);
            AbstractC1610L7d abstractC1610L7dA0L = L78.A00.A0L(2JS.A04);
            2qs r2 = 2qs.A06;
            20X r5 = 1Rt.A02;
            l78A0R = (L78) abstractC1610L7dA0L.A0F(null, 2Jv.A05(r5, r2)).A0F(null, 20Y.A0f(r5, true)).A0G(strA01);
            if (function0 != null) {
                l78A0R = l78A0R.A0R(L8W.A03(function0, 147));
            }
            return new FDSText(r19, l78A0R, r21, null, c2496Ld7, spannableStringA0H);
        }
        if (strA0i != null) {
            r10.A02(2ZT.A0J(r26, strA0i, 2132037508));
        }
        ArrayList arrayListA0z = 001.A0z();
        if (strA0I != null) {
            arrayListA0z.add(0SF.A0b(3C9.A0H(2ZT.A0I(r26, 2132037507), "[[subject]]", strA0I), "."));
        }
        if (strA0i != null) {
            arrayListA0z.add(2ZT.A0J(r26, strA0i, 2132037508));
        }
        strA01 = 39B.A01(", ", arrayListA0z);
        if (z) {
        }
        SpannableString spannableStringA0H2 = 4HW.A0H(r10);
        5Hc r22 = 5Hc.A06;
        1js r110 = 1js.A2C;
        if (z) {
        }
        C2496Ld7 c2496Ld8 = new C2496Ld7(null, null, null, null, null, null, i2, 524223, 0L, false, false);
        AbstractC1610L7d abstractC1610L7dA0L2 = L78.A00.A0L(2JS.A04);
        2qs r3 = 2qs.A06;
        20X r6 = 1Rt.A02;
        l78A0R = (L78) abstractC1610L7dA0L2.A0F(null, 2Jv.A05(r6, r3)).A0F(null, 20Y.A0f(r6, true)).A0G(strA01);
        if (function0 != null) {
            l78A0R = l78A0R.A0R(L8W.A03(function0, 147));
        }
        return new FDSText(r110, l78A0R, r22, null, c2496Ld8, spannableStringA0H2);
    }
}
