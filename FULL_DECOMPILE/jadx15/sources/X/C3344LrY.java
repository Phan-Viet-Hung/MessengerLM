package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LrY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3344LrY extends 1NX {
    public final 1Rt A00;
    public final MigColorScheme A01;
    public final CharSequence A02;
    public final String A03;
    public final boolean A04;

    public C3344LrY(1Rt r2, MigColorScheme migColorScheme, CharSequence charSequence, String str) {
        csz.A0o(migColorScheme);
        this.A03 = str;
        this.A01 = migColorScheme;
        this.A02 = charSequence;
        this.A04 = true;
        this.A00 = r2;
    }

    public 1Jx render(2Gk r30) {
        csz.A0q(r30, 0);
        CharSequence charSequence = this.A02;
        if (charSequence == null || charSequence.length() <= 0) {
            charSequence = null;
        }
        2JS r13 = 2JS.A06;
        20X r6 = 1Rt.A02;
        1Rt r19 = Fv4.A0Q(r6, 248).A00(this.A00);
        ArrayList arrayListA0z = 001.A0z();
        2JR r14 = 2JR.A05;
        1Rt r9 = 2H1.A0L(Fv5.A0V(r6, 80), Fv5.A0t());
        ArrayList arrayListA0z2 = 001.A0z();
        if (charSequence != null) {
            MigColorScheme migColorScheme = this.A01;
            csz.A0q(migColorScheme, 1);
            C3650LwW c3650LwW = new C3650LwW();
            c3650LwW.A02 = charSequence;
            c3650LwW.A01 = migColorScheme;
            c3650LwW.A03 = true;
            c3650LwW.A00 = r6;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3650LwW);
        }
        arrayListA0z.add(new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, r13, r14, (5tT) null, (String) null, arrayListA0z2, false));
        2Qp r0 = C3302Lqs.A04;
        String str = this.A03;
        boolean z = this.A04;
        1Rt r1 = 2QL.A04(Fv8.A0S(r6, 176));
        C3302Lqs c3302Lqs = new C3302Lqs();
        c3302Lqs.A01 = str;
        c3302Lqs.A02 = z;
        c3302Lqs.A00 = r1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3302Lqs);
        return new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
