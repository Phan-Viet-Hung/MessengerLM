package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Li9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2761Li9 extends 1NX {
    public MigColorScheme A00;
    public Function0 A01;
    public boolean A02;

    public 1Jx render(2Gk r18) {
        2QF r8;
        2QF r10;
        csz.A0n(r18);
        1iX r3 = 1iX.A0n;
        4Ib r4 = 4Ib.A03;
        MigColorScheme migColorScheme = this.A00;
        if (this.A02) {
            r8 = 2QF.A0I;
            r10 = 2QF.A04;
        } else {
            r8 = 2QF.A0B;
            r10 = 1gz.A0I;
        }
        String strA0I = 2ZT.A0I(r18, 2132030247);
        Function0 function0 = this.A01;
        return new 37A(r3, r4, function0 != null ? ANR.A0T(new FzT(function0, 38)) : null, (5nA) null, (1Rt) null, r8, (5Dq) null, r10, 2HT.A0J, 4eH.A02, (BGy) null, migColorScheme, strA0I, true);
    }
}
