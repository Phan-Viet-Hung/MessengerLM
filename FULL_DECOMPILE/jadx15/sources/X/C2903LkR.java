package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LkR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2903LkR extends 1NX {
    public int A00;
    public int A01;
    public 1Rt A02;
    public C4435MPk A03;

    /* JADX WARN: Code duplicated, block: B:39:0x011c A[LOOP:0: B:21:0x00c9->B:39:0x011c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x0145  */
    /* JADX WARN: Code duplicated, block: B:54:0x0155  */
    /* JADX WARN: Code duplicated, block: B:62:0x0159 A[EDGE_INSN: B:62:0x0159->B:55:0x0159 BREAK  A[LOOP:0: B:21:0x00c9->B:39:0x011c], SYNTHETIC] */
    public 1Jx render(2Gk r31) {
        int i;
        int i2;
        C4435MPk c4435MPk;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        csz.A0q(r31, 0);
        int i8 = 0;
        r31.A09(1138524200, 0);
        try {
            2Vu r10 = Fv5.A0H(r31, C1655L8w.A01(38));
            int i9 = this.A01;
            int i10 = i9 - 1;
            boolean zA1T = ANS.A1T(i9, 2);
            r31.A09(1138524201, 0);
            85P r13 = new 85P();
            ((3DM) r13).A02 = new 2mE(200.0d, 20.0d);
            2mH r11 = 2mH.A02;
            2mN r1 = 1QY.A05(r11, "dot_container");
            r1.A04(2ae.A09);
            AbstractC1601L6u.A1S(r1, 300);
            Fv3.A1Q(r31, new 3DM[]{r13, r1});
            r31.A07();
            r31.A09(1138524202, 0);
            2Vw.A00(r31, C6568NMq.A01(r10, this, 55), new Object[]{Integer.valueOf(this.A00)});
            r31.A07();
            int iA04 = Fv7.A04(r10);
            1Rt r2 = this.A02;
            Float fA0i = ANR.A0i();
            1Rt r3 = 2QL.A0Q(r2, (1S9) null, fA0i, fA0i, (Float) null);
            if (zA1T) {
                if (iA04 == 1) {
                    C4435MPk c4435MPk2 = this.A03;
                    i6 = c4435MPk2.A05 + 8 + c4435MPk2.A04;
                    i7 = c4435MPk2.A01 * 2;
                } else if (iA04 == 2) {
                    C4435MPk c4435MPk3 = this.A03;
                    i6 = c4435MPk3.A05 + 8;
                    i7 = c4435MPk3.A01;
                } else {
                    i = 8;
                }
                i = i6 + i7;
            } else {
                i = 8;
            }
            1S9 r4 = Fv7.A0x(i);
            if (zA1T) {
                int i11 = i10 - 2;
                if (iA04 == i10 - 1) {
                    C4435MPk c4435MPk4 = this.A03;
                    i4 = c4435MPk4.A05 + 8 + c4435MPk4.A04;
                    i5 = c4435MPk4.A01 * 2;
                } else if (iA04 == i11) {
                    C4435MPk c4435MPk5 = this.A03;
                    i4 = c4435MPk5.A05 + 8;
                    i5 = c4435MPk5.A01;
                } else {
                    i2 = 8;
                }
                i2 = i4 + i5;
            } else {
                i2 = 8;
            }
            1Rt r0 = 2QL.A03(2H1.A0h(r3, r4, Fv7.A0x(i2)));
            1PS r5 = r31.A0D;
            1Rt r19 = 4bK.A00(r5, r0, r11, "dot_container");
            2JS r24 = 2JS.A04;
            2JR r25 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            if (i10 >= 0) {
                while (true) {
                    int iAbs = zA1T ? Math.abs(i8 - iA04) : 0;
                    if (iAbs > 1) {
                        if (iAbs != 2) {
                            if (iAbs <= 3) {
                                c4435MPk = this.A03;
                                i3 = c4435MPk.A05;
                            }
                            if (i8 != i10) {
                                break;
                            }
                            i8++;
                        } else {
                            c4435MPk = this.A03;
                            i3 = c4435MPk.A04;
                        }
                    } else {
                        c4435MPk = this.A03;
                        i3 = c4435MPk.A03;
                    }
                    if (i3 != 0) {
                        boolean z = zA1T && i8 - iA04 > 2;
                        String strA0V = 0SF.A0V("dot_", i8);
                        int i12 = i8 == this.A00 ? c4435MPk.A00 : c4435MPk.A02;
                        9A6 r6 = 9A6.A00();
                        r6.setShape(1);
                        r6.setColor(i12);
                        Fv4.A0v(r6, 4bK.A00(r5, Fv6.A0Q(Fv5.A0W(1Rt.A02, Fv3.A04(i3)), Double.doubleToRawLongBits((i8 == i10 || z) ? 0.0d : c4435MPk.A01)), r11, strA0V), arrayListA0z);
                    }
                    if (i8 != i10) {
                        break;
                        break;
                    }
                    i8++;
                }
            }
            return new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r24, r25, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r31.A07();
            throw th;
        }
    }
}
