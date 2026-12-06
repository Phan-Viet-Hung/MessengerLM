package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.settings.GroupSetting$GroupSettingPreference;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;

/* JADX INFO: renamed from: X.Kch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0386Kch implements Runnable {
    public static final String __redex_internal_original_name = "GroupSettingClickListener$onClick$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ JUu A03;
    public final /* synthetic */ ListenableFuture A04;

    public RunnableC0386Kch(FbUserSession fbUserSession, JUu jUu, ListenableFuture listenableFuture, int i, int i2) {
        this.A04 = listenableFuture;
        this.A03 = jUu;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        02y r2 = (02y) 4bz.A00(this.A04);
        boolean zA1K = false;
        if (r2 != null) {
            zA1K = 18m.A1K(001.A1V(r2.first) ? 1 : 0, false);
            str = (String) r2.second;
        } else {
            str = "";
        }
        JUu jUu = this.A03;
        JtK jtK = jUu.A05;
        ThreadSummary threadSummary = jtK.A01.A04;
        if (threadSummary == null || !ThreadKey.A0n(threadSummary.A0e)) {
            return;
        }
        HashMap mapA12 = 001.A12();
        001.A1I("update_successful", mapA12, zA1K);
        mapA12.put("new_setting", GroupSetting$GroupSettingPreference.A00(this.A01));
        mapA12.put("old_setting", GroupSetting$GroupSettingPreference.A00(this.A00));
        if (str.length() > 0) {
            mapA12.put("exception", str);
        }
        FbUserSession fbUserSession = this.A02;
        ThreadKey threadKeyA00 = jtK.A00();
        J3v j3v = jtK.A01;
        HqC.A0W(jUu.A00).A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, j3v.A08, j3v.A09, 18m.A0j(threadKeyA00), (String) null, "thread_notif_setting", "messenger", "thread_level_notif_setting_change", (String) null, (String) null, mapA12));
    }
}
