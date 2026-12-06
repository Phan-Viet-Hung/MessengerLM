package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LqH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3265LqH extends 1NX {
    public static final long A02 = 2J6.A09();
    public static final long A03 = 2J6.A0E();
    public FbUserSession A00;
    public String A01;

    public 1Jx render(2Gk r38) {
        csz.A0q(r38, 0);
        boolean zA1W = 18k.A1W(1Dr.A0A, 1B2.A09(), 36316912015650242L);
        boolean zA00 = 1VG.A00(r38.A0D.A0B);
        2Zs r8 = (!zA1W ? zA00 : !zA00) ? 2Zs.A03 : 2Zs.A04;
        String str = this.A01;
        if (str == null || str.length() == 0) {
            return AbstractC1600L6t.A0P();
        }
        2JS r27 = 2JS.A06;
        2JR r28 = 2JR.A03;
        20X r4 = 1Rt.A02;
        Float fA0d = 7Bs.A0d();
        Float fA0i = ANR.A0i();
        1Rt r0 = 2QL.A0U(Fv7.A0W(20Y.A0R(2QL.A0Q(r4, (1S9) null, fA0d, fA0i, (Float) null), ANQ.A00(1019))), 2ZX.A03);
        long jA07 = ANS.A07();
        1Rt r11 = Fv8.A0V(r0, jA07);
        long j = A03;
        1Rt r22 = 20Y.A09(2QL.A0S(Fv6.A0g(r11, 1S9.A06(j), j), r8));
        ArrayList arrayListA0z = 001.A0z();
        2JR r17 = 2JR.A06;
        1Rt r12 = 20Y.A09(2QL.A0S(Fv6.A0S(2QL.A0Q(r4, (1S9) null, fA0d, fA0i, (Float) null), A02), r8));
        ArrayList arrayListA0z2 = 001.A0z();
        arrayListA0z2.add(new 7FB(Fv6.A0T(2QL.A04(r4), jA07), 2Qs.A08, str, 0Rv.A15, 0Rv.A0i, 1, true));
        arrayListA0z.add(new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r17, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r27, r28, (5tT) null, (String) null, arrayListA0z, false);
    }
}
