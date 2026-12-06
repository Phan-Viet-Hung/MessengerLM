package X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LxG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3696LxG extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A05)
    public int A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A02;

    public C3696LxG() {
        super("NTDeprecatedButtonContentComponent");
    }

    public 1Jx A0w(1PS r7) {
        String str = this.A02;
        int i = this.A01;
        int i2 = this.A00;
        5T1 r2 = AbstractC4916Mdl.A00(r7);
        ((2Ik) r2).A03 = 2JS.A04;
        ((2Ik) r2).A04 = 2JR.A03;
        2RU r0 = 1Rq.A04(r7, 0);
        r0.A2L(false);
        r0.A2K(str);
        r0.A2F(i);
        r0.A2C(i2);
        r2.A26(r0);
        return r2.A22();
    }

    public final Object[] getProps() {
        return ANR.A1a(this.A02, Integer.valueOf(this.A00), this.A01);
    }
}
