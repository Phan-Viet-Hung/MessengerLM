package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lin, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2801Lin extends 1NX {
    public 1Rt A00;
    public CharSequence A01;
    public String A02;

    public 1Jx render(2Gk r63) {
        2JS r39 = Fv3.A0r(r63, 0);
        2JR r40 = 2JR.A03;
        20X r0 = 1Rt.A02;
        1Rt r52 = Fv5.A0Q(r0, 100.0f).A00(this.A00);
        ArrayList arrayListA0z = 001.A0z();
        1Rt r42 = 2QL.A0Q(r0, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        long jA0M = 2J6.A0M();
        1S9 r1 = 1S9.A06(jA0M);
        long jA0H = 2J6.A0H();
        1Rt r19 = Fv6.A0Y(r0, r1, jA0H);
        CharSequence charSequence = this.A01;
        MGY mgy = MGY.A2d;
        MGV mgv = MGV.A0b;
        1QN r20 = 1QN.A01;
        long jA08 = 2J6.A08();
        C4035M9g c4035M9gA00 = C4035M9g.A00(jA08);
        1RT r22 = 1RT.A03;
        arrayListA0z2.add(new C3489Ltt(null, null, r19, r20, null, r22, mgy, mgv, c4035M9gA00, charSequence, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        arrayListA0z2.add(new C3489Ltt(null, null, AbstractC1603L6w.A0M(r0, 2J6.A0d(25), jA0M), r20, null, r22, MGY.A2p, MGV.A0u, C4035M9g.A00(jA08), this.A02, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        arrayListA0z.add(new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, r39, r40, (5tT) null, (String) null, arrayListA0z2, false));
        1Rt r34 = 2H1.A08(Fv5.A0U(Fv6.A0a(r0, Fv6.A0u(28), jA0H), 42), 100.0f);
        ArrayList arrayListA0z3 = 001.A0z();
        1Rt r15 = AbstractC5321MmQ.A06(1S9.A06(jA0M), null, null, null, null, null, null);
        String strA0I = 2ZT.A0I(r63, 2132028375);
        Integer num = 0Rv.A00;
        MGY mgy2 = MGY.A2V;
        MGY mgy3 = MGY.A2Y;
        MGV mgv2 = MGV.A0H;
        C6570NMs c6570NMsA00 = C6570NMs.A00(r63, this, 90);
        Integer numA0w = AbstractC1600L6t.A0w();
        arrayListA0z3.add(new C3485Ltp(r15, null, null, mgy2, mgy3, null, null, mgv2, strA0I, num, num, num, numA0w, numA0w, c6570NMsA00, true, false));
        arrayListA0z.add(new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r39, r40, (5tT) null, (String) null, arrayListA0z3, false));
        return new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, r39, r40, (5tT) null, (String) null, arrayListA0z, false);
    }
}
