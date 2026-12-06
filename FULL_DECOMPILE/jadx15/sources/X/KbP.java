package X;

import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.marketingmessaging.threadsettings.MarketingMessagesStatusHubThreadSettingsRow;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbP implements Runnable {
    public static final String __redex_internal_original_name = "MarketingMessagesStatusHubThreadSettingsRow$getRow$3$onVisible$runnable$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public KbP(FbUserSession fbUserSession, String str, String str2) {
        this.A02 = str;
        this.A00 = fbUserSession;
        this.A01 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentHashMap concurrentHashMap = MarketingMessagesStatusHubThreadSettingsRow.A03;
        String str = this.A02;
        concurrentHashMap.remove(str);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        java.util.Map map = MarketingMessagesStatusHubThreadSettingsRow.A01;
        if (jElapsedRealtime - 18n.A05(18k.A0m(str, map)) >= 10000) {
            map.put(str, Long.valueOf(jElapsedRealtime));
            2Or r3 = HqB.A08(this.A00);
            if (0K2.A00(r3)) {
                r3.A0B(JHE.A08, "event_type");
                r3.A0F("event_data", 0SF.A0o("page_id=", this.A01, ",platform=android"));
                r3.A0F("trace_id", 001.A0a());
                r3.EAs();
            }
        }
    }
}
