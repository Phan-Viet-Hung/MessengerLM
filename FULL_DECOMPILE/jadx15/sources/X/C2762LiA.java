package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LiA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2762LiA extends 1NX {
    public int A00;
    public 1Jx A01;
    public MigColorScheme A02;

    public 1Jx render(2Gk r16) {
        csz.A0q(r16, 0);
        r16.A09(-293429804, 0);
        try {
            AU3 au3 = (AU3) 2Gp.A00(r16, new Fvc(76), new Object[0]);
            r16.A07();
            1Rt r5 = Fv6.A0S(20Y.A0L(Fv4.A0U(2QL.A0Q(1Rt.A02, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 1gz.A0H, this.A02), au3), Fv3.A03(this.A00 / Fv8.A00(r16)));
            ArrayList arrayListA0z = 001.A0z();
            1Jx r0 = this.A01;
            if (r0 != null) {
                arrayListA0z.add(r0);
            }
            return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r16.A07();
            throw th;
        }
    }
}
