package X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8X extends 1NX {
    public final P0s A00;
    public final FbUserSession A01;
    public final boolean A02;

    public L8X(FbUserSession fbUserSession, P0s p0s, boolean z) {
        csz.A0n(fbUserSession);
        csz.A0o(p0s);
        this.A01 = fbUserSession;
        this.A00 = p0s;
        this.A02 = z;
    }

    public static final 2IP A03(InterfaceC6752NTz interfaceC6752NTz, ady adyVar, 65P r14) {
        Drawable drawableA00 = InterfaceC6752NTz.A00(Fv3.A05(r14), interfaceC6752NTz, adyVar);
        1Rt r5 = 2QL.A0U(2H1.A0G(Fv8.A0P(1Rt.A02, 32.0f), Fv6.A0t()), 2ZX.A03);
        ArrayList arrayListA0z = 001.A0z();
        1PS r2 = r14.BMg();
        2KG r1 = AbstractC1601L6u.A0I(drawableA00, r2);
        r1.A0f(32.0f);
        r1.A0S(32.0f);
        r1.A0L();
        r1.A0r(1.0f);
        r1.A24(2132345135);
        Fv7.A1H(r1, arrayListA0z);
        2KG r3 = AbstractC1601L6u.A0I(drawableA00, r2);
        r3.A0f(32.0f);
        r3.A0S(32.0f);
        r3.A24(2132345010);
        Fv7.A1H(r3, arrayListA0z);
        return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r30) {
        2IP r9;
        csz.A0q(r30, 0);
        18v r2 = 18v.A00(229458);
        2IP r10 = null;
        if (this.A02) {
            r9 = A03((InterfaceC6752NTz) r2.get(), ady.A5s, r30);
            r10 = A03((InterfaceC6752NTz) r2.get(), ady.A5u, r30);
        } else {
            r9 = null;
        }
        2JR r17 = 2JR.A08;
        20X r8 = 1Rt.A02;
        1Rt r11 = 2QL.A0S(Fv5.A0Q(2QL.A06(r8), 100.0f), 2Zs.A03);
        ArrayList arrayListA0z = 001.A0z();
        2JR r24 = 2JR.A03;
        arrayListA0z.add(new 2IP(C6614NOl.A00(2Jv.A09(Fv4.A0V(2H1.A0E(2H1.A03(r8, 100.0f), 2ZT.A02(r30)), r30, 2132039000), "android.widget.Button"), this, 148), (1S9) null, (1S9) null, (2JS) null, (2JS) null, r24, (5tT) null, (String) null, ANS.A0v(r9), false));
        arrayListA0z.add(new 2IP(C6614NOl.A00(2Jv.A09(Fv4.A0V(2H1.A0E(2H1.A03(r8, 100.0f), 2ZT.A02(r30)), r30, 2132038999), "android.widget.Button"), this, 149), (1S9) null, (1S9) null, (2JS) null, (2JS) null, r24, (5tT) null, (String) null, ANS.A0v(r10), false));
        return new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r17, (5tT) null, (String) null, arrayListA0z, false);
    }
}
