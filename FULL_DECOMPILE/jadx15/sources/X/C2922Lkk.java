package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lkk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2922Lkk extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public MigColorScheme A04;

    public 1Jx render(2Gk r31) {
        20X r9 = Fv3.A0S(r31, 0);
        ArrayList arrayListA0z = 001.A0z();
        int i = 0;
        do {
            int i2 = this.A02;
            1Rt r17 = 2H1.A0U(r9, Fv7.A0x(16 - i2));
            ArrayList arrayListA0z2 = 001.A0z();
            int i3 = this.A00;
            for (int i4 = 0; i4 < i3; i4++) {
                MigColorScheme migColorScheme = this.A04;
                1Rt r12 = 2QL.A04(20Y.A0G(r9, migColorScheme.ChO()));
                int i5 = this.A03;
                1Rt r0 = Fv5.A0P(r12, i5);
                int i6 = this.A01;
                2IP r1 = new 2IP(Fv6.A0K(r0, i6), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                Fzm fzmA04 = Fzl.A04(r31.A0D);
                fzmA04.A29(r1);
                fzmA04.A25(1.0f);
                fzmA04.A00.A00 = migColorScheme.DCs();
                AbstractC1603L6w.A1E(fzmA04, migColorScheme);
                fzmA04.A1Y(2J8.A02, i2);
                fzmA04.A0f(i5);
                fzmA04.A0S(i6);
                arrayListA0z2.add(fzmA04.A23());
            }
            arrayListA0z.add(new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            i++;
        } while (i < 3);
        return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
