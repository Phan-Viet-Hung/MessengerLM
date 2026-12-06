package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lqd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3287Lqd extends 1NX {
    public final Function0 A00;
    public final CharSequence A01;
    public final CharSequence A02;

    public C3287Lqd(CharSequence charSequence, CharSequence charSequence2, Function0 function0) {
        csz.A0o(charSequence2);
        this.A01 = charSequence;
        this.A02 = charSequence2;
        this.A00 = function0;
    }

    public 1Jx render(2Gk r41) {
        2JS r34 = Fv3.A0r(r41, 0);
        20X r0 = 1Rt.A02;
        1Rt r29 = C6612NOj.A00(2H1.A0V(r0, Fv5.A0l()), this, 72);
        ArrayList arrayListA0z = 001.A0z();
        CharSequence charSequence = this.A01;
        MGV mgv = MGV.A0H;
        MGY mgy = MGY.A2d;
        1Rt r9 = 2QL.A0Q(r0, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        1QN r10 = 1QN.A07;
        1RT r12 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z.add(new C3489Ltt(null, null, r9, r10, null, r12, mgy, mgv, gqK, charSequence, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        CharSequence charSequence2 = this.A02;
        MGV mgv2 = MGV.A0A;
        arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0M(r0, Fv5.A0t()), r10, null, r12, MGY.A2p, mgv2, gqK, charSequence2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        AbstractC1601L6u.A1R(Fv5.A0W(r0, 2J6.A0G()), 7HS.A0y, AbstractC5346Mmq.A0N(r41, MGY.A2n, null), arrayListA0z);
        return new 2JV(r29, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r34, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
