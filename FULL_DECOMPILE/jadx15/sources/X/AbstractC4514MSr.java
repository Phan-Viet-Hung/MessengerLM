package X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MSr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4514MSr {
    public static final 2r2 A00(Context context, 1Jx r3, boolean z) {
        csz.A0q(context, 0);
        MigColorScheme migColorSchemeA0W = ANS.A0W(19h.A00(z ? 114708 : 114707));
        csz.A0q(migColorSchemeA0W, 0);
        C4362MMo c4362MMo = new C4362MMo();
        c4362MMo.A00 = migColorSchemeA0W;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        02y[] r0 = 02y.A01(C4362MMo.class, c4362MMo);
        csz.A0a(r3);
        return AbstractC1601L6u.A0Z(r3, r0);
    }
}
