package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LvX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3590LvX extends 1NX {
    public 1Rt A00;
    public InterfaceC6707NSb A01;
    public Mm8 A02;
    public C6143N3r A03;
    public Function1 A04;
    public 5zU A05;

    public static final 2JV A03(1Jx r9, 1Rt r10, int i) {
        GradientDrawable gradientDrawableA0A = Fv7.A0A();
        gradientDrawableA0A.setColor(i);
        return new 2JV(r10.A00(20Y.A02(gradientDrawableA0A, 1Rt.A02)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, 2JR.A03, (5tT) null, (String) null, 18l.A0w(r9), false);
    }

    public static final 2JV A04(65P r24, long j, long j2, boolean z, boolean z2) {
        MGY mgy;
        long jA09;
        2JV r6;
        2JV r0;
        20X r13 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        if (z) {
            1Rt r7 = Fv4.A0S(r13, j);
            jA09 = 2J6.A09();
            1Rt r12 = Fv6.A0L(r7, jA09);
            mgy = MGY.A2U;
            7HS r8 = 7HS.A0t;
            r6 = A03(2ZU.A01(AbstractC5346Mmq.A0E(r24, r8, AbstractC1600L6t.A0u()), Fv4.A0S(r13, j2)), r12, AbstractC5346Mmq.A06(r24, mgy, null));
        } else {
            int iA02 = C5176MiH.A01.A02(MCR.MemuSmileyLeft, null);
            mgy = MGY.A2U;
            Drawable drawableMutate = AbstractC5346Mmq.A0B(r24, iA02).mutate();
            csz.A0a(drawableMutate);
            AbstractC1602L6v.A1A(drawableMutate, AbstractC5346Mmq.A05(r24, mgy));
            1Rt r9 = Fv4.A0S(r13, j);
            jA09 = 2J6.A09();
            r6 = 2ZU.A01(drawableMutate, Fv6.A0L(r9, jA09));
        }
        arrayListA0z.add(r6);
        if (z2) {
            1Rt r3 = Fv6.A0L(Fv4.A0S(r13, j), jA09);
            7HS r2 = 7HS.A0t;
            r0 = A03(2ZU.A01(AbstractC5346Mmq.A0E(r24, r2, AbstractC1600L6t.A0u()), Fv4.A0S(r13, j2)), r3, AbstractC5346Mmq.A06(r24, mgy, null));
        } else {
            Drawable drawableMutate2 = AbstractC5346Mmq.A0B(r24, C5176MiH.A01.A02(MCR.MemuSmileyRight, null)).mutate();
            csz.A0a(drawableMutate2);
            AbstractC1602L6v.A1A(drawableMutate2, AbstractC5346Mmq.A05(r24, mgy));
            r0 = 2ZU.A01(drawableMutate2, Fv6.A0L(Fv4.A0S(r13, j), jA09));
        }
        arrayListA0z.add(r0);
        return new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final void A05(InterfaceC6994NbN interfaceC6994NbN) {
        JSONObject jSONObjectA1B = 001.A1B();
        jSONObjectA1B.put("type", "memu_stop_detector");
        if (interfaceC6994NbN != null) {
            ((bDz) ((bsr) interfaceC6994NbN).A00.A02.getValue()).A01(jSONObjectA1B);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0426  */
    /* JADX WARN: Code duplicated, block: B:102:0x042a  */
    /* JADX WARN: Code duplicated, block: B:103:0x042f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0433  */
    /* JADX WARN: Code duplicated, block: B:106:0x0438  */
    /* JADX WARN: Code duplicated, block: B:108:0x043c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0441  */
    /* JADX WARN: Code duplicated, block: B:111:0x0445  */
    /* JADX WARN: Code duplicated, block: B:112:0x044a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0451  */
    /* JADX WARN: Code duplicated, block: B:115:0x0456  */
    /* JADX WARN: Code duplicated, block: B:47:0x029c  */
    /* JADX WARN: Code duplicated, block: B:49:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x02be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:73:0x03da  */
    /* JADX WARN: Code duplicated, block: B:82:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x03fa  */
    public 1Jx render(2Gk r69) {
        int i;
        String strA0I;
        2Km c3678Lwy;
        csz.A0q(r69, 0);
        r69.A09(-2144385018, 0);
        try {
            2Vu r9 = C6564NMm.A01(r69, 32);
            r69.A09(-2144385017, 0);
            2np r7 = C6564NMm.A00(r69, 31);
            r69.A09(-2144385016, 0);
            2np r28 = C6564NMm.A00(r69, 30);
            r69.A09(-2144385015, 0);
            InterfaceC6994NbN interfaceC6994NbN = (InterfaceC6994NbN) 2Gp.A00(r69, C6570NMs.A00(r69, this, 95), new Object[0]);
            r69.A07();
            r69.A09(-2144385014, 0);
            Unit unit = Unit.INSTANCE;
            2Vw.A00(r69, new C6554NMc(24, r28, interfaceC6994NbN, this, r7, r69), new Object[]{unit});
            r69.A07();
            r69.A09(-2144385013, 0);
            Drawable drawableA00 = AbstractC5189MiZ.A00(r69, C6558NMg.A02(r69, 78), new Object[]{EnumC4085MBf.MEMU_SHUTTER_BUTTON_ENABLED});
            C6143N3r c6143N3r = this.A03;
            NRP nrp = c6143N3r.A00;
            NRS nrs = c6143N3r.A01;
            boolean z = nrs instanceof N40;
            Boolean bool = (Boolean) r9.getValue();
            boolean zBooleanValue = bool.booleanValue();
            r69.A09(-2144385012, 0);
            2Vw.A00(r69, new NMV(r9, nrs, this, nrp, interfaceC6994NbN, 5, z, zBooleanValue), new Object[]{nrp, nrs, Boolean.valueOf(z), this.A04, bool});
            r69.A07();
            r69.A09(-2144385011, 0);
            2Vw.A00(r69, new C6524NKy(20, interfaceC6994NbN, r9, zBooleanValue), new Object[]{unit});
            r69.A07();
            long jA08 = AbstractC5346Mmq.A08(r69, MGW.A14);
            long jA09 = AbstractC5346Mmq.A08(r69, MGW.A13);
            N45 n45 = N45.A00;
            float fA01 = AbstractC1602L6v.A01(nrs.equals(n45) ? 1 : 0);
            20X r6 = 1Rt.A02;
            1Rt r1 = 2QL.A06(AbstractC1604L6x.A0I(r6, 100.0f, 1.0f));
            long jA0J = 2J6.A0J();
            1Rt r41 = AbstractC1604L6x.A0I(2H1.A0F(r6, 1S9.A06(jA0J)), 85.0f, 1.0f);
            1Rt r58 = Fv5.A0Q(this.A00, 100.0f);
            2JS r52 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            ArrayList arrayListA0z2 = 001.A0z();
            1Rt r10 = 20Y.A0C(Fv5.A0Q(r6, 100.0f), fA01);
            csz.A0n(r28);
            csz.A0o(r7);
            C3645LwR c3645LwR = new C3645LwR();
            c3645LwR.A00 = r28;
            c3645LwR.A01 = r7;
            c3645LwR.A02 = r10;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3645LwR);
            if (nrs.equals(n45)) {
                arrayListA0z2.add(new 2JV(20Y.A0G(r1, -2135048771), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            }
            AbstractC1604L6x.A0u(r1, arrayListA0z2, new ctk(nrp, r69, 64));
            boolean z2 = nrp instanceof N3V;
            if (z2) {
                N3V n3v = (N3V) nrp;
                if (!n3v.A00) {
                    7HS r13 = 7HS.A0k;
                    arrayListA0z2.add(A03(2ZU.A01(AbstractC5346Mmq.A0D(r69, r13, MGY.A2U), Fv4.A0S(r6, jA09)), 20Y.A0K(2QL.A06(Fv4.A0S(2QL.A0W(r6, (Float) null, (Float) null, Float.valueOf(40.0f), (Float) null, (Float) null, Float.valueOf(-5.0f), (Float) null), jA08)), 2J6.A07()), -1));
                }
                if (!n3v.A01) {
                    7HS r11 = 7HS.A0l;
                    arrayListA0z2.add(A03(2ZU.A01(AbstractC5346Mmq.A0D(r69, r11, MGY.A2U), Fv4.A0S(r6, jA09)), 20Y.A0K(2QL.A06(Fv4.A0S(2QL.A0W(r6, (Float) null, (Float) null, Float.valueOf(40.0f), (Float) null, (Float) null, (Float) null, Float.valueOf(-5.0f)), jA08)), 2J6.A07()), -1));
                }
            }
            arrayListA0z.add(new 2JV(r41, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            long jA010 = 2J6.A09();
            1Rt r32 = Fv6.A0a(r6, 1S9.A06(jA010), jA010);
            boolean z3 = nrp instanceof N3W;
            if (z3 && ((nrs instanceof N43) || (nrs instanceof N40) || (nrs instanceof N41) || (nrs instanceof N42) || (nrs instanceof N47))) {
                i = 2132028322;
            } else if (nrp instanceof C6126N3a) {
                i = 2132028407;
            } else if (z2) {
                N3V n3v2 = (N3V) nrp;
                if (n3v2.A00 && n3v2.A01) {
                    i = 2132028385;
                } else if (!(nrp instanceof N3Y)) {
                    i = 2132028385;
                } else if (!z2 && ((nrs instanceof N43) || (nrs instanceof N40) || (nrs instanceof N41) || (nrs instanceof N42))) {
                    N3V n3v3 = (N3V) nrp;
                    if (n3v3.A00) {
                        i = 2132028396;
                    } else {
                        i = n3v3.A01 ? 2132028395 : 2132028360;
                    }
                } else if (nrs instanceof N46) {
                    i = 2132028362;
                } else if (nrs instanceof N48) {
                    i = 2132028368;
                } else if (nrs instanceof N49) {
                    i = 2132028369;
                } else if (nrs instanceof N44) {
                    i = 2132028361;
                } else {
                    i = 2132028363;
                    if (nrs instanceof N4A) {
                        i = 2132028408;
                    }
                }
            } else if (!(nrp instanceof N3Y)) {
                i = 2132028385;
            } else if (!z2) {
                if (nrs instanceof N46) {
                    i = 2132028362;
                } else if (nrs instanceof N48) {
                    i = 2132028368;
                } else if (nrs instanceof N49) {
                    i = 2132028369;
                } else if (nrs instanceof N44) {
                    i = 2132028361;
                } else {
                    i = 2132028363;
                    if (nrs instanceof N4A) {
                        i = 2132028408;
                    }
                }
            } else if (nrs instanceof N46) {
                i = 2132028362;
            } else if (nrs instanceof N48) {
                i = 2132028368;
            } else if (nrs instanceof N49) {
                i = 2132028369;
            } else if (nrs instanceof N44) {
                i = 2132028361;
            } else {
                i = 2132028363;
                if (nrs instanceof N4A) {
                    i = 2132028408;
                }
            }
            String strA0I2 = 2ZT.A0I(r69, i);
            1QN r33 = 1QN.A01;
            MGY mgy = MGY.A2d;
            MGV mgv = MGV.A0a;
            long jA011 = 2J6.A08();
            C4035M9g c4035M9gA00 = C4035M9g.A00(jA011);
            1RT r35 = 1RT.A03;
            arrayListA0z.add(new C3489Ltt(null, null, r32, r33, null, r35, mgy, mgv, c4035M9gA00, strA0I2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            boolean z4 = nrp instanceof C6126N3a;
            if (z4) {
                1Rt r34 = Fv6.A0L(r6, jA010);
                if (z4) {
                    strA0I = 2ZT.A0I(r69, 2132028386);
                } else {
                    strA0I = 2ZT.A0I(r69, 2132028364);
                }
                arrayListA0z.add(new C3489Ltt(null, null, r34, r33, null, r35, mgy, MGV.A02, C4035M9g.A00(jA011), strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                if (z4) {
                    if (z3) {
                        if (nrs.equals(n45)) {
                            if (!z2 || (nrp instanceof N3Y)) {
                            }
                        }
                    } else if (!z2) {
                    }
                }
                return new 2IP(r58, (1S9) null, (1S9) null, (2JS) null, r52, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (z3) {
                if (!nrs.equals(n45)) {
                    1Rt r36 = Fv6.A0L(r6, jA010);
                    if (z4) {
                        strA0I = 2ZT.A0I(r69, 2132028386);
                    } else {
                        strA0I = 2ZT.A0I(r69, 2132028364);
                    }
                    arrayListA0z.add(new C3489Ltt(null, null, r36, r33, null, r35, mgy, MGV.A02, C4035M9g.A00(jA011), strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    if (z4) {
                        if (z3) {
                            if (nrs.equals(n45)) {
                                if (!z2) {
                                }
                            }
                        } else if (!z2) {
                        }
                    }
                } else if (nrs.equals(n45)) {
                    if (!z2) {
                    }
                }
            } else if (!z2) {
            }
            return new 2IP(r58, (1S9) null, (1S9) null, (2JS) null, r52, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            arrayListA0z.add(new 2JV(2QL.A0Q(2H1.A08(r6, 100.0f), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            1Rt r0 = AbstractC1604L6x.A0I(r6, 33.0f, 1.0f);
            long jA0d = 2J6.A0d(120);
            1Rt r47 = Fv6.A0M(2H1.A0B(r0, jA0d), jA0J);
            2JR r53 = 2JR.A03;
            ArrayList arrayListA0z3 = 001.A0z();
            if (z3) {
                int iA02 = C5176MiH.A01.A02(MCR.MemuSmileyCenter, null);
                MGY mgy2 = MGY.A2U;
                Drawable drawableMutate = AbstractC5346Mmq.A0B(r69, iA02).mutate();
                csz.A0a(drawableMutate);
                AbstractC1602L6v.A1A(drawableMutate, AbstractC5346Mmq.A05(r69, mgy2));
                c3678Lwy = 2ZU.A01(drawableMutate, Fv4.A0S(r6, jA08));
            } else if (z2) {
                N3V n3v4 = (N3V) nrp;
                c3678Lwy = A04(r69, jA08, jA09, n3v4.A00, n3v4.A01);
            } else {
                if (nrp instanceof N3Y) {
                    if (!18k.A1Y(AbstractC1600L6t.A0W(this.A01), 36318793213097922L)) {
                        c3678Lwy = A04(r69, jA08, jA09, true, true);
                    }
                    arrayListA0z.add(new 2JV(r47, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r52, r53, (5tT) null, (String) null, arrayListA0z3, false));
                    return new 2IP(r58, (1S9) null, (1S9) null, (2JS) null, r52, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                c3678Lwy = new C3678Lwy(drawableA00, ImageView.ScaleType.CENTER_CROP, Fv4.A0V(2H1.A0B(2QL.A07(2H1.A02(r6), 1.0f), jA0d), r69, 2132028394).A00(C6615NOm.A01(r6, r28, this, 74)));
            }
            arrayListA0z3.add(c3678Lwy);
            arrayListA0z.add(new 2JV(r47, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r52, r53, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r58, (1S9) null, (1S9) null, (2JS) null, r52, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r69.A07();
            throw th;
        }
    }
}
