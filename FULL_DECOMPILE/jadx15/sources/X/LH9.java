package X;

import app.hushmessenger.extension.TonePalette;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LH9 extends AbstractC3495Ltz {
    public int A00;
    public int A01;
    public EnumC4153MDw A02;
    public Integer A03;

    /* JADX WARN: Code duplicated, block: B:32:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:42:0x014e A[LOOP:0: B:22:0x00e3->B:42:0x014e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0185 A[SYNTHETIC] */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r48, MM5 mm5) {
        int i;
        int i2;
        1S9 r7;
        boolean z;
        boolean zA1Q = 18m.A1Q(r48, mm5);
        r48.A09(-800927367, 0);
        try {
            long jA07 = AbstractC5343Mmn.A07(mm5, 5vf.A0m, r48);
            r48.A07();
            r48.A09(-800927366, 0);
            long jA08 = AbstractC5343Mmn.A07(mm5, 5vf.A0n, r48);
            r48.A07();
            r48.A09(-800927365, 0);
            long jA09 = AbstractC5343Mmn.A07(mm5, 5vf.A0o, r48);
            r48.A07();
            int i3 = this.A01;
            boolean z2 = false;
            int i4 = i3 - 1;
            if (i3 > 7) {
                z2 = true;
                i = this.A00;
                if (i <= 3) {
                    i = 3;
                } else {
                    int i5 = i3 - 4;
                    if (i >= i5) {
                        i = i5;
                    }
                }
            } else {
                i = 0;
            }
            1PS r3 = r48.A0D;
            int iA00 = (int) AbstractC4861Mcs.A00(69D.A12, r3);
            int iA01 = (int) AbstractC4861Mcs.A00(69D.A11, r3);
            4MF r11 = mm5.A00();
            switch (this.A03.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    i2 = 2132023756;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    i2 = 2132023754;
                    break;
                default:
                    i2 = 2132023755;
                    break;
            }
            String strA0I = 2ZT.A0I(r48, i2);
            String strA0y = Fv5.A0y(r48, AbstractC1600L6t.A0x(this.A00), Integer.valueOf(i3), 2132023757);
            20X r9 = 1Rt.A02;
            Float fA0i = ANR.A0i();
            1Rt r8 = 2QL.A0Q(r9, (1S9) null, fA0i, fA0i, (Float) null);
            EnumC4153MDw enumC4153MDw = this.A02;
            9A6 r1 = null;
            if (enumC4153MDw.backgroundColor != null) {
                r1 = 9A6.A00();
                AbstractC5343Mmn.A0H(r1, enumC4153MDw.backgroundColor, r3);
                AbstractC1601L6u.A1F(r1, r11, 4MH.A0S, r3);
            }
            1Rt r12 = 2H1.A09(20Y.A02(r1, r8), 2J6.A0J());
            long jA04 = Fv3.A04(iA00);
            1Rt r36 = 2Jv.A07(2Jv.A08(2Jv.A06(2Jv.A09(20Y.A0f(2QL.A03(Fv6.A0g(r12, 1S9.A06(jA04), jA04)), zA1Q), "android.widget.SeekBar"), " "), strA0y), strA0I);
            2JS r30 = 2JS.A04;
            2JR r31 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            if (i4 >= 0) {
                int i6 = 0;
                while (true) {
                    int iAbs = z2 ? Math.abs(i6 - i) : 0;
                    int i7 = this.A00;
                    if (i7 == i6) {
                        r7 = 1S9.A06(jA07);
                    } else if (iAbs <= 2) {
                        r7 = 1S9.A06(jA08);
                    } else {
                        if (iAbs == 3) {
                            r7 = 1S9.A06((i6 == 0 || i6 == i4) ? jA08 : jA09);
                        }
                        if (i6 != i4) {
                            i6++;
                        }
                    }
                    if (z2 && iAbs == 3 && i6 > i) {
                        z = i6 < i4;
                    }
                    1Rt r25 = Fv6.A0Q(Fv4.A0S(r9, jA07), Double.doubleToRawLongBits((i6 == i4 || z) ? 0.0d : iA01));
                    ArrayList arrayListA0z2 = 001.A0z();
                    EnumC4153MDw enumC4153MDw2 = this.A02;
                    1js r0 = i6 == i7 ? enumC4153MDw2.activeDotColor : enumC4153MDw2.defaultDotColor;
                    9A6 r10 = 9A6.A00();
                    r10.setShape(zA1Q ? 1 : 0);
                    AbstractC5343Mmn.A0H(r10, r0, r3);
                    Fv4.A0v(r10, Fv5.A0W(r9, r7.A00), arrayListA0z2);
                    arrayListA0z.add(new 2JV(r25, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r30, r31, (5tT) null, (String) null, arrayListA0z2, false));
                    if (i6 != i4) {
                        i6++;
                    }
                }
            }
            return new 2JV(r36, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r30, r31, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r48.A07();
            throw th;
        }
    }
}
