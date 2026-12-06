package X;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lue, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3535Lue extends 1NX {
    public final CharSequence A00;
    public final Function0 A01;
    public final 1Rt A02;
    public final InterfaceC6996NbP A03;
    public final CharSequence A04;
    public final boolean A05;
    public final boolean A06;

    public C3535Lue(1Rt r1, InterfaceC6996NbP interfaceC6996NbP, CharSequence charSequence, CharSequence charSequence2, Function0 function0, boolean z, boolean z2) {
        csz.A0n(charSequence);
        csz.A0g(charSequence2);
        this.A00 = charSequence;
        this.A03 = interfaceC6996NbP;
        this.A01 = function0;
        this.A04 = charSequence2;
        this.A05 = z;
        this.A06 = z2;
        this.A02 = r1;
    }

    private final 2JV A03(1Rt r37, C4841McY c4841McY, boolean z) {
        C2697Lh7 c2697Lh7;
        int iA04 = 4HW.A04(c4841McY.A0E, 0);
        InterfaceC6997NbQ interfaceC6997NbQ = c4841McY.A09;
        if (interfaceC6997NbQ != null) {
            1Rt r0 = 2H1.A0M(1Rt.A02, Fv7.A0x(iA04));
            c2697Lh7 = new C2697Lh7();
            c2697Lh7.A01 = interfaceC6997NbQ;
            c2697Lh7.A00 = r0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c2697Lh7 = null;
        }
        20X r10 = 1Rt.A02;
        C6034Mzi c6034Mzi = c4841McY.A07;
        if (!z || c6034Mzi == null) {
            2JS r30 = 2JS.A04;
            2JR r31 = 2JR.A03;
            ArrayList arrayListA0v = ANS.A0v(c2697Lh7);
            Integer num = c4841McY.A0H;
            Integer num2 = c4841McY.A0G;
            arrayListA0v.add(new C3487Ltr(null, null, null, r10, 1QN.A01, null, 1RT.A02, c4841McY.A0B, (num == null || num2 == null) ? C3893M3c.A00 : new M3b(Fv3.A04(num.intValue()), Fv3.A04(num2.intValue())), this.A00, null, null, null, 1, 0, 0, false, false));
            return new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r30, r31, (5tT) null, (String) null, arrayListA0v, false);
        }
        2JS r32 = 2JS.A04;
        2JR r33 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        C2698Lh8 c2698Lh8 = new C2698Lh8();
        c2698Lh8.A01 = c6034Mzi;
        c2698Lh8.A00 = r10;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2698Lh8);
        return new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r32, r33, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r11) throws 0Up {
        float f;
        GradientDrawable gradientDrawableA08;
        boolean z;
        csz.A0q(r11, 0);
        r11.A09(-1973933740, 0);
        try {
            C4841McY c4841McY = (C4841McY) AbstractC5253Mkf.A02(r11, this.A03);
            r11.A07();
            AbstractC4253MIc abstractC4253MIc = c4841McY.A08;
            if (abstractC4253MIc.equals(M3Q.A00)) {
                f = 0.0f;
            } else {
                if (!abstractC4253MIc.equals(M3R.A00)) {
                    throw 18k.A1A();
                }
                f = 1.0f;
            }
            Integer num = c4841McY.A0C;
            if (num != null) {
                int iIntValue = num.intValue();
                int i = c4841McY.A02;
                int i2 = c4841McY.A01;
                int iA01 = 18n.A01(c4841McY.A0D);
                gradientDrawableA08 = Fv4.A08(0);
                gradientDrawableA08.setColor(iIntValue);
                gradientDrawableA08.setStroke(Fv5.A02(r11, i2), iA01);
                Fv4.A0w(gradientDrawableA08, r11, Fv3.A04(i));
            } else {
                gradientDrawableA08 = null;
            }
            boolean z2 = this.A05;
            float f2 = z2 ? 1.0f : c4841McY.A00;
            1Rt r6 = 1Rt.A02;
            1Rt r9 = 2QL.A0Q(r6, (1S9) null, Float.valueOf(f), (Float) null, (Float) null);
            long jA04 = Fv3.A04(c4841McY.A03);
            1Rt r1 = 20Y.A0C(20Y.A0e(Fv7.A0a(20Y.A0O(20Y.A02(gradientDrawableA08, 2H1.A0h(2H1.A0D(2H1.A09(r9, jA04), jA04), Fv7.A0x(c4841McY.A05), Fv7.A0x(c4841McY.A04))), Fv7.A0x(c4841McY.A06)), this.A04), z2), f2);
            InterfaceC6999NbS interfaceC6999NbS = c4841McY.A0A;
            if (!z2 || this.A01 == null || (z = this.A06)) {
                return A03(r1.A00(this.A02), c4841McY, this.A06);
            }
            2JV r2 = A03(r1, c4841McY, z);
            C1612L7f c1612L7fA03 = C1612L7f.A03(this, 50);
            1Rt r0 = this.A02;
            if (r0 == null) {
                r0 = r6;
            }
            return AbstractC1600L6t.A0c(r2, r0, interfaceC6999NbS, c1612L7fA03, null);
        } catch (Throwable th) {
            r11.A07();
            throw th;
        }
    }
}
