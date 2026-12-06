package X;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LoG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3140LoG extends 1NX {
    public int A00;
    public 1Rt A01;
    public MGY A02;
    public MGV A03;
    public iSW A04;
    public CharSequence A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function1 A09;
    public boolean A0A;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:50:0x0170  */
    public 1Jx render(2Gk r63) throws 0Up {
        CharSequence charSequenceValueOf;
        CharSequence charSequence;
        int i;
        int i2;
        csz.A0q(r63, 0);
        r63.A09(1026128531, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r63, C6568NMq.A01(r63, this, 9), new Object[]{false, Boolean.valueOf(this.A0A)});
            float fA03 = AbstractC5346Mmq.A03(r63, MGX.A2A);
            float fA04 = AbstractC5346Mmq.A03(r63, MGX.A2H);
            r63.A09(1026128532, 0);
            Function1 function1A02 = C6612NOj.A02(r63, this, 108);
            1Rt r3 = 2H1.A0m(20Y.A02(drawableA07, this.A01), Fv7.A0w(fA03), Fv7.A0w(fA04));
            Float fA0d = 7Bs.A0d();
            1Rt r44 = 2QR.A01(2QR.A07(2QL.A0Q(r3, (1S9) null, (Float) null, fA0d, (Float) null), function1A02, 0.0f, 0.0f), C6612NOj.A03(this, 107));
            r63.A09(1026128533, 0);
            C5110MhA c5110MhA = (C5110MhA) C6563NMl.A00(r63, this, new Object[]{this.A05}, 147);
            r63.A07();
            iSW isw = this.A04;
            2JS r49 = AbstractC5346Mmq.A0P(r63, MGU.A1B) ? 2JS.A04 : 2JS.A07;
            2JR r50 = 2JR.A08;
            ArrayList arrayListA0z = 001.A0z();
            20X r15 = 1Rt.A02;
            1Rt r52 = 2H1.A0H(2QL.A0Q(r15, (1S9) null, fA0d, (Float) null, (Float) null), Fv5.A0t());
            ArrayList arrayListA0z2 = 001.A0z();
            2JS r18 = 2JS.A04;
            ArrayList arrayListA0z3 = 001.A0z();
            if (isw != null) {
                charSequence = this.A05;
                Object objA0L = r63.A0D.A0L(NS1.class);
                if (objA0L == null) {
                    throw 001.A0P();
                }
                csz.A0q(charSequence, 0);
                SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(charSequence);
                Integer num = C5205Mjh.A00((NS1) objA0L).G1M(MGV.A06).A03;
                for (B1W b1w : 19A.A00(charSequence, Dhg.A0x("#[\\p{L}\\p{Mn}\\p{Mc}\\p{Nd}_]{1,30}"))) {
                    int iIntValue = num.intValue();
                    if (iIntValue == 0) {
                        i2 = 0;
                    } else {
                        if (iIntValue != 1 && iIntValue != 2 && iIntValue != 3) {
                            throw 18k.A1A();
                        }
                        i2 = 1;
                    }
                    spannableStringBuilderA0A.setSpan(AbstractC1600L6t.A0J(i2), ((5lX) b1w.A02()).A00, ((5lX) b1w.A02()).A01 + 1, 17);
                }
                for (C4405MOg c4405MOg : QJb.A1M(iOW.A00(charSequence))) {
                    int i3 = c4405MOg.A01;
                    int i4 = c4405MOg.A00 + 1;
                    String str = c4405MOg.A02;
                    spannableStringBuilderA0A.replace(i3, i4, (CharSequence) str);
                    int iIntValue2 = num.intValue();
                    if (iIntValue2 == 0) {
                        i = 0;
                    } else {
                        if (iIntValue2 != 1 && iIntValue2 != 2 && iIntValue2 != 3) {
                            throw 18k.A1A();
                        }
                        i = 1;
                    }
                    spannableStringBuilderA0A.setSpan(AbstractC1600L6t.A0J(i), i3, str.length() + i3, 17);
                }
                charSequenceValueOf = SpannableString.valueOf(spannableStringBuilderA0A);
                if (charSequenceValueOf == null) {
                    charSequenceValueOf = this.A05;
                    charSequence = charSequenceValueOf;
                }
            } else {
                charSequenceValueOf = this.A05;
                charSequence = charSequenceValueOf;
            }
            MGV mgv = this.A03;
            arrayListA0z3.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, mgv, C4035M9g.A00(2J6.A0S()), charSequenceValueOf, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z2.add(new 2JV(r15, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv5.A10(new 2JV(r15, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), arrayListA0z2), false));
            arrayListA0z.add(new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            1Rt r21 = 2QL.A0Q(2QL.A0R(r15, r18), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
            ArrayList arrayListA0z4 = 001.A0z();
            Function1 function1 = this.A09;
            if (function1 != null) {
                1Pz r6 = c5110MhA.A00;
                String str2 = c5110MhA.A01;
                C6568NMq c6568NMqA01 = C6568NMq.A01(c5110MhA, function1, 10);
                Gad gad = new Gad(20Y.A0R(2H1.A0I(AbstractC1602L6v.A0b(r15), Fv6.A0u(12)), str2), 7HS.A1x, (Integer) null, Integer.valueOf(AbstractC5346Mmq.A06(r63, this.A02, null)), 2ZT.A0J(r63, charSequence, 2132029808), C6612NOj.A03(c6568NMqA01, 109), 12, 1, true);
                ((1Jx) gad).mHandle = r6;
                arrayListA0z4.add(gad);
            }
            arrayListA0z.add(new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            return AbstractC1600L6t.A0c(new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r49, r50, (5tT) null, (String) null, arrayListA0z, false), Fv3.A0U(r15), AbstractC1601L6u.A0m(), C6612NOj.A03(this, 106), null);
        } catch (Throwable th) {
            r63.A07();
            throw th;
        }
    }
}
