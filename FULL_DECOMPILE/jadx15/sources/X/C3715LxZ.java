package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LxZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3715LxZ extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A02;

    public C3715LxZ() {
        super("FigNTSwitchComponent");
    }

    public 1Jx A0w(1PS r12) {
        iDi idiA0J = Fv5.A0J(r12);
        Vln vln = this.A01;
        9Ae r5 = this.A02;
        Boolean boolValueOf = idiA0J.A00;
        boolean z = idiA0J.A01;
        csz.A0q(vln, 2);
        Uut uutA04 = Ssq.A04(vln, r5, 54);
        Uut uutA05 = Ssq.A04(vln, r5, 57);
        boolean z2 = vln.getBoolean(55, true);
        String string = vln.getString(38);
        boolean z3 = vln.getBoolean(53, false);
        if (z3 != z) {
            csz.A0p(r5);
            Object objA07 = UwI.A07(vln, r5);
            csz.A0p(objA07);
            boolValueOf = Boolean.valueOf(z3);
            ((UEE) objA07).A00[1] = boolValueOf;
            if (r12.A01 != null) {
                r12.A0Q(AbstractC1602L6v.A0Y(boolValueOf), C3715LxZ.class);
            }
            if (r12.A01 != null) {
                r12.A0Q(new 2of(new Object[]{boolValueOf}, -2147483647), C3715LxZ.class);
            }
        }
        C3728Lxn c3728Lxn = new C3728Lxn();
        C2557Leg c2557Leg = new C2557Leg(c3728Lxn, r12, 0);
        c2557Leg.A00 = c3728Lxn;
        c2557Leg.A01 = r12;
        csz.A0p(boolValueOf);
        boolean zBooleanValue = boolValueOf.booleanValue();
        C3728Lxn c3728Lxn2 = c2557Leg.A00;
        c3728Lxn2.A01 = zBooleanValue;
        c3728Lxn2.A02 = z2;
        c2557Leg.A00.A00 = z2 ? r12.A0C(C3715LxZ.class, "FigNTSwitchComponent", new Object[]{uutA04, uutA05}, -1554445437) : null;
        c2557Leg.A1m(string);
        c2557Leg.A0B();
        C3728Lxn c3728Lxn3 = c2557Leg.A00;
        csz.A0a(c3728Lxn3);
        return c3728Lxn3;
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new iDi();
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public Object A11(5nA r12, Object obj) {
        int i = r12.A01;
        if (i == -1554445437) {
            1K1 r0 = r12.A00;
            C3715LxZ c3715LxZ = r0.A01;
            1PS r9 = r0.A00;
            boolean z = ((MXN) obj).A01;
            Object[] objArr = r12.A03;
            Uut uut = (Uut) objArr[0];
            Uut uut2 = (Uut) objArr[1];
            C3715LxZ c3715LxZ2 = c3715LxZ;
            Vln vln = c3715LxZ2.A01;
            9Ae r3 = c3715LxZ2.A02;
            csz.A0q(r9, 0);
            csz.A0q(vln, 1);
            Boolean boolValueOf = Boolean.valueOf(z);
            if (r9.A01 != null) {
                r9.A0Q(AbstractC1602L6v.A0Y(boolValueOf), C3715LxZ.class);
            }
            csz.A0p(r3);
            AbstractC1604L6x.A0O(vln, r3).A00[1] = boolValueOf;
            if (z) {
                if (uut != null) {
                    uut.A05();
                    return null;
                }
            } else if (uut2 != null) {
                uut2.A05();
                return null;
            }
        } else if (i == -1048037474) {
            7Bs.A1G(r12, obj);
        }
        return null;
    }

    public void A14(1PS r6, 2vS r7) {
        iDi idi = (iDi) r7;
        Vln vln = this.A01;
        csz.A0g(vln);
        Boolean boolValueOf = Boolean.valueOf(vln.getBoolean(53, false));
        idi.A01 = vln.getBoolean(53, false);
        idi.A00 = boolValueOf;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
