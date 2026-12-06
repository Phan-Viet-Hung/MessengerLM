package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LjX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2847LjX extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Hm2 A02;
    public boolean A03;

    public 1Jx render(2Gk r31) {
        int i;
        csz.A0q(r31, 0);
        9G6 r2 = new 9G6();
        if (this.A03) {
            r2.A03(2ZT.A0I(r31, 2132022593));
            i = 2132022591;
        } else {
            r2.A03(2ZT.A0I(r31, 2132022591));
            i = 2132022593;
        }
        r2.A03(2ZT.A0I(r31, i));
        2JS r24 = 2JS.A04;
        20X r20 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableListA00 = r2.A00();
        MigColorScheme migColorScheme = this.A01;
        1Pz r4 = new 1Pz();
        Hm2 hm2 = this.A02;
        arrayListA0z.add(new AU1(fbUserSession, r4, 2H1.A02(r20), 2As.A04, (7HL) null, migColorScheme, ARd.A03, hm2, immutableListA00, 0, true, false, false, false, false, false, false));
        return new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, r24, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
