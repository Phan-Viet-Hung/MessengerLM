package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LsZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3407LsZ extends 1NX {
    public static final CallerContext A07 = CallerContext.A0A("InstantAvatarNuxComponent");
    public FbUserSession A00;
    public Integer A01;
    public Integer A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;

    public 1Jx render(2Gk r17) {
        csz.A0q(r17, 0);
        r17.A09(1346993307, 0);
        try {
            2Vu r4 = L7B.A02(r17, 133);
            19I r8 = 19H.A00(4);
            1PS r3 = r17.A0D;
            LGI lgiA0B = AbstractC5347Mmr.A0B(r3);
            lgiA0B.A0a(2ZT.A0I(r17, 2132026599));
            lgiA0B.A07 = new 2LP((1PS) null, (Function0) null, C6611NOi.A03(this, 168));
            lgiA0B.A0B = 4HX.A1X(r4);
            lgiA0B.A0Q("actionTryIt");
            lgiA0B.A05 = MEC.A02;
            LGI lgiA0B2 = AbstractC5347Mmr.A0B(r3);
            lgiA0B2.A0a(2ZT.A0I(r17, 2132026594));
            lgiA0B2.A07 = new 2LP((1PS) null, (Function0) null, C6611NOi.A03(this, 169));
            lgiA0B2.A0Q("actionNotMine");
            lgiA0B2.A05 = MEC.A06;
            lgiA0B2.A0F();
            C6606NOd c6606NOd = new C6606NOd(12, r4, lgiA0B, this, lgiA0B2, r8);
            long jA07 = ANS.A07();
            return AbstractC5327MmX.A04(r17, 1Rt.A02, c6606NOd, jA07, jA07);
        } catch (Throwable th) {
            r17.A07();
            throw th;
        }
    }
}
