package X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LxU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3710LxU extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A01;

    public C3710LxU() {
        super("NTSwitchComponent");
    }

    public 1Jx A0w(1PS r13) {
        C3796Lyt c3796Lyt = (C3796Lyt) Fv5.A0J(r13);
        Vln vln = this.A00;
        9Ae r10 = this.A01;
        boolean z = c3796Lyt.A01;
        Vln vln2 = c3796Lyt.A00;
        Vln vlnCIu = vln.CIu(56);
        Vln vlnCIu2 = vln.CIu(58);
        Context context = r10.A00;
        1js r0 = 1js.A08;
        1k9 r4 = 1k7.A02;
        int iBI7 = vln.BI7(r10, 67, 73, r4.A04(context, r0));
        Uut uutA03 = vlnCIu != null ? Ssq.A03(vlnCIu, r10) : null;
        Uut uutA04 = vlnCIu2 != null ? Ssq.A03(vlnCIu2, r10) : null;
        boolean z2 = vln.getBoolean(57, false);
        if (vln2.getBoolean(57, false) != z2) {
            UEE uee = (UEE) UwI.A07(vln, r10);
            if (uee != null) {
                uee.A00[1] = Boolean.valueOf(z2);
            }
            if (r13.A01 != null) {
                r13.A0Q(new 2of(new Object[]{vln}, -2147483647), C3710LxU.class);
            }
            if (r13.A01 != null) {
                r13.A0Q(AbstractC1602L6v.A0Y(Boolean.valueOf(z2)), C3710LxU.class);
            }
            z = z2;
        }
        C3720Lxf c3720Lxf = new C3720Lxf();
        C2555Lee c2555Lee = new C2555Lee(c3720Lxf, r13, 0);
        c2555Lee.A00 = c3720Lxf;
        c2555Lee.A01 = r13;
        c3720Lxf.A05 = z;
        c2555Lee.A1p(Integer.toString(vln.BH7()));
        c2555Lee.A00.A04 = r13.A0C(C3710LxU.class, "NTSwitchComponent", new Object[]{uutA04, uutA03}, -1554445437);
        c2555Lee.A0I();
        c2555Lee.A1f(2J8.A06, 1);
        c2555Lee.A1f(2J8.A07, 1);
        if (iBI7 != 0) {
            Context context2 = r13.A0B;
            c2555Lee.A00.A00 = MSQ.A00(iBI7, r4.A04(context2, 1js.A09));
            c2555Lee.A00.A01 = MSQ.A00(0Bg.A00(iBI7, 0.3f), r4.A04(context2, 1js.A0l));
        }
        c2555Lee.A0B();
        return c2555Lee.A00;
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3796Lyt();
    }

    public Object A11(5nA r11, Object obj) {
        int i = r11.A01;
        if (i == -1554445437) {
            1K1 r0 = r11.A00;
            C3710LxU c3710LxU = r0.A01;
            1PS r8 = r0.A00;
            boolean z = ((MXN) obj).A01;
            Object[] objArr = r11.A03;
            Uut uut = (Uut) objArr[0];
            Uut uut2 = (Uut) objArr[1];
            C3710LxU c3710LxU2 = c3710LxU;
            Vln vln = c3710LxU2.A00;
            9Ae r2 = c3710LxU2.A01;
            UEE ueeA0O = AbstractC1604L6x.A0O(vln, r2);
            Boolean boolValueOf = Boolean.valueOf(z);
            ueeA0O.A00[1] = boolValueOf;
            if (r8.A01 != null) {
                r8.A0Q(AbstractC1602L6v.A0Y(boolValueOf), C3710LxU.class);
            }
            Sui sui = UwI.A01(r2).A02;
            sui.A07(r2, new RunnableC6328NBd(sui, vln, r2, z));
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
            7Bs.A1G(r11, obj);
        }
        return null;
    }

    public void A14(1PS r6, 2vS r7) {
        C3796Lyt c3796Lyt = (C3796Lyt) r7;
        Vln vln = this.A00;
        9Ae r3 = this.A01;
        Boolean boolValueOf = Boolean.valueOf(vln.getBoolean(57, false));
        AbstractC1604L6x.A0O(vln, r3).A00[1] = boolValueOf;
        c3796Lyt.A01 = boolValueOf.booleanValue();
        c3796Lyt.A00 = vln;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
