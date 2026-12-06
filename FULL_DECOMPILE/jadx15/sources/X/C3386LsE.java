package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LsE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3386LsE extends 1NX {
    public FbUserSession A00;
    public NSJ A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public boolean A05;
    public static final int A07 = 2RK.A06.textSizeSp;
    public static final int A06 = 2QH.A06.A00();

    public 1Jx render(2Gk r15) {
        csz.A0q(r15, 0);
        r15.A09(1990964660, 0);
        try {
            C1617L7k c1617L7kA04 = C1617L7k.A04(this, 73);
            Object[] objArr = 1OA.A00;
            2Vu r4 = ANR.A0U(r15, c1617L7kA04, objArr);
            r15.A09(1990964661, 0);
            2Vu r2 = ANR.A0U(r15, C1617L7k.A04(this, 72), objArr);
            1PS r1 = r15.A0D;
            C3764LyN c3764LyN = new C3764LyN();
            C2596LfT c2596LfT = new C2596LfT(c3764LyN, r1, 0);
            c2596LfT.A01 = c3764LyN;
            c2596LfT.A00 = r1;
            c2596LfT.A0p(A06);
            c2596LfT.A0q(ANR.A01(2QH.A07));
            c2596LfT.A01.A0U = (CharSequence) r4.getValue();
            MigColorScheme migColorScheme = this.A02;
            int iChL = migColorScheme.ChL();
            C3764LyN c3764LyN2 = c2596LfT.A01;
            c3764LyN2.A0F = iChL;
            c3764LyN2.A0T = this.A03;
            c3764LyN2.A08 = 16385;
            c3764LyN2.A0G = ((3DF) c2596LfT).A03.A04(A07);
            c2596LfT.A01.A06 = migColorScheme.Cyd();
            c2596LfT.A0v(0);
            int iA04 = Fv7.A04(r2);
            C3764LyN c3764LyN3 = c2596LfT.A01;
            c3764LyN3.A0D = iA04;
            c3764LyN3.A0V = 0Rv.A0N;
            c2596LfT.A0U(120.0f);
            c2596LfT.A1J(this.A01 instanceof Pfg ? ANR.A0T(new Ncy(this, 0)) : null);
            c2596LfT.A01.A0P = new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r4, this, 107));
            2LP r0 = new 2LP((1PS) null, (Function0) null, L8W.A03(r2, 76));
            C3764LyN c3764LyN4 = c2596LfT.A01;
            c3764LyN4.A0O = r0;
            if (this.A05) {
                c3764LyN4.A0Z = true;
            }
            1Rt r5 = 2QR.A04(1Rt.A02, new NcQ(r15, this, 119));
            ArrayList arrayListA0z = 001.A0z();
            C2596LfT.A02(c2596LfT);
            c2596LfT.A0B();
            C3764LyN c3764LyN5 = c2596LfT.A01;
            if (c3764LyN5 != null) {
                arrayListA0z.add(c3764LyN5);
            }
            return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r15.A07();
            throw th;
        }
    }
}
