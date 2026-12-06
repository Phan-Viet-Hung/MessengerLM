package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Kcg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0385Kcg implements Runnable {
    public static final String __redex_internal_original_name = "GroupUsersFragment$setUpViewData$1$2$onSuccess$2";
    public final /* synthetic */ JMK A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ I1A A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ java.util.Map A04;

    public RunnableC0385Kcg(JMK jmk, ThreadKey threadKey, I1A i1a, List list, java.util.Map map) {
        this.A02 = i1a;
        this.A00 = jmk;
        this.A01 = threadKey;
        this.A03 = list;
        this.A04 = map;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        I1A i1a = this.A02;
        ThreadKey threadKey = this.A01;
        List list = this.A03;
        java.util.Map map = this.A04;
        if (i1a.A02 != null) {
            MigColorScheme migColorSchemeA0H = 18m.A0H();
            LithoView lithoView = i1a.A02;
            if (lithoView != null) {
                FbUserSession fbUserSession = i1a.A00;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                Ji3 ji3 = new Ji3(i1a);
                csz.A0n(migColorSchemeA0H);
                Iw0 iw0 = new Iw0();
                iw0.A03 = migColorSchemeA0H;
                iw0.A04 = list;
                iw0.A01 = threadKey;
                iw0.A05 = map;
                iw0.A00 = fbUserSession;
                iw0.A02 = ji3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A12(iw0);
            }
        }
    }
}
