package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M0F extends 4zs {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public boolean A03;

    public 1Jx A03(1PS r6, int i, int i2) {
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A03;
        MigColorScheme migColorScheme = this.A01;
        Function0 function0 = this.A02;
        4HX.A1O(fbUserSession, migColorScheme, function0);
        C2862Ljm c2862Ljm = new C2862Ljm();
        c2862Ljm.A00 = fbUserSession;
        c2862Ljm.A03 = z;
        c2862Ljm.A01 = migColorScheme;
        c2862Ljm.A02 = function0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2862Ljm;
    }

    public String A04() {
        return 001.A0d(this);
    }
}
