package X;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbT implements Runnable {
    public static final String __redex_internal_original_name = "CommunityTabIntentHandlerDelegate$scheduleThreadSummaryObserverTimeoutRemoval$1";
    public final /* synthetic */ LiveData A00;
    public final /* synthetic */ Observer A01;
    public final /* synthetic */ Joc A02;

    public KbT(LiveData liveData, Observer observer, Joc joc) {
        this.A00 = liveData;
        this.A01 = observer;
        this.A02 = joc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.removeObserver(this.A01);
        Joc joc = this.A02;
        K64 k64 = joc.A08;
        38u r1 = (38u) 195.A02(147633);
        38u r0 = (38u) 195.A02(147634);
        r1.A0c("community_channel_not_found");
        r0.A0c("community_channel_not_found");
        FbUserSession fbUserSession = joc.A06;
        Intent intent = joc.A04;
        K64.A05(intent, fbUserSession, "community_channel_not_found");
        ThreadKey threadKey = joc.A0A;
        long j = joc.A02;
        long j2 = joc.A01;
        Context context = joc.A03;
        if (!intent.getBooleanExtra("from_notification", false)) {
            Fv7.A0k().A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, String.valueOf(j2), String.valueOf(j), 18m.A0j(threadKey), (String) null, "join_group_chat_access_error", "thread_invitation", "thread_join_access_error", (String) null, (String) null, (java.util.Map) null));
        }
        ((K0E) 19I.A0F(k64.A00)).A00(context, fbUserSession, String.valueOf(j), String.valueOf(j2));
    }
}
