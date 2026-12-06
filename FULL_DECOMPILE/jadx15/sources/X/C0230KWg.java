package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KWg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0230KWg implements 2r7 {
    public FbUserSession A00;
    public MigColorScheme A01;

    public /* bridge */ /* synthetic */ 1Jx FVy(1PS r6, Object obj, Object obj2) {
        IsJ isJ = (IsJ) obj;
        csz.A0n(r6);
        csz.A0o(isJ);
        7gN.A00();
        long jA0E = ANR.A0E(18k.A1D(92J.class));
        ImmutableList immutableListA0c = HqA.A0c(isJ.A01);
        csz.A0n(immutableListA0c);
        MigColorScheme migColorScheme = this.A01;
        csz.A0n(migColorScheme);
        92J r1 = new 92J();
        r1.A00 = jA0E;
        r1.A02 = immutableListA0c;
        r1.A01 = migColorScheme;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return HqA.A0O(1Rt.A02, r1);
    }
}
