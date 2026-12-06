package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.marketingmessaging.threadsettings.MarketingMessagesStatusHubThreadSettingsRow;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQC implements DYq {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public KQC(FbUserSession fbUserSession, String str, String str2) {
        this.A02 = str;
        this.A00 = fbUserSession;
        this.A01 = str2;
    }

    public void Ejq() {
        Runnable runnable = (Runnable) MarketingMessagesStatusHubThreadSettingsRow.A03.remove(this.A02);
        if (runnable != null) {
            MarketingMessagesStatusHubThreadSettingsRow.A00.removeCallbacks(runnable);
        }
    }

    public void FGh() {
        ConcurrentHashMap concurrentHashMap = MarketingMessagesStatusHubThreadSettingsRow.A03;
        String str = this.A02;
        Runnable runnable = (Runnable) concurrentHashMap.remove(str);
        if (runnable != null) {
            MarketingMessagesStatusHubThreadSettingsRow.A00.removeCallbacks(runnable);
        }
        KbP kbP = new KbP(this.A00, str, this.A01);
        concurrentHashMap.put(str, kbP);
        MarketingMessagesStatusHubThreadSettingsRow.A00.postDelayed(kbP, 500L);
    }
}
