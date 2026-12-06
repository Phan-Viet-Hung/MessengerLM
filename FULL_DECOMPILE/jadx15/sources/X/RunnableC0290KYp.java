package X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.business.agent.plugins.biim.settings.BizAISubscriptionSettings;

/* JADX INFO: renamed from: X.KYp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0290KYp implements Runnable {
    public static final String __redex_internal_original_name = "BizAISubscriptionSettings$createSettingsRowItem$2";
    public final /* synthetic */ BizAISubscriptionSettings A00;

    public RunnableC0290KYp(BizAISubscriptionSettings bizAISubscriptionSettings) {
        this.A00 = bizAISubscriptionSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbUserSessionImpl fbUserSessionImpl = this.A00.A01;
        0K2 r2 = 1Nf.A00(fbUserSessionImpl).A5Z(4HV.A00(238));
        if (r2.isSampled()) {
            r2.A9w("event", "impression_mobile_biim_settings_row");
            4HX.A1C(r2, 4HX.A0A(Skh.A1S(fbUserSessionImpl.A00)));
            r2.EAs();
        }
    }
}
