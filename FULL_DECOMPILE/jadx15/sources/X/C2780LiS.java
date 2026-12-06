package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.FDSButton;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LiS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2780LiS extends 1NX {
    public FbUserSession A00;
    public ecO A01;
    public InterfaceC6743NTl A02;

    public 1Jx render(2Gk r27) {
        csz.A0q(r27, 0);
        int i = (int) (((double) AbstractC1601L6u.A0E().heightPixels) * 0.75d);
        2JS r20 = 2JS.A04;
        2JR r21 = 2JR.A03;
        1Rt r16 = 2H1.A0C(1Rt.A02, Fv5.A06(i));
        ArrayList arrayListA0z = 001.A0z();
        1PS r5 = r27.A0D;
        2RU r3 = 1Rq.A04(r5, 0);
        r3.A2E(2132026604);
        1js r2 = 1js.A1j;
        r3.A2C(Fv5.A01(r2, r5));
        r3.A2A(20.0f);
        Fv3.A1S(r3, arrayListA0z);
        2RU r4 = 1Rq.A04(r5, 0);
        r4.A2E(2132026603);
        r4.A2C(Fv5.A01(r2, r5));
        r4.A26();
        r4.A0p(12.0f);
        r4.A1Z(2J8.A09, 8.0f);
        r4.A0n(16.0f);
        r4.A2A(15.0f);
        Fv3.A1S(r4, arrayListA0z);
        String strA0I = 2ZT.A0I(r27, 2132026602);
        Integer num = 0Rv.A00;
        arrayListA0z.add(new FDSButton(null, null, num, 0Rv.A01, num, strA0I, C6611NOi.A03(this, 125), false, true, false));
        return new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, r20, r21, (5tT) null, (String) null, arrayListA0z, false);
    }
}
