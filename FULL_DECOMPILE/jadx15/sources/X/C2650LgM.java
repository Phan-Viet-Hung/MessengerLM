package X;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LgM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2650LgM extends 1NX {
    public Function0 A00;

    public 1Jx render(2Gk r45) {
        2JS r38 = Fv3.A0r(r45, 0);
        20X r1 = 1Rt.A02;
        1Rt r33 = Fvp.A01(2H1.A0m(r1, Fv5.A0m(), Fv5.A0u()), this, 144);
        ArrayList arrayListA0z = 001.A0z();
        2JR r18 = 2JR.A03;
        1Rt r5 = 2H1.A0M(Fv7.A0U(r1), Fv5.A0l());
        GradientDrawable gradientDrawableA0A = Fv7.A0A();
        AbstractC5346Mmq.A0O(gradientDrawableA0A, r45, MGY.A07);
        1Rt r13 = 20Y.A02(gradientDrawableA0A, r5);
        ArrayList arrayListA0z2 = 001.A0z();
        7HS r10 = 7HS.A2G;
        MGY mgy = MGY.A2d;
        Integer numA0N = AbstractC5346Mmq.A0N(r45, mgy, null);
        long jA0J = 2J6.A0J();
        AbstractC1601L6u.A1R(Fv4.A0S(r1, jA0J), r10, numA0N, arrayListA0z2);
        arrayListA0z.add(new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, r38, r18, (5tT) null, (String) null, arrayListA0z2, false));
        String strA0I = 2ZT.A0I(r45, 2132039765);
        arrayListA0z.add(new C3489Ltt(null, null, 2QL.A0Q(r1, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 1QN.A07, null, 1RT.A03, mgy, MGV.A03, GqK.A00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        AbstractC1601L6u.A1R(2H1.A0I(Fv4.A0S(r1, jA0J), Fv5.A0t()), 7HS.A0y, AbstractC5346Mmq.A0N(r45, MGY.A2p, null), arrayListA0z);
        return new 2JV(r33, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r38, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
