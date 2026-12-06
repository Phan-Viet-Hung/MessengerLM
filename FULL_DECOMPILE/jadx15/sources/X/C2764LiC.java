package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LiC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2764LiC extends 1NX {
    public FbUserSession A00;
    public 1Jx A01;
    public MigColorScheme A02;

    public 1Jx render(2Gk r5) {
        csz.A0q(r5, 0);
        MigColorScheme migColorScheme = this.A02;
        csz.A0q(migColorScheme, 0);
        C6000MzA c6000MzA = new C6000MzA();
        c6000MzA.A00 = migColorScheme;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r5.A09(-255065195, 0);
        try {
            C6002MzC c6002MzC = (C6002MzC) C1629L7w.A01(r5, this, new Object[]{this.A00, migColorScheme}, 157);
            return AbstractC1601L6u.A0Y(this.A01, 4HW.A1b(AbstractC4595MVu.A00, c6002MzC, 02y.A00(AbstractC4595MVu.A01, c6000MzA)));
        } finally {
            r5.A07();
        }
    }
}
