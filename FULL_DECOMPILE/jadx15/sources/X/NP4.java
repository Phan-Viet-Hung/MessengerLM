package X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NP4 extends Vuw implements fum {
    public final /* synthetic */ C1661L9c $border;
    public final /* synthetic */ float $cornerRadiusDip;
    public final /* synthetic */ int $cornerRadiusPx;
    public final /* synthetic */ C4439MPo $fdsContext;
    public final /* synthetic */ long $horizontalMinHeight;
    public final /* synthetic */ long $verticalMinHeight;
    public final /* synthetic */ LHD this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NP4(C1661L9c c1661L9c, C4439MPo c4439MPo, LHD lhd, float f, int i, long j, long j2) {
        super(2);
        this.this$0 = lhd;
        this.$fdsContext = c4439MPo;
        this.$horizontalMinHeight = j;
        this.$verticalMinHeight = j2;
        this.$cornerRadiusPx = i;
        this.$cornerRadiusDip = f;
        this.$border = c1661L9c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0041  */
    /* JADX WARN: Code duplicated, block: B:12:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x005b  */
    /* JADX WARN: Code duplicated, block: B:47:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:72:0x035b  */
    /* JADX WARN: Code duplicated, block: B:78:0x036a A[PHI: r8
      0x036a: PHI (r8v1 java.lang.CharSequence) = (r8v0 java.lang.CharSequence), (r8v9 java.lang.CharSequence), (r8v9 java.lang.CharSequence) binds: [B:76:0x0366, B:9:0x003f, B:11:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x003d A[PHI: r8
      0x003d: PHI (r8v9 java.lang.CharSequence) = (r8v0 java.lang.CharSequence), (r8v10 java.lang.CharSequence) binds: [B:76:0x0366, B:7:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        CharSequence charSequence;
        3DF r4;
        1Jx r23;
        boolean z;
        GradientDrawable gradientDrawable;
        InterfaceC6740NTi interfaceC6740NTi;
        3DF r1;
        InterfaceC6740NTi interfaceC6740NTi2;
        2Gk r11 = (2Gk) obj;
        long j = ((2Zc) obj2).A00;
        csz.A0q(r11, 0);
        LHD lhd = this.this$0;
        C4439MPo c4439MPo = this.$fdsContext;
        int iA01 = 2Zc.A01(j);
        long j2 = this.$horizontalMinHeight;
        long j3 = this.$verticalMinHeight;
        int i = this.$cornerRadiusPx;
        float f = this.$cornerRadiusDip;
        C1661L9c c1661L9c = this.$border;
        C5210Mjm c5210Mjm = lhd.A03;
        if (c5210Mjm == null || (charSequence = c5210Mjm.A01) == null || charSequence.length() <= 0) {
            charSequence = null;
            if (c5210Mjm != null) {
                interfaceC6740NTi2 = c5210Mjm.A00;
                if (interfaceC6740NTi2 != null) {
                    interfaceC6740NTi2.EFa(2J8.A04, AbstractC4861Mcs.A00(69D.A0L, r11.A0D));
                    interfaceC6740NTi2.AAd(2JS.A04);
                    r4 = interfaceC6740NTi2.ASx(c4439MPo);
                    if (r4 != null) {
                        r4 = null;
                    } else if (charSequence != null) {
                        r4.A11(4);
                    }
                } else {
                    r4 = null;
                }
            } else {
                r4 = null;
            }
        } else {
            interfaceC6740NTi2 = c5210Mjm.A00;
            if (interfaceC6740NTi2 != null) {
                interfaceC6740NTi2.EFa(2J8.A04, AbstractC4861Mcs.A00(69D.A0L, r11.A0D));
                interfaceC6740NTi2.AAd(2JS.A04);
                r4 = interfaceC6740NTi2.ASx(c4439MPo);
                if (r4 != null) {
                    r4 = null;
                } else if (charSequence != null) {
                    r4.A11(4);
                }
            } else {
                r4 = null;
            }
        }
        1PS r5 = r11.A0D;
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r5);
        LI7 li7 = lhd.A05;
        CharSequence charSequenceA0y = li7.A02;
        if (charSequenceA0y == null) {
            ((AbstractC5347Mmr) c1826LGsA0I).A00 = true;
        }
        c1826LGsA0I.A06 = charSequenceA0y;
        c1826LGsA0I.A03 = MEL.BODY3;
        c1826LGsA0I.A0P(charSequenceA0y);
        2QN r18 = 2QN.A04;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        2Qs r16 = 2Qs.A04;
        Integer num = 0Rv.A00;
        C5224Mk3 c5224Mk3 = new C5224Mk3(1js.A1i);
        int i2 = li7.A00;
        MZ1 mz1 = new MZ1();
        mz1.A0F = false;
        mz1.A0G = false;
        mz1.A08 = r18;
        mz1.A04 = truncateAt;
        mz1.A0A = null;
        mz1.A01 = i2;
        mz1.A02 = Integer.MIN_VALUE;
        mz1.A00 = 0.0f;
        mz1.A06 = c5224Mk3;
        mz1.A07 = r16;
        mz1.A05 = null;
        mz1.A0C = num;
        mz1.A0B = num;
        mz1.A0D = num;
        mz1.A09 = null;
        mz1.A0H = false;
        mz1.A03 = 0;
        mz1.A0E = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1826LGsA0I.A04 = mz1;
        2JS r26 = 2JS.A04;
        c1826LGsA0I.AAd(r26);
        2J8 r2 = 2J8.A04;
        MWO mwo = lhd.A04;
        c1826LGsA0I.A0X(r2, mwo != null ? AbstractC4861Mcs.A00(69D.A0L, r5) : 0.0f);
        3DF r3 = c1826LGsA0I.ASx(c4439MPo);
        1Jx r13 = (mwo == null || (interfaceC6740NTi = mwo.A00) == null || (r1 = interfaceC6740NTi.ASx(c4439MPo)) == null) ? null : r1.A22();
        NQP nqp = lhd.A02;
        if (nqp != null && r13 != null) {
            2Ib r12 = Fv4.A0Y(r13, r5);
            20X r14 = 1Rt.A02;
            C6610NOh c6610NOhA03 = C6610NOh.A03(nqp, 98);
            20Z r15 = 20Z.A02;
            3Yy r6 = new 3Yy();
            r6.A00 = 2131429199;
            r6.A01 = c6610NOhA03;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            2Ii.A00(r12, 20Y.A0R(r14.A01(new 38p(r15, r6)), "fds_instant_feedback_right_addon_action"));
            r13 = r12.A23();
        }
        NQO nqo = lhd.A01;
        if (r13 == null || nqo == null || !4nZ.A00(r5.A0B)) {
            r23 = null;
        } else {
            C1823LGp c1823LGp = new C1823LGp(r5);
            C5077MgZ c5077MgZA0A = c1823LGp.A0A(ady.A76);
            if (c5077MgZA0A == null) {
                ((AbstractC5347Mmr) c1823LGp).A00 = true;
                c5077MgZA0A = null;
            }
            c1823LGp.A00 = c5077MgZA0A;
            c1823LGp.A03 = EnumC4151MDu.A03;
            c1823LGp.A02 = MI0.A0E;
            c1823LGp.A04 = new 2LP((1PS) null, (Function0) null, C6610NOh.A03(nqo, 99));
            c1823LGp.A0I(2132022447);
            c1823LGp.A0L(2J8.A08, AbstractC4861Mcs.A00(69D.A0L, r5));
            c1823LGp.AAd(r26);
            3DF r7 = c1823LGp.ASx(c4439MPo);
            if (r7 != null) {
                r23 = r7.A22();
            } else {
                r23 = null;
            }
        }
        Integer num2 = lhd.A06;
        Integer num3 = 0Rv.A01;
        if (num2 == num3 && r13 != null) {
            z = ((float) AbstractC1603L6w.A03(new 2IP(2H1.A05(2QL.A0Q(1Rt.A02, (1S9) null, Float.valueOf(1.0f), Float.valueOf(0.0f), (Float) null), 25.0f), (1S9) null, (1S9) null, (2JS) null, 2JS.A06, 2JR.A03, (5tT) null, (String) null, 18l.A0w(r13), false), r11, 2Zc.A01)) >= ((float) (iA01 - (r5.A0E.A03(AbstractC4861Mcs.A00(69D.A0M, r5)) * 2))) * 0.25f;
        }
        69D r19 = 69D.A0M;
        long jA03 = Fv3.A03(AbstractC4861Mcs.A00(r19, r5));
        20X r8 = 1Rt.A02;
        Float fValueOf = Float.valueOf(1.0f);
        1Rt r17 = 20Y.A0S(2QL.A0Q(r8, (1S9) null, fValueOf, (Float) null, (Float) null), "FDSInstantFeedback");
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        9A6 r9 = new 9A6(orientation, (int[]) null);
        r9.setColor(c4439MPo.A00(1js.A0M));
        float f2 = i;
        r9.setCornerRadius(f2);
        1Rt r110 = 20Y.A02(r9, r17);
        int iA03 = r5.A0E.A03(c1661L9c.A00);
        if (iA03 <= 0) {
            gradientDrawable = null;
        } else {
            gradientDrawable = new 9A6(orientation, (int[]) null);
            float fA01 = f2 - AbstractC1600L6t.A01(iA03);
            if (fA01 < 0.0f) {
                fA01 = 0.0f;
            }
            gradientDrawable.setCornerRadius(fA01);
            gradientDrawable.setStroke(iA03, c4439MPo.A00((1js) c1661L9c.A01));
        }
        1Rt r10 = AbstractC5181MiQ.A00(c4439MPo.A04, 5eT.A05, r5, 20Y.A03(gradientDrawable, r110), f);
        if (charSequence != null) {
            charSequenceA0y = Fv5.A0y(r11, charSequence, charSequenceA0y, 2132023743);
        }
        1Rt r20 = C6610NOh.A00(Fv7.A0b(2Jv.A09(20Y.A0f(2Jv.A07(r10, charSequenceA0y), true), "android.widget.Toast$TN"), C6616NOn.A02(r11, lhd, 19)), nqo, 100);
        if (num2 != num3 || !z) {
            2JS r111 = 2JS.A07;
            1Rt r21 = Fv6.A0X(2H1.A0C(r20, j2), jA03);
            ArrayList arrayListA0z = 001.A0z();
            if (r4 != null) {
                1Rt r31 = 2QL.A0Q(r8, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0z2 = 001.A0z();
                AbstractC1602L6v.A1I(r4, arrayListA0z2);
                if (r3 != null) {
                    AbstractC1602L6v.A1I(r3, arrayListA0z2);
                }
                arrayListA0z.add(new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            } else if (r3 != null) {
                r3.A0Q(1.0f);
                AbstractC1602L6v.A1I(r3, arrayListA0z);
            }
            if (mwo != null) {
                arrayListA0z.add(new 2IP(2H1.A05(2QL.A0Q(r8, (1S9) null, fValueOf, Float.valueOf(0.0f), (Float) null), 25.0f), (1S9) null, (1S9) null, (2JS) null, 2JS.A06, 2JR.A03, (5tT) null, (String) null, ANS.A0v(r13), false));
            }
            if (r23 != null) {
                arrayListA0z.add(r23);
            }
            return new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, r111, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        2JS r22 = 2JS.A07;
        1Rt r32 = Fv6.A0X(2H1.A0C(r20, j3), jA03);
        ArrayList arrayListA0z3 = 001.A0z();
        if (r4 != null) {
            2JR r38 = 2JR.A03;
            Float fValueOf2 = Float.valueOf(0.0f);
            1Rt r33 = 2QL.A0R(2QL.A0Q(r8, (1S9) null, fValueOf2, fValueOf2, (Float) null), r26);
            ArrayList arrayListA0z4 = 001.A0z();
            AbstractC1602L6v.A1I(r4, arrayListA0z4);
            arrayListA0z3.add(new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r38, (5tT) null, (String) null, arrayListA0z4, false));
        }
        1Rt r24 = 2QL.A0Q(r8, (1S9) null, fValueOf, (Float) null, (Float) null);
        ArrayList arrayListA0z5 = 001.A0z();
        if (r3 != null) {
            r3.A1X(r22);
            AbstractC1602L6v.A1I(r3, arrayListA0z5);
        }
        2JR r112 = 2JR.A06;
        2JS r113 = 2JS.A06;
        1Rt r25 = 2H1.A0S(2QL.A01(2QL.A0Q(r8, (1S9) null, fValueOf, Float.valueOf(0.0f), (Float) null)), Fv7.A0w(AbstractC4861Mcs.A00(r19, r5)));
        ArrayList arrayListA0v = ANS.A0v(r13);
        if (r23 != null) {
            arrayListA0v.add(r23);
        }
        arrayListA0z5.add(new 2JV(r25, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r113, r112, (5tT) null, (String) null, arrayListA0v, false));
        arrayListA0z3.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, r22, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
        return new 2JV(r32, (1S9) null, (1S9) null, (1S9) null, r22, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
    }
}
