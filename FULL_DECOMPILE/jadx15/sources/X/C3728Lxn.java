package X;

import android.content.res.ColorStateList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.Lxn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated
public final class C3728Lxn extends 1Nm {
    public static final int[][] A03 = AbstractC1604L6x.A1b();
    public 5nA A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A02;

    public C3728Lxn() {
        super("FigSwitchComponent");
    }

    public 1Jx A0w(1PS r10) {
        boolean z = this.A01;
        boolean z2 = this.A02;
        csz.A0n(r10);
        int[][] iArr = A03;
        ColorStateList colorStateListA0L = AbstractC1602L6v.A0L(iArr, Fv5.A01(1js.A02, r10), Fv5.A01(1js.A0l, r10));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(Fv5.A01(1js.A0f, r10));
        csz.A0a(colorStateListValueOf);
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(Fv5.A01(1js.A0B, r10));
        csz.A0a(colorStateListValueOf2);
        ColorStateList colorStateListA0L2 = AbstractC1602L6v.A0L(iArr, Fv5.A01(1js.A01, r10), Fv5.A01(1js.A09, r10));
        C3720Lxf c3720Lxf = new C3720Lxf();
        C2555Lee c2555Lee = new C2555Lee(c3720Lxf, r10, 0);
        c2555Lee.A00 = c3720Lxf;
        c2555Lee.A01 = r10;
        if (z2) {
            colorStateListValueOf = colorStateListA0L2;
        }
        c3720Lxf.A00 = colorStateListValueOf;
        if (!z2) {
            colorStateListA0L = colorStateListValueOf2;
        }
        c3720Lxf.A01 = colorStateListA0L;
        c3720Lxf.A05 = z;
        c3720Lxf.A06 = z2;
        C3728Lxn c3728Lxn = r10.A01;
        c3720Lxf.A04 = c3728Lxn == null ? null : c3728Lxn.A00;
        c2555Lee.A0B();
        C3720Lxf c3720Lxf2 = c2555Lee.A00;
        csz.A0a(c3720Lxf2);
        return c3720Lxf2;
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A01), Boolean.valueOf(this.A02)};
    }
}
