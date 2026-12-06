package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.LtO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3458LtO extends 1NX {
    public static final long A0B = 2J6.A0d(120);
    public int A00;
    public int A01;
    public InterfaceC6702NRw A02;
    public InterfaceC6703NRx A03;
    public String A04;
    public fum A05;
    public fum A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    /* JADX WARN: Code duplicated, block: B:85:0x0201  */
    /* JADX WARN: Code duplicated, block: B:89:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x020d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0215  */
    public 1Jx render(2Gk r35) {
        boolean zA00;
        InterfaceC7005Nba interfaceC7005NbaA00;
        MGY mgy;
        fum fumVar;
        Integer numValueOf;
        Integer numValueOf2;
        1Rq c3489Ltt;
        int i;
        Integer num;
        int i2;
        int i3;
        1PS r1 = Fv3.A0N(r35);
        NS1 ns1 = (NS1) r1.A0L(NS1.class);
        if (ns1 != null) {
            zA00 = ns1.DwR();
        } else {
            csz.A0n(r1.A0B);
            zA00 = 1bu.A00();
        }
        InterfaceC6745NTo.A00((MGN) r1.A0L(MGN.class));
        Context context = r1.A0B;
        String str = this.A04;
        csz.A0n(context);
        float fFuR = AbstractC6235N7n.A00(ns1, str).FuR(MGW.A0y);
        csz.A0n(context);
        int iAYS = AbstractC6235N7n.A00(ns1, str).AYS(MGY.A1n, zA00);
        int iAYS2 = AbstractC6235N7n.A00(ns1, str).AYS(MGY.A3c, zA00);
        InterfaceC6703NRx interfaceC6703NRx = this.A03;
        int i4 = this.A01;
        int i5 = this.A00;
        9BM r6 = 1Oi.A01(r1);
        C6234N7m c6234N7m = (C6234N7m) interfaceC6703NRx;
        int i6 = c6234N7m.A01;
        if (i6 != 0 || this.A07) {
            2J8 r0 = 2J8.A09;
            r6.A06(r0, fFuR);
            r6.A07(r0, iAYS);
        }
        int i7 = c6234N7m.A00;
        if (i7 != 0 || this.A07) {
            2J8 r2 = 2J8.A08;
            r6.A06(r2, fFuR);
            r6.A07(r2, iAYS);
        }
        int i8 = i4 - 1;
        if (i6 == i8 && this.A07) {
            2J8 r3 = 2J8.A03;
            r6.A06(r3, fFuR);
            r6.A07(r3, iAYS);
        }
        int i9 = i5 - 1;
        if (i7 == i9 && this.A07) {
            2J8 r15 = 2J8.A04;
            r6.A06(r15, fFuR);
            r6.A07(r15, iAYS);
        }
        if (this.A07 && this.A08) {
            if (i6 == 0) {
                if (i7 == 0) {
                    2J8 r4 = 2J8.A04;
                    r6.A06(r4, fFuR);
                    r6.A07(r4, iAYS2);
                    2J8 r5 = 2J8.A03;
                    r6.A06(r5, fFuR);
                    r6.A07(r5, iAYS2);
                    i2 = 0;
                } else {
                    if (i7 == i9) {
                        2J8 r7 = 2J8.A03;
                        r6.A06(r7, fFuR);
                        r6.A07(r7, iAYS2);
                    } else {
                        if (i6 != i8) {
                        }
                        i3 = i6 == i8 ? 2 : 1;
                    }
                    r6.A03(8.0f, i3);
                }
                r6.A03(8.0f, i2);
            } else if (i6 != i8 && i7 == 0) {
                2J8 r8 = 2J8.A04;
                r6.A06(r8, fFuR);
                r6.A07(r8, iAYS2);
                i2 = 3;
                r6.A03(8.0f, i2);
            } else if (i6 == i8 && i7 == i9) {
                r6.A03(8.0f, i3);
            }
        }
        1Oi r9 = r6.A01();
        G07 g07 = null;
        if (this.A08) {
            if (i6 != 0) {
                i = i4 - 1;
                if (i6 != i && i7 == 0) {
                    num = 0Rv.A0C;
                } else if (i6 == i && i7 == i5 - 1) {
                    num = 0Rv.A0N;
                }
                g07 = new G07(num, Fv5.A02(r35, 8.0d), 2);
            } else {
                if (i7 == 0) {
                    num = 0Rv.A00;
                } else if (i7 == i5 - 1) {
                    num = 0Rv.A01;
                } else {
                    i = i4 - 1;
                    if (i6 != i) {
                        if (i6 == i) {
                            num = 0Rv.A0N;
                        }
                    } else if (i6 == i) {
                        num = 0Rv.A0N;
                    }
                }
                g07 = new G07(num, Fv5.A02(r35, 8.0d), 2);
            }
        }
        boolean z = c6234N7m.A04;
        if (z) {
            interfaceC7005NbaA00 = AbstractC6235N7n.A00(ns1, str);
            mgy = MGY.A3T;
        } else {
            boolean z2 = this.A09;
            interfaceC7005NbaA00 = AbstractC6235N7n.A00(ns1, str);
            mgy = z2 ? MGY.A3Q : MGY.A3P;
        }
        int iAYS3 = interfaceC7005NbaA00.AYS(mgy, zA00);
        String str2 = null;
        if (i6 == 0) {
            fumVar = this.A05;
            if (fumVar != null) {
                numValueOf = Integer.valueOf(i7);
                numValueOf2 = Integer.valueOf(i5);
                str2 = (String) fumVar.invoke(numValueOf, numValueOf2);
            }
        } else if (i7 == 0 && i6 > 0 && (fumVar = this.A06) != null) {
            numValueOf = Integer.valueOf(i6);
            numValueOf2 = Integer.valueOf(i4);
            str2 = (String) fumVar.invoke(numValueOf, numValueOf2);
        }
        1Rt r10 = 2QL.A00(r9, 20Y.A0G(2H1.A0W(Fv5.A0V(1Rt.A02, 26), Fv5.A0t()), iAYS3));
        if (g07 != null) {
            r10 = Fv4.A0M(g07, 20Y.A0d(r10, true));
        }
        if (this.A0A) {
            r10 = 2H1.A0B(r10, A0B);
        }
        if (str2 != null) {
            r10 = 2Jv.A06(r10, str2);
        }
        ArrayList arrayListA0z = 001.A0z();
        InterfaceC6702NRw interfaceC6702NRw = this.A02;
        if (interfaceC6702NRw != null) {
            C6233N7l c6233N7l = (C6233N7l) interfaceC6702NRw;
            MGV mgv = z ? MGV.A1h : MGV.A1g;
            C6234N7m c6234N7m2 = interfaceC6703NRx instanceof C6234N7m ? c6234N7m : null;
            if (!c6233N7l.A04 || c6234N7m2 == null) {
                c3489Ltt = new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, mgv, GqK.A00, String.valueOf(c6234N7m.A02), null, null, null, null, null, 0, 0, 0, false, false, false, false);
            } else {
                InterfaceC6707NSb interfaceC6707NSb = c6233N7l.A00;
                String str3 = c6234N7m2.A02;
                List list = c6234N7m2.A03;
                C6403NEb c6403NEb = c6233N7l.A02;
                c3489Ltt = new C3614Lvv(interfaceC6707NSb, c6233N7l.A01, c6403NEb, null, mgv, null, str3, list, c6233N7l.A03, c6403NEb.A12, false, false);
            }
        } else {
            c3489Ltt = 8hY.A0O(r35, (1Rt) null, String.valueOf(c6234N7m.A02), 0, 0, -2, 0L);
        }
        arrayListA0z.add(c3489Ltt);
        return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
