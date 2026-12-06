package X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LxX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3713LxX extends 1Nm {

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A01;

    public C3713LxX() {
        super("TTRCAwareLoadingComponent");
    }

    public 1Jx A0w(1PS r5) {
        r5.A0F();
        2Ib r3 = Fv4.A0Y(this.A00, r5);
        r3.A0I();
        r3.A1N(r5.A0B(C3713LxX.class, "TTRCAwareLoadingComponent", -1932591986));
        r3.A0K();
        return r3.A23();
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3783Lyg();
    }

    public Object A11(5nA r5, Object obj) {
        int i = r5.A01;
        if (i == -1932591986) {
            1K1 r1 = r5.A00;
            C3713LxX c3713LxX = r1.A01;
            1PS r2 = r1.A00;
            r2.A0F();
            String str = c3713LxX.A01;
            Q9Z q9z = (Q9Z) r2.A0K(9B9.class);
            if (q9z != null) {
                q9z.Fx5(str);
                return null;
            }
        } else if (i == -1048037474) {
            7Bs.A1G(r5, obj);
        }
        return null;
    }

    public void A14(1PS r3, 2vS r4) {
        String str = this.A01;
        Q9Z q9z = (Q9Z) r3.A0K(9B9.class);
        if (q9z != null) {
            q9z.A9v(str);
        }
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        C3713LxX c3713LxXMakeShallowCopy = super/*X.1Jx*/.makeShallowCopy();
        c3713LxXMakeShallowCopy.A00 = Fv7.A0P(c3713LxXMakeShallowCopy.A00);
        return c3713LxXMakeShallowCopy;
    }
}
