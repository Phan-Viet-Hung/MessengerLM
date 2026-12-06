package X;

import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.channellist.communityinfoentrypoint.CommunityInfoEntrypointImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KP0 implements InterfaceC0687Ko0 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ CommunityInfoEntrypointImplementation A01;

    public KP0(CommunityInfoEntrypointImplementation communityInfoEntrypointImplementation, long j) {
        this.A01 = communityInfoEntrypointImplementation;
        this.A00 = j;
    }

    @Override // X.InterfaceC0687Ko0
    public final boolean EkG(View view) {
        csz.A0q(view, 0);
        CommunityInfoEntrypointImplementation communityInfoEntrypointImplementation = this.A01;
        K3q k3qA0W = HqC.A0W(communityInfoEntrypointImplementation.A03);
        FbUserSession fbUserSession = communityInfoEntrypointImplementation.A02;
        long j = this.A00;
        k3qA0W.A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, String.valueOf(j), (String) null, (String) null, (String) null, "community_settings_button", "channel_list", "render_community_settings", "messenger", (String) null, (java.util.Map) null));
        Intent intentA00 = ((JpJ) 190.A03(100304)).A00(communityInfoEntrypointImplementation.A00, ThreadKey.A0B(j), communityInfoEntrypointImplementation.A04, (String) null, (String) null, (String) null, 0, false);
        0SE r0 = communityInfoEntrypointImplementation.A01;
        if (r0 == null) {
            return true;
        }
        r0.A02(intentA00);
        return true;
    }
}
