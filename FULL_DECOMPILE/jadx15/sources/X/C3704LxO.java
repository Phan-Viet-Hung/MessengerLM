package X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LxO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3704LxO extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A04)
    public int A00;

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A01;

    public C3704LxO() {
        super("NTMinTouchTargetComponent");
    }

    public 1Jx A0x(1PS r12, int i, int i2) {
        1Jx r5 = this.A01;
        int i3 = this.A00;
        1Nv r9 = new 1Nv();
        r5.measure(r12, i, i2, r9, false);
        int iMax = Math.max(0, i3 - r9.A01);
        int iMax2 = Math.max(0, i3 - r9.A00);
        2Ib r2 = Fv4.A0Y(r5, r12);
        int i4 = iMax / 2;
        r2.A1j(2J8.A06, i4);
        r2.A1j(2J8.A07, iMax - i4);
        int i5 = iMax2 / 2;
        r2.A1j(2J8.A09, i5);
        r2.A1j(2J8.A03, iMax2 - i5);
        return r2.A23();
    }

    public boolean canMeasure() {
        return true;
    }

    public final Object[] getProps() {
        return 001.A1Z(this.A01, this.A00);
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        C3704LxO c3704LxOMakeShallowCopy = super/*X.1Jx*/.makeShallowCopy();
        c3704LxOMakeShallowCopy.A01 = Fv7.A0P(c3704LxOMakeShallowCopy.A01);
        return c3704LxOMakeShallowCopy;
    }
}
