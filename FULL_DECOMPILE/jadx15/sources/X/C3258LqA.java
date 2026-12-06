package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LqA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3258LqA extends 1NX {
    public static final int A02 = 2QH.A05.A00();
    public 1Jx A00;
    public MigColorScheme A01;

    public 1Jx render(2Gk r28) {
        csz.A0q(r28, 0);
        02y[] r2 = Fv9.A1b();
        20X r5 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        1Rt r17 = 2H1.A02(2H1.A0G(20Y.A02(2QY.A04(0AL.A00(r28.A0D.A0B, 18.0f), this.A01.BZv()), r5), Fv7.A0x(A02)));
        ArrayList arrayListA0z2 = 001.A0z();
        1Jx r0 = this.A00;
        if (r0 != null) {
            arrayListA0z2.add(r0);
        }
        arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return Fv3.A0Y(new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), (02y[]) null, r2);
    }
}
