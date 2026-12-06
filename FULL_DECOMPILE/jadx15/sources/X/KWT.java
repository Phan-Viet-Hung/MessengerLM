package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWT implements 1L3 {
    public final ThirdPartyAppsSettingsRepository A00;
    public final Context A01;
    public final FbUserSession A02;

    @NeverInline
    public KWT(FbUserSession fbUserSession, Context context) {
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = (ThirdPartyAppsSettingsRepository) 1DJ.A06(fbUserSession, 115584);
    }

    public String DKz() {
        return "CombinedThreadCreationEventHandler";
    }

    public void DtC(5JK r4, String str) {
        csz.A0o(str);
        if (str.equals(18j.A00(51))) {
            ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = this.A00;
            HqC.A0w(thirdPartyAppsSettingsRepository.A04).A00(thirdPartyAppsSettingsRepository.A07);
            Hth.A07(this, 1EX.A08(), 68);
        } else {
            if (!str.equals(18j.A00(52))) {
                throw 18n.A0M(str);
            }
            ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository2 = this.A00;
            HqC.A0w(thirdPartyAppsSettingsRepository2.A04).A01(thirdPartyAppsSettingsRepository2.A07);
        }
    }
}
