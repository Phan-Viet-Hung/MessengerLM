package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.text.FDSText;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: renamed from: X.Lm3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3003Lm3 extends 1NX {
    public FbUserSession A00;
    public eKt A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public String A04;
    public String A05;

    public 1Jx render(2Gk r46) {
        1PS r3 = Fv3.A0N(r46);
        8f2 r2 = 8f0.A05(r3);
        r2.A24(09E.A04(this.A04));
        r2.A0S(70.0f);
        r2.A0O(1.0f);
        8f0 r12 = Fv5.A0C(r2);
        20X r10 = 1Rt.A02;
        1S9 r0 = Fv5.A0t();
        long jA07 = 2J6.A07();
        1Rt r1 = Fv6.A0e(r10, r0, jA07);
        2JS r8 = 2JS.A07;
        1Rt r35 = 2QL.A0R(r1, r8);
        ArrayList arrayListA0z = 001.A0z();
        String str = this.A05;
        Locale locale = Locale.ROOT;
        csz.A0b(locale);
        String upperCase = str.toUpperCase(locale);
        5Hc r18 = 5Hc.A0K;
        1js r16 = 1js.A09;
        L79 l79 = L78.A00;
        arrayListA0z.add(new FDSText(r16, (L78) L78.A00(l79, 1S9.A06(jA07)).A0K(), r18, null, null, upperCase));
        ImmutableList immutableList = this.A02;
        if (!immutableList.isEmpty()) {
            ArrayList arrayListA0z2 = 001.A0z();
            DPY dpyA0V = 18l.A0V(immutableList);
            while (dpyA0V.hasNext()) {
                String strA0n = 001.A0n(dpyA0V);
                csz.A0p(strA0n);
                arrayListA0z2.add(new FDSText(r16, L78.A00(l79, 1S9.A06(jA07)), 5Hc.A06, null, null, strA0n));
            }
            arrayListA0z.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        }
        ImmutableList immutableList2 = this.A03;
        if (!immutableList2.isEmpty()) {
            2Ib r9 = AbstractC1604L6x.A0M(r3, 1);
            r9.A0k(4.0f);
            Fv4.A1L(r9, arrayListA0z);
            ArrayList arrayListA0z3 = 001.A0z();
            DPY dpyA0V2 = 18l.A0V(immutableList2);
            while (dpyA0V2.hasNext()) {
                String strA0n2 = 001.A0n(dpyA0V2);
                csz.A0p(strA0n2);
                arrayListA0z3.add(new FDSText(r16, L78.A00(l79, 1S9.A06(jA07)), 5Hc.A06, null, null, strA0n2));
            }
            arrayListA0z.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        }
        2IP r6 = new 2IP(r35, (1S9) null, (1S9) null, r8, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        1Rt r13 = 2QR.A04(AbstractC5343Mmn.A0F(1js.A06, r3, 2H1.A05(2H1.A0G(Fv6.A0X(2QL.A06(r10), 2J6.A06()), Fv5.A0u()), 85.0f)), new cue(this, 136));
        ArrayList arrayListA0w = 18l.A0w(r12);
        arrayListA0w.add(r6);
        return new 2JV(2QL.A0C(2QL.A06(r10), Fv6.A0u(50)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false)), false);
    }
}
