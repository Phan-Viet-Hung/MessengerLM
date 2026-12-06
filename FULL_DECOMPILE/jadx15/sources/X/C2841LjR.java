package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LjR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2841LjR extends 1NX {
    public FbUserSession A00;
    public UX7 A01;
    public 1Rt A02;
    public boolean A03;

    public 1Jx render(2Gk r32) {
        csz.A0q(r32, 0);
        r32.A09(-1491876619, 0);
        try {
            C6557NMf c6557NMfA02 = C6557NMf.A02(this, 68);
            Object[] objArr = 1OA.A00;
            2Vu r9 = ANR.A0U(r32, c6557NMfA02, objArr);
            r32.A09(-1491876618, 0);
            2Vu r7 = ANR.A0U(r32, C6557NMf.A02(this, 69), objArr);
            02y[] r5 = Fv9.A1b();
            1Rt r2 = this.A02;
            20X r10 = 1Rt.A02;
            1PS r1 = r32.A0D;
            1Rt r21 = r2.A00(AbstractC5343Mmn.A0F(1js.A0M, r1, r10));
            ArrayList arrayListA0z = 001.A0z();
            ArrayList arrayListA0z2 = 001.A0z();
            C2597LfU c2597LfUA04 = C3734Lxt.A04(r1);
            c2597LfUA04.A24(this.A00);
            c2597LfUA04.A23(0);
            c2597LfUA04.A00.A03 = (NS2) (this.A03 ? r7.getValue() : r9.getValue());
            C2597LfU.A02(c2597LfUA04, arrayListA0z2);
            arrayListA0z.add(new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return Fv3.A0Y(new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), (02y[]) null, r5);
        } catch (Throwable th) {
            r32.A07();
            throw th;
        }
    }
}
