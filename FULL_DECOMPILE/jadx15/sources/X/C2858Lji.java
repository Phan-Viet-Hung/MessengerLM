package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lji, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2858Lji extends 1NX {
    public int A00;
    public FbUserSession A01;
    public 1Rt A02;
    public Vtz A03;

    public 1Jx render(2Gk r15) {
        csz.A0q(r15, 0);
        9A6 r2 = 9A6.A00();
        Vtz vtz = this.A03;
        r2.setColor(vtz.BJv());
        r2.setShape(0);
        Fv4.A0w(r2, r15, 2J6.A09());
        1Rt r4 = 20Y.A02(r2, 2H1.A0U(1Rt.A02, Fv5.A0r())).A00(this.A02);
        2JS r8 = 2JS.A04;
        2JR r9 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        2Qm r3 = 2Qk.A04(r15.A0D, 0);
        r3.A2S(vtz.CHq());
        r3.A2a(001.A1Y(this.A00), 2132033842);
        r3.A26();
        r3.A2R(20V.A0A);
        7Bt.A1M(r3, arrayListA0z);
        return new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, r8, r9, (5tT) null, (String) null, arrayListA0z, false);
    }
}
