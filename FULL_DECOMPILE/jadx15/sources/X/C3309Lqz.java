package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lqz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3309Lqz extends 1NX {
    public final int A00;
    public final int A01;
    public final 1Rt A02;
    public final 2JR A03;

    public C3309Lqz() {
        int iA01 = 4al.A01(24.0f);
        2JR r1 = 2JR.A03;
        20X r0 = 1Rt.A02;
        this.A01 = 2132410395;
        this.A00 = iA01;
        this.A03 = r1;
        this.A02 = r0;
    }

    public 1Jx render(2Gk r21) {
        csz.A0q(r21, 0);
        19I r6 = 19H.A00(131087);
        02y[] r3 = Fv9.A1b();
        2JS r13 = 2JS.A07;
        2JR r15 = this.A03;
        2JS r14 = 2JS.A04;
        1Rt r10 = 20Y.A0S(Fv6.A0N(2QL.A0Q(1Rt.A02, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), 2ZT.A0C(r21, this.A01)), (String) null).A00(this.A02);
        ArrayList arrayListA0z = 001.A0z();
        1PS r1 = r21.A0D;
        C3751LyA c3751LyA = new C3751LyA();
        C2558Leh c2558Leh = new C2558Leh(c3751LyA, r1, 0);
        c2558Leh.A01 = c3751LyA;
        c2558Leh.A00 = r1;
        c2558Leh.A0R(0.0f);
        int i = this.A00;
        c2558Leh.A18(i);
        c2558Leh.A0z(i);
        c2558Leh.A1T(new 2LP((1PS) null, (Function0) null, L89.A00(r21, this, r6, 18)));
        c2558Leh.A1N(new 2LP((1PS) null, (Function0) null, L89.A00(r21, this, r6, 19)));
        c2558Leh.A0B();
        C3751LyA c3751LyA2 = c2558Leh.A01;
        if (c3751LyA2 != null) {
            arrayListA0z.add(c3751LyA2);
        }
        return Fv3.A0Y(new 2IP(r10, (1S9) null, (1S9) null, r13, r14, r15, (5tT) null, (String) null, arrayListA0z, false), (02y[]) null, r3);
    }
}
