package X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lxt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3734Lxt extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public NS2 A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Integer A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Integer A05;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A06;

    public C3734Lxt() {
        super("TopNavigationButtonComponent");
    }

    public static C2597LfU A04(1PS r4) {
        C3734Lxt c3734Lxt = new C3734Lxt();
        C2597LfU c2597LfU = new C2597LfU(c3734Lxt, r4, 0);
        c2597LfU.A03 = new String[]{"fbUserSession", "type"};
        BitSet bitSetA12 = Fv5.A12();
        c2597LfU.A02 = bitSetA12;
        c2597LfU.A00 = c3734Lxt;
        c2597LfU.A01 = r4;
        bitSetA12.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2597LfU;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x0126  */
    /* JADX WARN: Code duplicated, block: B:41:0x012b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0130  */
    public 1Jx A0w(1PS r38) {
        ady adyVar;
        EnumC4250MHz enumC4250MHz;
        FbUserSession fbUserSession = this.A02;
        int i = this.A01;
        Object objValueOf = this.A05;
        Object objValueOf2 = this.A04;
        int i2 = this.A00;
        boolean zA1Q = 18m.A1Q(r38, fbUserSession);
        InterfaceC6752NTz interfaceC6752NTzA0S = AbstractC1602L6v.A0S();
        1tf r10 = (1tf) 195.A02(131081);
        20X r3 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        if (objValueOf == null) {
            objValueOf = Float.valueOf(14.0f);
        }
        float fA02 = 18k.A02(objValueOf);
        if (objValueOf2 == null) {
            objValueOf2 = Float.valueOf(10.0f);
        }
        float fA03 = 18k.A02(objValueOf2);
        2KG r5 = 2KB.A04(r38);
        r5.A0f(40.0f);
        r5.A0S(40.0f);
        r5.A1Z(2J8.A02, 10.0f);
        r5.A23((i == 0 || i == 6 || i == 7 || i == 8) ? Fv5.A01(1js.A1e, r38) : -1);
        EnumC4248MHx enumC4248MHx = EnumC4248MHx.SIZE_20;
        Drawable drawableAt8 = null;
        if (i != 0) {
            if (i == 6) {
                adyVar = ady.AFk;
            } else {
                if (i != 7) {
                    if (i == 8) {
                        adyVar = ady.AJm;
                    }
                    r5.A26(drawableAt8);
                    r5.A0w(2132541732);
                    Fv3.A1N(r5);
                    r5.A1y(zA1Q);
                    r5.A11(zA1Q ? 1 : 0);
                    if (i2 == 0) {
                        if (i != 0) {
                            i2 = 2132023588;
                        } else if (i != 6) {
                            i2 = 2132023589;
                        } else if (i != 7) {
                            i2 = 2132023592;
                            if (i != 8) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 2132023591;
                        }
                    }
                    r5.A0x(i2);
                    r5.A1I(r38.A0A(C3734Lxt.class, "TopNavigationButtonComponent"));
                    r5.A0B();
                    2KB r6 = r5.A00;
                    csz.A0a(r6);
                    long jA0Y = 2J6.A0Y();
                    long jA07 = 2J6.A07();
                    int iA01 = Fv5.A01(1js.A2N, r38);
                    long jDoubleToRawLongBits = Double.doubleToRawLongBits(12.0d);
                    arrayListA0z.add(new 8ep((Drawable) null, r6, (1PX) null, 2H1.A0v(r3, 1S9.A06(jDoubleToRawLongBits), 1S9.A06(Fv3.A03(fA02)), 1S9.A06(jDoubleToRawLongBits), 1S9.A06(Fv3.A03(fA03))), 1S9.A06(jA0Y), 1S9.A06(jA07), (1S9) null, (1S9) null, (1S9) null, (String) null, iA01, 0, 922746880, 50331648, zA1Q, false, false, false, false));
                    return new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                adyVar = ady.AIV;
            }
            enumC4250MHz = EnumC4250MHz.FILLED;
        } else {
            adyVar = 1tf.A01(r10.A00) ? ady.A2r : ady.A2o;
            enumC4250MHz = EnumC4250MHz.OUTLINE;
        }
        drawableAt8 = interfaceC6752NTzA0S.At8(r38.A0B, adyVar, enumC4248MHx, enumC4250MHz);
        r5.A26(drawableAt8);
        r5.A0w(2132541732);
        Fv3.A1N(r5);
        r5.A1y(zA1Q);
        r5.A11(zA1Q ? 1 : 0);
        if (i2 == 0) {
            if (i != 0) {
                i2 = 2132023588;
            } else if (i != 6) {
                i2 = 2132023589;
            } else if (i != 7) {
                i2 = 2132023592;
                if (i != 8) {
                    i2 = 0;
                }
            } else {
                i2 = 2132023591;
            }
        }
        r5.A0x(i2);
        r5.A1I(r38.A0A(C3734Lxt.class, "TopNavigationButtonComponent"));
        r5.A0B();
        2KB r7 = r5.A00;
        csz.A0a(r7);
        long jA0Y2 = 2J6.A0Y();
        long jA08 = 2J6.A07();
        int iA02 = Fv5.A01(1js.A2N, r38);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(12.0d);
        arrayListA0z.add(new 8ep((Drawable) null, r7, (1PX) null, 2H1.A0v(r3, 1S9.A06(jDoubleToRawLongBits2), 1S9.A06(Fv3.A03(fA02)), 1S9.A06(jDoubleToRawLongBits2), 1S9.A06(Fv3.A03(fA03))), 1S9.A06(jA0Y2), 1S9.A06(jA08), (1S9) null, (1S9) null, (1S9) null, (String) null, iA02, 0, 922746880, 50331648, zA1Q, false, false, false, false));
        return new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public Object A11(5nA r4, Object obj) {
        int i = r4.A01;
        if (i == -1351902487) {
            NS2 ns2 = r4.A00.A01.A03;
            if (ns2 != null) {
                ns2.ETK();
                return null;
            }
        } else if (i == -1048037474) {
            7Bs.A1G(r4, obj);
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A06, null, this.A03, Integer.valueOf(this.A00), this.A02, 001.A0M(), this.A04, null, null, this.A05, 001.A0L(), Integer.valueOf(this.A01)};
    }
}
