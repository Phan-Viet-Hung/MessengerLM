package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mkn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5261Mkn {
    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0022  */
    /* JADX WARN: Code duplicated, block: B:18:0x0041 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    public static final float A00(NS1 ns1, 65P r7, HlN hlN, int i, boolean z) {
        Context contextA05;
        String str;
        float fFvB;
        if (z) {
            C6403NEb c6403NEb = (C6403NEb) hlN;
            if (c6403NEb.A1K && c6403NEb.A0l) {
                if (!c6403NEb.A0o) {
                    contextA05 = Fv3.A05(r7);
                    str = c6403NEb.A0S;
                    if (i == 0) {
                        throw 18n.A0J(i);
                    }
                    csz.A0n(contextA05);
                    float fFvB2 = AbstractC4543MTu.A00(ns1, str).FvB(MGX.A1B);
                    csz.A0n(contextA05);
                    fFvB = fFvB2 - AbstractC4543MTu.A00(ns1, str).FvB(MGX.A1A);
                    if (fFvB >= 0.0f) {
                        return fFvB;
                    }
                } else {
                    if (i != 0) {
                        throw 18n.A0J(i);
                    }
                    if (!C5267Mkt.A00()) {
                        contextA05 = Fv3.A05(r7);
                        str = c6403NEb.A0S;
                        if (i == 0) {
                            throw 18n.A0J(i);
                        }
                        csz.A0n(contextA05);
                        float fFvB3 = AbstractC4543MTu.A00(ns1, str).FvB(MGX.A1B);
                        csz.A0n(contextA05);
                        fFvB = fFvB3 - AbstractC4543MTu.A00(ns1, str).FvB(MGX.A1A);
                        if (fFvB >= 0.0f) {
                            return fFvB;
                        }
                    }
                }
            }
        }
        return 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    /* JADX WARN: Code duplicated, block: B:16:0x004d A[PHI: r2 r3 r4 r5
      0x004d: PHI (r2v3 X.1S9) = (r2v1 X.1S9), (r2v5 X.1S9) binds: [B:24:0x0085, B:15:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r3v3 X.1S9) = (r3v1 X.1S9), (r3v5 X.1S9) binds: [B:24:0x0085, B:15:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r4v3 X.20X) = (r4v1 X.20X), (r4v4 X.20X) binds: [B:24:0x0085, B:15:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r5v2 float) = (r5v1 float), (r5v3 float) binds: [B:24:0x0085, B:15:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0057  */
    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:25:0x0087  */
    /* JADX WARN: Code duplicated, block: B:26:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    public static final 1Rt A01(NS1 ns1, 65P r5, HlN hlN, int i, boolean z, boolean z2) {
        Context contextA05;
        String str;
        InterfaceC7005Nba interfaceC7005NbaA00;
        MGX mgx;
        float fFvB;
        20X r4;
        1S9 r3;
        1S9 r2;
        double d;
        double d2;
        C6403NEb c6403NEb = (C6403NEb) hlN;
        if (!c6403NEb.A0l) {
            20X r6 = 1Rt.A02;
            long jA07 = ANS.A07();
            return Fv6.A0e(r6, 1S9.A06(jA07), jA07);
        }
        if (!c6403NEb.A0o) {
            contextA05 = Fv3.A05(r5);
            str = c6403NEb.A0S;
            if (z) {
                if (i == 0) {
                    throw 18n.A0J(i);
                }
                csz.A0n(contextA05);
                float fFvB2 = AbstractC4543MTu.A00(ns1, str).FvB(MGX.A1A);
                fFvB = AbstractC4543MTu.A00(ns1, str).FvB(MGX.A1C);
                r4 = 1Rt.A02;
                r3 = Fv7.A0w(fFvB2);
                r2 = Fv7.A0w(fFvB);
                if (z2) {
                    d = 0.0d;
                } else {
                    d = fFvB;
                }
            } else {
                if (i == 0) {
                    throw 18n.A0J(i);
                }
                csz.A0n(contextA05);
                interfaceC7005NbaA00 = AbstractC4543MTu.A00(ns1, str);
                mgx = MGX.A1B;
                float fFvB3 = interfaceC7005NbaA00.FvB(mgx);
                fFvB = AbstractC4543MTu.A00(ns1, str).FvB(MGX.A1D);
                r4 = 1Rt.A02;
                r3 = Fv7.A0w(fFvB3);
                if (c6403NEb.A0m) {
                    d2 = fFvB;
                } else {
                    d2 = 0.0d;
                }
                r2 = 4HX.A0R(d2);
                d = fFvB;
            }
        } else {
            if (i != 0) {
                throw 18n.A0J(i);
            }
            if (C5267Mkt.A00()) {
                Context contextA06 = Fv3.A05(r5);
                str = c6403NEb.A0S;
                csz.A0n(contextA06);
                interfaceC7005NbaA00 = AbstractC4543MTu.A00(ns1, str);
                mgx = MGX.A04;
            } else {
                contextA05 = Fv3.A05(r5);
                str = c6403NEb.A0S;
                if (z) {
                    if (i == 0) {
                        throw 18n.A0J(i);
                    }
                    csz.A0n(contextA05);
                    float fFvB4 = AbstractC4543MTu.A00(ns1, str).FvB(MGX.A1A);
                    fFvB = AbstractC4543MTu.A00(ns1, str).FvB(MGX.A1C);
                    r4 = 1Rt.A02;
                    r3 = Fv7.A0w(fFvB4);
                    r2 = Fv7.A0w(fFvB);
                    if (z2) {
                        d = 0.0d;
                    } else {
                        d = fFvB;
                    }
                } else {
                    if (i == 0) {
                        throw 18n.A0J(i);
                    }
                    csz.A0n(contextA05);
                    interfaceC7005NbaA00 = AbstractC4543MTu.A00(ns1, str);
                    mgx = MGX.A1B;
                }
            }
            float fFvB5 = interfaceC7005NbaA00.FvB(mgx);
            fFvB = AbstractC4543MTu.A00(ns1, str).FvB(MGX.A1D);
            r4 = 1Rt.A02;
            r3 = Fv7.A0w(fFvB5);
            if (c6403NEb.A0m) {
                d2 = fFvB;
            } else {
                d2 = 0.0d;
            }
            r2 = 4HX.A0R(d2);
            d = fFvB;
        }
        return Fv6.A0h(r4, r3, r2, Double.doubleToRawLongBits(d));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final 2IP A02(NS1 ns1, 65P r35, InterfaceC6707NSb interfaceC6707NSb, List list, Function1 function1, HlN hlN, C5309Mm7 c5309Mm7, NTK ntk, int i, boolean z) throws 0S4 {
        20X r5 = 1Rt.A02;
        int i2 = 0;
        boolean z2 = false;
        1Rt r0 = r5.A00(A01(ns1, r35, hlN, i, false, false));
        Float fValueOf = Float.valueOf(0.0f);
        1Rt r34 = 2QL.A0Q(r0, (1S9) null, (Float) null, fValueOf, (Float) null);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (((InterfaceC6721NSp) it.next()).E69()) {
                break;
            }
            i3++;
        }
        float f = ((C6403NEb) hlN).A00;
        int i4 = 0;
        for (Object obj : list) {
            i2++;
            if (i4 < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            InterfaceC6721NSp interfaceC6721NSp = (InterfaceC6721NSp) obj;
            2JV r10 = A03(ns1, r35, interfaceC6707NSb, i);
            if (r10 != null) {
                arrayListA0z.add(r10);
            }
            1NX r11 = ntk.Fzd(Fv3.A05(r35), null, c5309Mm7, interfaceC6721NSp, i4, 0, 0, 002.A0q(i4, 18k.A0C(list)), 002.A0q(i4, i3), z, false, false);
            float f2 = z2 ? f : 0.0f;
            if (r11 != null) {
                arrayListA0z.add(new 2IP((i4 <= 0 || f2 <= 0.0f) ? 2QL.A0Q(r5, (1S9) null, (Float) null, fValueOf, (Float) null) : 2QL.A0Q(2H1.A0N(r5, Fv7.A0w(f2)), (1S9) null, (Float) null, fValueOf, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, ANS.A0v(function1.invoke(r11)), false));
                z2 = true;
            }
            i4 = i2;
        }
        return new 2IP(r34, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final 2JV A03(NS1 ns1, 65P r11, InterfaceC6707NSb interfaceC6707NSb, int i) {
        boolean zA00;
        if (i != 0) {
            throw 18n.A0J(i);
        }
        csz.A0n(interfaceC6707NSb);
        if (!18k.A1Y(18k.A0Z(interfaceC6707NSb), 36319677974461456L)) {
            return null;
        }
        if (ns1 != null) {
            zA00 = ns1.DwR();
        } else {
            csz.A0n(Fv3.A05(r11));
            zA00 = 1bu.A00();
        }
        1Rt r3 = 20Y.A0C(Fv8.A0T(AbstractC1600L6t.A0S(), 2J6.A09()), 0.5f);
        csz.A0n(Fv3.A05(r11));
        1Rt r4 = 20Y.A0G(r3, AbstractC4543MTu.A00(ns1, null).AYS(MGY.A3K, zA00));
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(8hY.A0k(r11, "[UR]", 2J6.A02()));
        return new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
