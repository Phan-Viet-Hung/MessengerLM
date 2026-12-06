package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LjY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2848LjY extends 1NX {
    public double A00;
    public double A01;
    public int A02;
    public MigColorScheme A03;

    public 1Jx render(2Gk r13) {
        20X r8 = Fv3.A0S(r13, 0);
        ArrayList arrayListA0z = 001.A0z();
        for (int i = 0; i < this.A02; i = 1) {
            Fzm fzmA04 = Fzl.A04(r13.A0D);
            MigColorScheme migColorScheme = this.A03;
            1Rt r0 = 2QL.A04(20Y.A0G(r8, migColorScheme.ChO()));
            double d = this.A01;
            1Rt r1 = Fv5.A0P(r0, d);
            double d2 = this.A00;
            fzmA04.A29(Fv8.A0a(2H1.A09(r1, Double.doubleToRawLongBits(d2)), false));
            fzmA04.A25(1.0f);
            fzmA04.A00.A00 = migColorScheme.DCs();
            fzmA04.A26(12.0f);
            fzmA04.A24();
            fzmA04.A27(migColorScheme.DCs());
            fzmA04.A1Y(2J8.A02, 0.0f);
            fzmA04.A0f((float) d);
            fzmA04.A0S((float) d2);
            arrayListA0z.add(fzmA04.A23());
        }
        return 7Bs.A0L(r8, arrayListA0z, false);
    }
}
