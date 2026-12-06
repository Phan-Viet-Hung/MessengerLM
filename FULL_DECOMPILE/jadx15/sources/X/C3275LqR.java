package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LqR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3275LqR extends 1NX {
    public final 1Rt A00;
    public final 2QF A01;
    public final MigColorScheme A02;

    public C3275LqR(1Rt r1, 2QF r2, MigColorScheme migColorScheme) {
        csz.A0n(migColorScheme);
        this.A02 = migColorScheme;
        this.A01 = r2;
        this.A00 = r1;
    }

    public 1Jx render(2Gk r46) {
        2JS r39 = Fv3.A0r(r46, 0);
        2JR r40 = 2JR.A03;
        1Rt r34 = Fv4.A0V(2Jv.A02(this.A00), r46, 2132030982);
        ArrayList arrayListA0z = 001.A0z();
        20X r4 = 1Rt.A02;
        arrayListA0z.add(2ZU.A01(2ZT.A0F(r46, 2132542546), Fv7.A0X(2Jv.A03(r4), 14.0d)));
        String strA0I = 2ZT.A0I(r46, 2132030981);
        20V r14 = 20V.A0A;
        MigColorScheme migColorScheme = this.A02;
        2QF r12 = this.A01;
        1Rt r9 = 2Jv.A03(2H1.A0I(r4, Fv5.A0s()));
        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r9, (2Qs) null, 2QN.A04, r12, (5Dq) null, r14, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        return new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r39, r40, (5tT) null, (String) null, arrayListA0z, false);
    }
}
