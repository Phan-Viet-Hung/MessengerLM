package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.Lxa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3716Lxa extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A02;

    public C3716Lxa() {
        super("FigNTCheckBoxComponent");
    }

    public 1Jx A0w(1PS r14) {
        C3789Lym c3789Lym = (C3789Lym) Fv5.A0J(r14);
        FbUserSession fbUserSession = this.A00;
        Vln vln = this.A01;
        9Ae r11 = this.A02;
        boolean z = c3789Lym.A00;
        boolean z2 = c3789Lym.A01;
        csz.A0q(fbUserSession, 1);
        csz.A0q(vln, 2);
        Uut uutA04 = Ssq.A04(vln, r11, 54);
        Uut uutA05 = Ssq.A04(vln, r11, 57);
        boolean z3 = vln.getBoolean(55, true);
        String string = vln.getString(38);
        boolean z4 = vln.getBoolean(53, false);
        if (z2 != z4) {
            csz.A0p(r11);
            UEE ueeA0O = AbstractC1604L6x.A0O(vln, r11);
            Boolean boolValueOf = Boolean.valueOf(z4);
            ueeA0O.A00[1] = boolValueOf;
            if (r14.A01 != null) {
                r14.A0Q(AbstractC1602L6v.A0Y(boolValueOf), C3716Lxa.class);
            }
            if (r14.A01 != null) {
                r14.A0Q(new 2of(new Object[]{boolValueOf}, -2147483647), C3716Lxa.class);
            }
            z = z4;
        }
        C2575Ley c2575LeyA04 = C3756LyF.A04(r14);
        C3756LyF c3756LyF = c2575LeyA04.A00;
        c3756LyF.A02 = fbUserSession;
        c2575LeyA04.A02.set(0);
        c3756LyF.A04 = Boolean.valueOf(z);
        c2575LeyA04.A00.A03 = z3 ? r14.A0C(C3716Lxa.class, "FigNTCheckBoxComponent", new Object[]{uutA04, uutA05}, -952092468) : null;
        c2575LeyA04.A1m(string);
        3DF.A05(c2575LeyA04.A02, c2575LeyA04.A03, 1);
        c2575LeyA04.A0B();
        C3756LyF c3756LyF2 = c2575LeyA04.A00;
        csz.A0a(c3756LyF2);
        return c3756LyF2;
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3789Lym();
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public Object A11(5nA r11, Object obj) {
        int i = r11.A01;
        if (i == -1048037474) {
            7Bs.A1G(r11, obj);
            return null;
        }
        if (i == -952092468) {
            1K1 r0 = r11.A00;
            C3716Lxa c3716Lxa = r0.A01;
            1PS r6 = r0.A00;
            boolean z = ((MXN) obj).A01;
            Object[] objArr = r11.A03;
            Uut uut = (Uut) objArr[0];
            Uut uut2 = (Uut) objArr[1];
            C3716Lxa c3716Lxa2 = c3716Lxa;
            Vln vln = c3716Lxa2.A01;
            9Ae r1 = c3716Lxa2.A02;
            csz.A0n(r6);
            csz.A0f(vln);
            csz.A0p(r1);
            UEE ueeA0O = AbstractC1604L6x.A0O(vln, r1);
            Boolean boolValueOf = Boolean.valueOf(z);
            ueeA0O.A00[1] = boolValueOf;
            if (z) {
                if (uut != null) {
                    uut.A05();
                }
            } else if (uut2 != null) {
                uut2.A05();
            }
            if (r6.A01 != null) {
                r6.A0S(Fv6.A0I(boolValueOf, 0), C3716Lxa.class, "updateState:FigNTCheckBoxComponent.updateChecked");
            }
        }
        return null;
    }

    public void A14(1PS r4, 2vS r5) {
        C3789Lym c3789Lym = (C3789Lym) r5;
        Vln vln = this.A01;
        csz.A0g(vln);
        boolean z = vln.getBoolean(53, false);
        c3789Lym.A01 = z;
        c3789Lym.A00 = z;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
