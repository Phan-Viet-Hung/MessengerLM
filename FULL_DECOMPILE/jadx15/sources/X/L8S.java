package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.HashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8S extends 1NX {
    public final double A00;
    public final double A01;
    public final int A02;
    public final FbUserSession A03;
    public final Nmk A04;
    public final NTN A05;
    public final MigColorScheme A06;
    public final HashMap A07;
    public final int A08;

    public L8S(FbUserSession fbUserSession, Nmk nmk, NTN ntn, MigColorScheme migColorScheme, HashMap map, double d, double d2) {
        csz.A0n(migColorScheme);
        csz.A0k(ntn);
        csz.A0l(fbUserSession);
        this.A06 = migColorScheme;
        this.A04 = nmk;
        this.A01 = d;
        this.A00 = d2;
        this.A02 = 8;
        this.A08 = 1;
        this.A05 = ntn;
        this.A03 = fbUserSession;
        this.A07 = map;
    }

    private final C3722Lxh A03(1PS r9) {
        C3722Lxh c3722Lxh = new C3722Lxh();
        C2594LfR c2594LfR = new C2594LfR(c3722Lxh, r9, 0);
        c2594LfR.A00.A01 = C2594LfR.A02(c2594LfR, c3722Lxh, r9).A00();
        c2594LfR.A0M();
        MigColorScheme migColorScheme = this.A06;
        int i = this.A08;
        double d = this.A01;
        double d2 = this.A00;
        csz.A0n(migColorScheme);
        C2848LjY c2848LjY = new C2848LjY();
        c2848LjY.A03 = migColorScheme;
        c2848LjY.A02 = i;
        c2848LjY.A01 = d;
        c2848LjY.A00 = d2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2594LfR.A00.A00 = c2848LjY.makeShallowCopy();
        c2594LfR.A0B();
        C3722Lxh c3722Lxh2 = c2594LfR.A00;
        csz.A0a(c3722Lxh2);
        return c3722Lxh2;
    }

    public 1Jx render(2Gk r8) {
        1Jx r3;
        csz.A0q(r8, 0);
        Nmk nmk = this.A04;
        switch (nmk.A01.ordinal()) {
            case 0:
                Lf2 lf2A04 = C3766LyP.A04(r8.A0D);
                FbUserSession fbUserSession = this.A03;
                C3766LyP c3766LyP = lf2A04.A01;
                c3766LyP.A04 = fbUserSession;
                BitSet bitSet = lf2A04.A02;
                bitSet.set(0);
                c3766LyP.A05 = nmk;
                bitSet.set(3);
                c3766LyP.A07 = this.A06;
                bitSet.set(2);
                c3766LyP.A01 = this.A01;
                bitSet.set(6);
                c3766LyP.A00 = this.A00;
                bitSet.set(4);
                c3766LyP.A03 = 0;
                bitSet.set(5);
                c3766LyP.A02 = this.A02;
                bitSet.set(1);
                c3766LyP.A08 = true;
                c3766LyP.A06 = this.A05;
                3DF.A05(bitSet, lf2A04.A03, 7);
                lf2A04.A0B();
                r3 = lf2A04.A01;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                return A03(r8.A0D);
            default:
                L8P l8p = new L8P(r8.A0D, new L8O());
                r3 = l8p.A01;
                r3.A06 = nmk;
                BitSet bitSet2 = l8p.A02;
                bitSet2.set(4);
                r3.A08 = this.A06;
                bitSet2.set(3);
                r3.A01 = this.A01;
                bitSet2.set(7);
                r3.A00 = this.A00;
                bitSet2.set(5);
                r3.A03 = 0;
                bitSet2.set(6);
                r3.A02 = this.A02;
                bitSet2.set(2);
                r3.A07 = this.A05;
                r3.A05 = null;
                r3.A04 = this.A03;
                bitSet2.set(0);
                r3.A09 = this.A07;
                bitSet2.set(1);
                r3.A0A = true;
                ANS.A1C(l8p, bitSet2, l8p.A03, 8);
                break;
        }
        csz.A0a(r3);
        return r3;
    }
}
