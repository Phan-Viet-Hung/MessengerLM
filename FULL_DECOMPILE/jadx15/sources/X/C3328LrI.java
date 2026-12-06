package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LrI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3328LrI extends 1NX {
    public static final long A04 = Fv6.A05(2QH.A07);
    public FbUserSession A00;
    public MigColorScheme A01;
    public C4623MWx A02;
    public boolean A03;

    public 1Jx render(2Gk r42) {
        1Nm r0;
        csz.A0q(r42, 0);
        r42.A09(-1580999453, 0);
        try {
            2Vu r5 = L75.A01(r42, 146);
            20X r4 = 1Rt.A02;
            1Rt r30 = Fv5.A0X(r4, this.A01);
            ArrayList arrayListA0z = 001.A0z();
            long j = A04;
            1Rt r19 = 2QL.A0Q(2H1.A0y(r4, (1S9) null, (1S9) null, (1S9) null, (1S9) null, 1S9.A06(j), (1S9) null, (1S9) null, 1S9.A06(j), (1S9) null), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            1zx r13 = (1zx) 195.A02(98841);
            1PS r9 = r42.A0D;
            4nN r10 = 8zx.A04(r9);
            MigColorScheme migColorScheme = this.A01;
            r10.A27(migColorScheme);
            Fv3.A1N(r10);
            r10.A24(48.0f);
            1i2 r1 = 1i2.A02;
            r10.A25(r13.A04(r1.iconName));
            r10.A26(migColorScheme.ChD());
            r10.A0x(r1.contentDescriptionResId);
            r10.A01.A0B = true;
            r10.A0R(0.0f);
            r10.A1I(new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r5, this, 127)));
            arrayListA0z2.add(r10.A23());
            arrayListA0z.add(new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            2JS r22 = 2JS.A04;
            1Rt r17 = 2QL.A0Q(Fv6.A0V(r4, j), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            ArrayList arrayListA0z3 = 001.A0z();
            if (4HX.A1X(r5)) {
                C2595LfS c2595LfSA04 = C3770LyT.A04(r9);
                c2595LfSA04.A0g(50.0f);
                String strA0I = 2ZT.A0I(r42, 2132033269);
                C3770LyT c3770LyT = c2595LfSA04.A01;
                c3770LyT.A0Q = strA0I;
                c3770LyT.A0E = 16;
                c3770LyT.A0A = 1;
                c3770LyT.A07 = 268435456;
                c2595LfSA04.A1n("search_bar_tag");
                MigColorScheme migColorScheme2 = this.A01;
                c2595LfSA04.A0v(migColorScheme2.DCs());
                int iChL = migColorScheme2.ChL();
                C3770LyT c3770LyT2 = c2595LfSA04.A01;
                c3770LyT2.A0D = iChL;
                c3770LyT2.A0U = true;
                c3770LyT2.A0V = true;
                c2595LfSA04.A01.A0M = new 2LP((1PS) null, (Function0) null, L8W.A03(this, 126));
                C2595LfS.A02(c2595LfSA04);
                c2595LfSA04.A0B();
                r0 = c2595LfSA04.A01;
                csz.A0a(r0);
            } else {
                FbUserSession fbUserSession = this.A00;
                String strA0I2 = 2ZT.A0I(r42, 2132033271);
                L92 l92 = new L92(r9, new L91());
                l92.A24(fbUserSession);
                l92.A27(this.A01);
                l92.A01.A06 = strA0I2;
                l92.A1m(strA0I2);
                l92.A26(20V.A08);
                l92.A25(2QF.A0B);
                l92.A1t(true);
                r0 = l92.A22();
            }
            arrayListA0z3.add(r0);
            ArrayList arrayListA10 = Fv5.A10(new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r22, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), arrayListA0z);
            if (!4HX.A1X(r5)) {
                1zx r2 = (1zx) 195.A02(98841);
                int i = 4zs.A00;
                55h r11 = new 55h(2ZT.A0I(r42, 2132033269));
                r11.A00 = r2.A04(1i4.A4R);
                r11.A0B = true;
                MigColorScheme migColorScheme3 = this.A01;
                r11.A00(migColorScheme3);
                r11.A06 = new C5792Mvc(r5, 10);
                arrayListA10.add(new 4sW(r11).A03(r9, migColorScheme3.ChD(), 48));
            }
            ArrayList arrayListA11 = Fv5.A10(new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r22, (2JR) null, (5tT) null, (String) null, arrayListA10, false), arrayListA0z);
            int i2 = 4zs.A00;
            JuE juEA0j = Fv8.A0j(r42, 2132033270);
            juEA0j.A06 = this.A03;
            MigColorScheme migColorScheme4 = this.A01;
            juEA0j.A01(migColorScheme4);
            juEA0j.A02 = new C5792Mvc(this, 9);
            arrayListA11.add(juEA0j.A00().A03(r9, migColorScheme4.ChD(), 48));
            arrayListA0z.add(new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r22, (2JR) null, (5tT) null, (String) null, arrayListA11, false));
            return new 2JV(r30, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r42.A07();
            throw th;
        }
    }
}
