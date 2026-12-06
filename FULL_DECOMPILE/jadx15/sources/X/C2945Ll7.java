package X;

import com.facebook.fds.FDSButton;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ll7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2945Ll7 extends 1NX {
    public Function0 A00;
    public Function0 A01;
    public Function0 A02;
    public boolean A03;
    public boolean A04;

    public 1Jx render(2Gk r38) {
        20X r7 = Fv3.A0S(r38, 0);
        long jA0G = 2J6.A0G();
        1Rt r19 = 2H1.A0m(r7, 1S9.A06(jA0G), 1S9.A06(jA0G));
        2JS r24 = 2JS.A04;
        2JR r25 = 2JR.A08;
        ArrayList arrayListA0z = 001.A0z();
        if (this.A04) {
            boolean z = this.A03;
            C6559NMh c6559NMhA02 = C6559NMh.A02(this, 109);
            C6559NMh c6559NMhA03 = C6559NMh.A02(this, 110);
            C2778LiQ c2778LiQ = new C2778LiQ();
            c2778LiQ.A02 = z;
            c2778LiQ.A00 = c6559NMhA02;
            c2778LiQ.A01 = c6559NMhA03;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2778LiQ);
        }
        1Rt r8 = 2QL.A0Q(r7, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        2JR r14 = 2JR.A05;
        ArrayList arrayListA0z2 = 001.A0z();
        String strA0I = 2ZT.A0I(r38, 2132038399);
        Integer num = 0Rv.A00;
        Integer num2 = 0Rv.A01;
        arrayListA0z2.add(new FDSButton(null, null, num, num2, num2, strA0I, C6611NOi.A03(this, 70), false, this.A03, false));
        arrayListA0z.add(new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r14, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r24, r25, (5tT) null, (String) null, arrayListA0z, false);
    }
}
