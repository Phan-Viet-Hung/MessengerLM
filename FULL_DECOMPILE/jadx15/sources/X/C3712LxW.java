package X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LxW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3712LxW extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A01;

    public C3712LxW() {
        super("NTCheckboxInputComponent");
    }

    public 1Jx A0w(1PS r14) {
        C3795Lys c3795Lys = (C3795Lys) Fv5.A0J(r14);
        Vln vln = this.A00;
        9Ae r11 = this.A01;
        boolean z = c3795Lys.A00;
        boolean z2 = c3795Lys.A01;
        csz.A0q(vln, 1);
        csz.A0q(r11, 2);
        Uut uutA04 = Ssq.A04(vln, r11, 55);
        Uut uutA05 = Ssq.A04(vln, r11, 59);
        int iBI7 = vln.BI7(r11, 72, 76, Fv5.A01(1js.A01, r14));
        int iBI8 = vln.BI7(r11, 73, 77, Fv5.A01(1js.A29, r14));
        boolean z3 = vln.getBoolean(57, false);
        boolean z4 = vln.getBoolean(56, false);
        if (z2 != z4) {
            UEE uee = (UEE) UwI.A07(vln, r11);
            if (uee != null) {
                uee.A00[1] = Boolean.valueOf(z4);
            }
            if (r14.A01 != null) {
                r14.A0Q(AbstractC1602L6v.A0Y(Boolean.valueOf(z4)), C3712LxW.class);
            }
            if (r14.A01 != null) {
                r14.A0Q(new 2of(ANR.A1b(z4), -2147483647), C3712LxW.class);
            }
            z = z4;
        }
        C2575Ley c2575LeyA04 = C3756LyF.A04(r14);
        c2575LeyA04.A00.A04 = Boolean.valueOf(z);
        5nA r3 = z3 ? null : r14.A0C(C3712LxW.class, "NTCheckboxInputComponent", new Object[]{uutA04, uutA05}, -952092468);
        C3756LyF c3756LyF = c2575LeyA04.A00;
        c3756LyF.A03 = r3;
        c3756LyF.A00 = iBI7;
        c3756LyF.A01 = iBI8;
        3DF.A05(c2575LeyA04.A02, c2575LeyA04.A03, 1);
        c2575LeyA04.A0B();
        C3756LyF c3756LyF2 = c2575LeyA04.A00;
        csz.A0a(c3756LyF2);
        return c3756LyF2;
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3795Lys();
    }

    public Object A11(5nA r12, Object obj) {
        int i = r12.A01;
        if (i == -1048037474) {
            7Bs.A1G(r12, obj);
            return null;
        }
        if (i == -952092468) {
            1K1 r0 = r12.A00;
            C3712LxW c3712LxW = r0.A01;
            1PS r5 = r0.A00;
            boolean z = ((MXN) obj).A01;
            Object[] objArr = r12.A03;
            Uut uut = (Uut) objArr[0];
            Uut uut2 = (Uut) objArr[1];
            C3712LxW c3712LxW2 = c3712LxW;
            Vln vln = c3712LxW2.A00;
            9Ae r1 = c3712LxW2.A01;
            csz.A0n(r5);
            csz.A0q(vln, 1);
            csz.A0f(r1);
            AbstractC1604L6x.A0O(vln, r1).A00[1] = z ? vln.D9y(65, "on") : "";
            if (z) {
                if (uut != null) {
                    uut.A05();
                }
            } else if (uut2 != null) {
                uut2.A05();
            }
            if (r5.A01 != null) {
                r5.A0S(Fv6.A0I(Boolean.valueOf(z), 0), C3712LxW.class, "updateState:NTCheckboxInputComponent.updateChecked");
            }
        }
        return null;
    }

    public void A14(1PS r7, 2vS r8) {
        C3795Lys c3795Lys = (C3795Lys) r8;
        Vln vln = this.A00;
        9Ae r2 = this.A01;
        csz.A0g(vln);
        csz.A0h(r2);
        boolean z = vln.getBoolean(56, false);
        AbstractC1604L6x.A0O(vln, r2).A00[1] = z ? vln.D9y(65, "on") : "";
        c3795Lys.A00 = z;
        c3795Lys.A01 = z;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
