package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Kbk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0363Kbk implements Runnable {
    public static final String __redex_internal_original_name = "CompareKeysFragment$setUpViewData$1$callback$1$onSuccess$2";
    public final /* synthetic */ I19 A00;
    public final /* synthetic */ List A01;
    public final /* synthetic */ java.util.Map A02;

    public RunnableC0363Kbk(I19 i19, List list, java.util.Map map) {
        this.A00 = i19;
        this.A01 = list;
        this.A02 = map;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        I19 i19 = this.A00;
        List list = this.A01;
        java.util.Map map = this.A02;
        if (i19.getContext() != null) {
            MigColorScheme migColorSchemeA0H = 18m.A0H();
            LithoView lithoView = i19.A02;
            if (lithoView != null) {
                FbUserSession fbUserSession = i19.A00;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                Ji4 ji4 = new Ji4(i19);
                csz.A0n(migColorSchemeA0H);
                IvP ivP = new IvP();
                ivP.A02 = migColorSchemeA0H;
                ivP.A03 = list;
                ivP.A04 = map;
                ivP.A00 = fbUserSession;
                ivP.A01 = ji4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A12(ivP);
            }
        }
    }
}
