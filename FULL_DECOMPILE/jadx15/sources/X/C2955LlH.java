package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.meta.arenafoa.market.models.ArenaMarketOutcome;
import com.meta.arenafoa.takes.model.ArenaTake;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LlH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2955LlH extends 1NX {
    public int A00;
    public long A01;
    public ML8 A02;
    public ArenaMarketOutcome A03;
    public ArenaTake A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r57) throws 0Up {
        String strA0I;
        int i;
        csz.A0q(r57, 0);
        ArenaTake arenaTake = this.A04;
        long j = arenaTake.A04;
        long j2 = 0;
        if (j > 0) {
            long j3 = this.A01 - j;
            if (j3 >= 0) {
                j2 = j3;
            }
        }
        Mm1 mm1 = Mm1.A00;
        String strA01 = Mm1.A01(Fv7.A08(r57), j2);
        EnumC4138MDh enumC4138MDh = arenaTake.A0B;
        if (enumC4138MDh != null) {
            AbstractC4508MSj abstractC4508MSj = AbstractC4508MSj.$redex_init_class;
            int iOrdinal = enumC4138MDh.ordinal();
            if (iOrdinal == 0) {
                i = 2132019191;
            } else if (iOrdinal == 1) {
                i = 2132019192;
            } else if (iOrdinal == 2) {
                i = 2132019193;
            } else if (iOrdinal == 3) {
                i = 2132019195;
            } else {
                if (iOrdinal != 4) {
                    throw 18k.A1A();
                }
                i = 2132019194;
            }
            strA0I = 2ZT.A0I(r57, i);
        } else {
            strA0I = null;
        }
        1S9 r25 = Fv5.A0u();
        20X r13 = 1Rt.A02;
        1Rt r24 = 2H1.A0R(r13, Fv5.A0o());
        ArrayList arrayListA0z = 001.A0z();
        ML8 ml8 = this.A02;
        Float fA0i = ANR.A0i();
        1Rt r9 = 2Jv.A03(2QL.A0Q(r13, (1S9) null, (Float) null, fA0i, (Float) null));
        FbUserSession fbUserSession = ml8.A02;
        MigColorScheme migColorScheme = ml8.A03;
        csz.A0q(fbUserSession, 0);
        csz.A0q(migColorScheme, 1);
        C2852Ljc c2852Ljc = new C2852Ljc();
        c2852Ljc.A00 = fbUserSession;
        c2852Ljc.A02 = migColorScheme;
        c2852Ljc.A03 = arenaTake;
        c2852Ljc.A01 = r9;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Float fA0a = AbstractC1604L6x.A0a(c2852Ljc, arrayListA0z);
        1Rt r37 = 2QL.A0Q(r13, Fv8.A0o(), fA0a, fA0a, (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        2JS r18 = 2JS.A04;
        1S9 r14 = Fv6.A0u(3);
        ArrayList arrayListA0z3 = 001.A0z();
        String str = arenaTake.A0O;
        Integer num = 0Rv.A1G;
        MCS mcs = MCS.TEXT_PRIMARY;
        arrayListA0z3.add(AbstractC5293Mln.A02(null, 2QL.A0Q(r13, (1S9) null, (Float) null, fA0a, (Float) null), null, mcs, str, num, 1, false));
        Integer num2 = 0Rv.A15;
        MCS mcs2 = MCS.TEXT_SECONDARY;
        arrayListA0z3.add(AbstractC5293Mln.A02(null, 2QL.A0Q(r13, (1S9) null, (Float) null, fA0i, (Float) null), null, mcs2, strA01, num2, Integer.MAX_VALUE, false));
        arrayListA0z3.add(new 2IP(2QL.A0Q(r13, (1S9) null, fA0a, (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        if (strA0I != null) {
            arrayListA0z3.add(AbstractC5293Mln.A02(null, 2QL.A0Q(r13, (1S9) null, (Float) null, fA0i, (Float) null), null, mcs2, strA0I, num2, 1, false));
        }
        arrayListA0z2.add(new 2JV(r13, r14, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z2.add(AbstractC5293Mln.A02(null, 2H1.A0a(r13, Fv6.A0u(4), Fv5.A0t()), null, mcs, arenaTake.A0Q, 0Rv.A01, Integer.MAX_VALUE, false));
        ArenaMarketOutcome arenaMarketOutcome = this.A03;
        int i2 = this.A00;
        C2790Lic c2790Lic = new C2790Lic();
        c2790Lic.A02 = arenaTake;
        c2790Lic.A01 = arenaMarketOutcome;
        c2790Lic.A00 = i2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z2.add(c2790Lic);
        arrayListA0z.add(new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r24, r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
