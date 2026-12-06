package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.KQs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0090KQs implements Q9h {
    public FbUserSession A00;
    public 1PS A01;
    public IpT A02;
    public ThreadKey A03;

    public void onClick(View view) {
        csz.A0n(view);
        K3q k3qA0k = Fv7.A0k();
        FbUserSession fbUserSession = this.A00;
        String strA0j = 18m.A0j(this.A03);
        long j = this.A02.A00;
        k3qA0k.A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, (String) null, (String) null, strA0j, (String) null, (String) null, "event_list", "transition_to_fb_group", (String) null, (String) null, 39C.A03("event_id", String.valueOf(j))));
        Fv7.A0n().A0I(this.A01.A0B, JYK.A00("EVENTS_CHAT_EVENT_LIST", "COMMUNITY_CHAT", j), fbUserSession, "CommunityMessagingEventItemClickListener.onClick");
    }
}
