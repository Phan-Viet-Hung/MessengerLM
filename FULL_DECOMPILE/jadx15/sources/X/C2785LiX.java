package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LiX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2785LiX extends 1NX {
    public 1Jx A00;
    public 1Jx A01;
    public boolean A02;

    public 1Jx render(2Gk r28) {
        csz.A0q(r28, 0);
        Object objA0y = AbstractC1601L6u.A0y(r28, AbstractC4595MVu.A01);
        if (objA0y == null) {
            throw 001.A0P();
        }
        InterfaceC6749NTt interfaceC6749NTt = (InterfaceC6749NTt) objA0y;
        r28.A08(893860992);
        try {
            int iA00 = InterfaceC6749NTt.A00(r28, MCS.DIVIDER_STRONG, interfaceC6749NTt);
            2JS r10 = 2JS.A04;
            2JR r11 = 2JR.A03;
            20X r3 = 1Rt.A02;
            1Rt r5 = 2H1.A0h(Fv5.A0V(r3, 111), Fv5.A0l(), 1S9.A06(2J6.A0B()));
            ArrayList arrayListA0z = 001.A0z();
            1Rt r17 = 2QL.A0Q(Fv4.A0S(r3, 2J6.A0D()), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            1Jx r0 = this.A01;
            if (r0 != null) {
                arrayListA0z2.add(r0);
            }
            arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            1Jx r1 = this.A00;
            if (r1 != null) {
                arrayListA0z.add(r1);
            }
            if (this.A02) {
                arrayListA0z.add(new 2IP(20Y.A0G(Fv5.A0U(Fv4.A0Q(r3, 1), 98), iA00), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            }
            return new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r10, r11, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r28.A07();
            throw th;
        }
    }
}
