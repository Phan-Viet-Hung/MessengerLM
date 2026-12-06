package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lxb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3717Lxb extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A02;

    public C3717Lxb() {
        super("FDSNTRadioButtonGroupComponent");
    }

    public 1Jx A0w(1PS r12) {
        C3790Lyn c3790Lyn = (C3790Lyn) Fv5.A0J(r12);
        FbUserSession fbUserSession = this.A00;
        Vln vln = this.A01;
        9Ae r3 = this.A02;
        int i = c3790Lyn.A01;
        int i2 = c3790Lyn.A00;
        18m.A1C(fbUserSession, vln, r3);
        int i3 = vln.getInt(53, -1);
        if (i3 != i2) {
            UEE uee = (UEE) UwI.A07(vln, r3);
            if (uee != null) {
                uee.A00[1] = Integer.valueOf(i3);
            }
            if (r12.A01 != null) {
                r12.A0Q(new 2of(001.A1Y(i3), -2147483647), C3717Lxb.class);
            }
            if (r12.A01 != null) {
                r12.A0Q(AbstractC1602L6v.A0Y(Integer.valueOf(i3)), C3717Lxb.class);
            }
            i = i3;
        }
        List listBGS = vln.BGS(32);
        csz.A0a(listBGS);
        int size = listBGS.size();
        if (size == 0) {
            UuL.A01(r3, 001.A0Q("Need at least one radio button group item specified for this radio button group."));
            return null;
        }
        ArrayList arrayListA0z = 001.A0z();
        int iA05 = 0;
        while (iA05 < size) {
            Vln vln2 = (Vln) listBGS.get(iA05);
            String string = vln2.getString(42);
            String string2 = vln2.getString(35);
            boolean z = vln2.getBoolean(36, false);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C4309MKg c4309MKg = new C4309MKg();
            c4309MKg.A01 = string;
            c4309MKg.A00 = string2;
            c4309MKg.A02 = z;
            iA05 = 7Bs.A05(c4309MKg, arrayListA0z, iA05);
        }
        5nA r0 = r12.A0B(C3717Lxb.class, "FDSNTRadioButtonGroupComponent", -679093025);
        C2842LjS c2842LjS = new C2842LjS();
        c2842LjS.A01 = fbUserSession;
        c2842LjS.A03 = arrayListA0z;
        c2842LjS.A00 = i;
        c2842LjS.A02 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2842LjS;
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3790Lyn();
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public Object A11(5nA r12, Object obj) {
        int i = r12.A01;
        if (i == -1048037474) {
            7Bs.A1G(r12, obj);
            return null;
        }
        if (i == -679093025) {
            1K1 r0 = r12.A00;
            C3717Lxb c3717Lxb = r0.A01;
            1PS r3 = r0.A00;
            int iIntValue = ((MXZ) obj).A01.intValue();
            C3717Lxb c3717Lxb2 = c3717Lxb;
            C3790Lyn c3790Lyn = (C3790Lyn) r3.A0G(Fv5.A0J(r3));
            Vln vln = c3717Lxb2.A01;
            9Ae r7 = c3717Lxb2.A02;
            int i2 = c3790Lyn.A01;
            csz.A0q(vln, 2);
            csz.A0g(r7);
            List listBGS = vln.BGS(32);
            csz.A0a(listBGS);
            Vln vlnCIu = ((Vln) listBGS.get(iIntValue)).CIu(40);
            UEE ueeA0O = AbstractC1604L6x.A0O(vln, r7);
            Integer numValueOf = Integer.valueOf(iIntValue);
            ueeA0O.A00[1] = numValueOf;
            if (i2 < 0 || i2 >= listBGS.size()) {
                0sS.A0L("FDSNTRadioButtonGroupComponentSpec", "Old stateSelectedIndex (%d) is out of bounds for current radio button group (%d items). Is that expected?", new Object[]{Integer.valueOf(i2), 7Bs.A0i(listBGS)});
            } else {
                Vln vlnCIu2 = ((Vln) listBGS.get(i2)).CIu(38);
                if (vlnCIu2 != null) {
                    Ssq.A03(vlnCIu2, r7).A05();
                }
            }
            if (vlnCIu != null) {
                Ssq.A03(vlnCIu, r7).A05();
            }
            if (r3.A01 != null) {
                r3.A0S(Fv6.A0I(numValueOf, 0), C3717Lxb.class, "updateState:FDSNTRadioButtonGroupComponent.updateStateSelectedIndex");
            }
        }
        return null;
    }

    public void A14(1PS r4, 2vS r5) {
        C3790Lyn c3790Lyn = (C3790Lyn) r5;
        Vln vln = this.A01;
        9Ae r0 = this.A02;
        csz.A0g(vln);
        csz.A0h(r0);
        Object objValueOf = AbstractC1604L6x.A0O(vln, r0).A00[1];
        if (objValueOf == null) {
            objValueOf = Integer.valueOf(vln.getInt(53, -1));
        }
        Number number = (Number) objValueOf;
        c3790Lyn.A01 = number.intValue();
        c3790Lyn.A00 = number.intValue();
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
