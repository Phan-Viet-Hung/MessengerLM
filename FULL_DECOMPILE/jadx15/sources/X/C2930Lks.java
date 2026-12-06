package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lks, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2930Lks extends 1NX {
    public int A00;
    public NTD A01;
    public MigColorScheme A02;
    public String A03;
    public boolean A04;

    public 1Jx render(2Gk r29) {
        csz.A0q(r29, 0);
        2JS r22 = 2JS.A04;
        20X r10 = 1Rt.A02;
        MigColorScheme migColorScheme = this.A02;
        1Rt r1 = Fv5.A0X(r10, migColorScheme);
        long jA0c = 2J6.A0c(56.0f);
        1Rt r17 = 2H1.A09(r1, jA0c);
        ArrayList arrayListA0z = 001.A0z();
        C1617L7k c1617L7kA04 = C1617L7k.A04(this, 1);
        GHD ghd = new GHD();
        ghd.A00 = migColorScheme;
        ghd.A01 = c1617L7kA04;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(ghd);
        1i4 r14 = 1i4.A4R;
        1zw r6 = 1zw.A07;
        2HT r5 = 2HT.A0K;
        2QH r15 = 2QH.A05;
        arrayListA0z.add(Fv6.A0k(r14, r6, 2Jv.A03(2QL.A0Q(2H1.A0M(r10, 1S9.A08(r15)), (1S9) null, (Float) null, ANR.A0i(), (Float) null)), r5, migColorScheme));
        NTD ntd = this.A01;
        String str = this.A03;
        int i = this.A00;
        1Rt r3 = 20Y.A0S(20Y.A0R(2H1.A0O(2QL.A0Q(2H1.A09(r10, jA0c), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 1S9.A08(2QH.A03)), Nc0.A00(545)), "omnipicker_search_edittext");
        C3657Lwd c3657Lwd = new C3657Lwd();
        c3657Lwd.A02 = ntd;
        c3657Lwd.A04 = str;
        c3657Lwd.A03 = migColorScheme;
        c3657Lwd.A00 = i;
        c3657Lwd.A01 = r3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3657Lwd);
        if (this.A04) {
            Fv7.A18(((1zx) 195.A02(98841)).A0C(1i4.A2I, r6, migColorScheme.ChD()), Fv4.A0V(C6616NOn.A00(2H1.A0M(2H1.A0W(20Y.A02(2ZT.A0E(r29, 2130971588), r10), 1S9.A08(r15)), 1S9.A08(r15)), r29, this, 88), r29, 2132033541), arrayListA0z, true);
        }
        2JV r4 = new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r22, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        1PS r2 = r29.A0D;
        csz.A0q(r2, 0);
        2pS r7 = new 2pS(r2, (String) null, 0);
        r7.A27(r4);
        4I5.A01(r7, 4);
        r7.A25("shadow_container");
        return r7.A22();
    }
}
