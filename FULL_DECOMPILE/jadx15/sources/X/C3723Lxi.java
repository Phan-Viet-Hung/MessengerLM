package X;

import android.content.Context;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.Lxi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3723Lxi extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A00;
    public 5nA A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A02;

    public C3723Lxi() {
        super("MigSwitch");
        this.A00 = 0;
    }

    public static C2559Lei A04(1PS r3) {
        C3723Lxi c3723Lxi = new C3723Lxi();
        C2559Lei c2559Lei = new C2559Lei(c3723Lxi, r3, 0);
        c2559Lei.A01 = c3723Lxi;
        c2559Lei.A00 = r3;
        return c2559Lei;
    }

    public 1Jx A0w(1PS r8) {
        Context context;
        boolean z = this.A02;
        int iA01 = this.A00;
        csz.A0q(r8, 0);
        if (iA01 == 0 && (iA01 = 0Bf.A01((context = r8.A0B), 2130969107, 0)) == 0) {
            iA01 = MaterialYouTheme.getColor(context, 2132345398);
        }
        C3720Lxf c3720Lxf = new C3720Lxf();
        C2555Lee c2555Lee = new C2555Lee(c3720Lxf, r8, 0);
        c2555Lee.A00 = c3720Lxf;
        c2555Lee.A01 = r8;
        c3720Lxf.A05 = z;
        C3723Lxi c3723Lxi = r8.A01;
        c3720Lxf.A04 = c3723Lxi == null ? null : c3723Lxi.A01;
        Context context2 = ((3DF) c2555Lee).A03.A00;
        c3720Lxf.A02 = context2.getDrawable(2132478547);
        c2555Lee.A00.A03 = context2.getDrawable(2132478548);
        Context context3 = r8.A0B;
        c2555Lee.A00.A00 = MSQ.A00(iA01, MaterialYouTheme.getColor(context3, 2132345415));
        c2555Lee.A00.A01 = MSQ.A00(0Bg.A00(iA01, 0.3f), MaterialYouTheme.getColor(context3, 2132344879));
        c2555Lee.A0p(1.0f);
        c2555Lee.A0B();
        C3720Lxf c3720Lxf2 = c2555Lee.A00;
        csz.A0a(c3720Lxf2);
        return c3720Lxf2;
    }

    public final Object[] getProps() {
        return 001.A1Z(Boolean.valueOf(this.A02), this.A00);
    }
}
