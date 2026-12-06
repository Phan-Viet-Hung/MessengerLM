package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lz8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3811Lz8 extends 3DI {

    @Comparable(type = 0)
    @Prop(resType = iHq.A09)
    public float A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2Bn A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public P7n A05;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public OcG A06;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C1638L8f A07;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public NTN A08;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MigColorScheme A09;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public java.util.Map A0A;

    public C3811Lz8() {
        super("FriendsTabMontageSection");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 2CY A0H(2Ae r29) throws 0Up {
        2kX r0;
        2CX r2;
        MigColorScheme migColorScheme = this.A09;
        OcG ocG = this.A06;
        C1638L8f c1638L8f = this.A07;
        2Bn r11 = this.A04;
        int i = this.A02;
        int i2 = this.A01;
        java.util.Map map = this.A0A;
        NTN ntn = this.A08;
        P7n p7n = this.A05;
        FbUserSession fbUserSession = this.A03;
        float f = this.A00;
        boolean zA1Q = 18m.A1Q(r29, migColorScheme);
        4HW.A1H(2, ocG, c1638L8f, r11);
        csz.A0k(map);
        csz.A0l(ntn);
        csz.A0m(p7n);
        csz.A0d(fbUserSession);
        18w r19 = 18w.A00(99536);
        MZQ mzq = (MZQ) 195.A02(131389);
        18v r17 = 18v.A00(98921);
        18v r18 = 18v.A00(98920);
        Object objA06 = 1DJ.A06(fbUserSession, 147909);
        8SK r5 = (8SK) objA06;
        int iOrdinal = ocG.ordinal();
        if (iOrdinal == 0) {
            synchronized (objA06) {
                if (8SK.A01(r5).isMarkerOn(5510782)) {
                    8SK.A01(r5).markerPoint(5510782, "loaded_state_with_shimmer");
                } else {
                    0sS.A0E("PeopleMontageTrayRenderTTILogger", "markMontageShimmerRendered called before starting marker");
                }
            }
            Context context = ((1PS) r29).A0B;
            double dA00 = mzq.A00(context, i, 2);
            2kY r7 = 2kX.A00(r29);
            C3722Lxh c3722Lxh = new C3722Lxh();
            C2594LfR c2594LfR = new C2594LfR(c3722Lxh, r29, 0);
            c2594LfR.A00.A01 = C2594LfR.A02(c2594LfR, c3722Lxh, r29).A00();
            c2594LfR.A0M();
            context.getResources();
            C2922Lkk c2922Lkk = new C2922Lkk();
            c2922Lkk.A03 = (int) dA00;
            c2922Lkk.A01 = (int) (dA00 / 0.75d);
            c2922Lkk.A02 = 6;
            c2922Lkk.A00 = 2;
            c2922Lkk.A04 = migColorScheme;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2594LfR.A00.A00 = c2922Lkk.makeShallowCopy();
            r7.A04(c2594LfR);
            r0 = r7.A03();
            r2 = new 2CX();
        } else {
            if (iOrdinal != zA1Q) {
                if (iOrdinal != 2) {
                    throw 18k.A1A();
                }
                C2755Li3 c2755Li3 = new C2755Li3();
                c2755Li3.A00 = fbUserSession;
                c2755Li3.A02 = migColorScheme;
                c2755Li3.A01 = ntn;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                2kY r1 = 2kX.A00(r29);
                r1.A05(c2755Li3);
                2kX r3 = r1.A03();
                2CX r4 = new 2CX();
                r4.A01(r3);
                2CY r6 = r4.A00;
                synchronized (objA06) {
                    if (8SK.A01(r5).isMarkerOn(5510782)) {
                        8SK.A01(r5).markerPoint(5510782, "loaded_null_state");
                        8SK.A01(r5).markerAnnotate(5510782, "end_reason", "null_state");
                        8SK.A01(r5).markerEnd(5510782, (short) 2);
                        r5.A02.set(false);
                        8SK.A02(r5);
                    } else {
                        0sS.A0G("PeopleMontageTrayRenderTTILogger", "markMontageShimmerRendered called before starting marker");
                    }
                }
                return r6;
            }
            r19.get();
            2O8 r110 = (2O8) r17.get();
            2Ud r8 = (2Ud) r18.get();
            int i3 = i >= ((SlB) 19I.A0F(mzq.A00)).A07() ? 6 : 2;
            ImmutableList immutableListA00 = C1639L8g.A00(fbUserSession, c1638L8f, migColorScheme, null, map, false);
            Context context2 = ((1PS) r29).A0B;
            double dA01 = mzq.A00(context2, i, i3);
            double d = dA01 / 0.75d;
            if (r110.A00()) {
                int size = c1638L8f.A02.size();
                synchronized (r8.A03) {
                    r8.A02 = size;
                }
            }
            C3813LzA c3813LzA = new C3813LzA();
            c3813LzA.A09 = c1638L8f;
            c3813LzA.A0B = immutableListA00;
            c3813LzA.A07 = r11;
            c3813LzA.A0A = migColorScheme;
            c3813LzA.A05 = (int) dA01;
            c3813LzA.A03 = (int) d;
            context2.getResources();
            c3813LzA.A04 = 6;
            c3813LzA.A01 = 12;
            c3813LzA.A02 = i3;
            c3813LzA.A08 = p7n;
            c3813LzA.A00 = i2;
            c3813LzA.A06 = fbUserSession;
            r2 = new 2CX();
            r2.A01(c3813LzA);
            if (f > 0.0f) {
                2kY r9 = 2kX.A00(new 2Ae(r29));
                r9.A05(new 2JV(Fv6.A0J(1Rt.A02, f), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                r0 = r9.A03();
            } else {
                r0 = null;
            }
        }
        r2.A01(r0);
        return r2.A00;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void A0P(2Cg r6, 2Ae r7, int i, int i2, int i3, long j, boolean z, boolean z2) throws 0Up {
        OcG ocG = this.A06;
        FbUserSession fbUserSession = this.A03;
        int iA02 = HqC.A02(ocG, fbUserSession, 1);
        int iOrdinal = ocG.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return;
        }
        if (iOrdinal != iA02) {
            throw 18k.A1A();
        }
        Pj9 pj9 = (Pj9) 1DJ.A06(fbUserSession, 149364);
        synchronized (pj9) {
            A0U a0u = pj9.A02;
            if (a0u != null) {
                a0u.A02();
            }
        }
    }

    public boolean A0f(3DI r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                C3811Lz8 c3811Lz8 = (C3811Lz8) r5;
                FbUserSession fbUserSession = this.A03;
                FbUserSession fbUserSession2 = c3811Lz8.A03;
                if (fbUserSession != null) {
                    if (fbUserSession.equals(fbUserSession2)) {
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A01 == c3811Lz8.A01) {
                    2Bn r1 = this.A04;
                    2Bn r0 = c3811Lz8.A04;
                    if (r1 != null) {
                        if (!r1.equals(r0)) {
                            return false;
                        }
                    } else if (r0 != null) {
                        return false;
                    }
                    OcG ocG = this.A06;
                    OcG ocG2 = c3811Lz8.A06;
                    if (ocG != null) {
                        if (!ocG.equals(ocG2)) {
                            return false;
                        }
                    } else if (ocG2 != null) {
                        return false;
                    }
                    MigColorScheme migColorScheme = this.A09;
                    MigColorScheme migColorScheme2 = c3811Lz8.A09;
                    if (migColorScheme != null) {
                        if (!migColorScheme.equals(migColorScheme2)) {
                            return false;
                        }
                    } else if (migColorScheme2 != null) {
                        return false;
                    }
                    C1638L8f c1638L8f = this.A07;
                    C1638L8f c1638L8f2 = c3811Lz8.A07;
                    if (c1638L8f != null) {
                        if (!c1638L8f.equals(c1638L8f2)) {
                            return false;
                        }
                    } else if (c1638L8f2 != null) {
                        return false;
                    }
                    NTN ntn = this.A08;
                    NTN ntn2 = c3811Lz8.A08;
                    if (ntn != null) {
                        if (!ntn.equals(ntn2)) {
                            return false;
                        }
                    } else if (ntn2 != null) {
                        return false;
                    }
                    java.util.Map map = this.A0A;
                    java.util.Map map2 = c3811Lz8.A0A;
                    if (map != null) {
                        if (!map.equals(map2)) {
                            return false;
                        }
                    } else if (map2 != null) {
                        return false;
                    }
                    P7n p7n = this.A05;
                    P7n p7n2 = c3811Lz8.A05;
                    if (p7n != null) {
                        if (!p7n.equals(p7n2)) {
                            return false;
                        }
                    } else if (p7n2 != null) {
                        return false;
                    }
                    if (Float.compare(this.A00, c3811Lz8.A00) != 0 || this.A02 != c3811Lz8.A02) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
