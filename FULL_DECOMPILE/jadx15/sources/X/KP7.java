package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.plugins.channellist.channelcreationprominentmenu.ChannelCreationProminentMenuItemImplementation;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KP7 implements InterfaceC0687Ko0 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ JWz A02;
    public final /* synthetic */ ChannelCreationProminentMenuItemImplementation A03;
    public final /* synthetic */ String A04;

    public KP7(FbUserSession fbUserSession, JWz jWz, ChannelCreationProminentMenuItemImplementation channelCreationProminentMenuItemImplementation, String str, long j) {
        this.A02 = jWz;
        this.A01 = fbUserSession;
        this.A03 = channelCreationProminentMenuItemImplementation;
        this.A04 = str;
        this.A00 = j;
    }

    @Override // X.InterfaceC0687Ko0
    public final boolean EkG(View view) {
        String str;
        csz.A0q(view, 0);
        FbUserSession fbUserSession = this.A01;
        ChannelCreationProminentMenuItemImplementation channelCreationProminentMenuItemImplementation = this.A03;
        Context context = channelCreationProminentMenuItemImplementation.A00;
        5KX r8 = channelCreationProminentMenuItemImplementation.A02;
        long j = Long.parseLong(this.A04);
        long j2 = this.A00;
        190.A03(115380);
        int iIntValue = ((HqB.A0P(HqB.A0L(fbUserSession)).A00(0, j2) || !HqB.A0P(HqB.A0L(fbUserSession)).A00(32, j2)) ? 0Rv.A01 : 0Rv.A0C).intValue();
        String str2 = null;
        if (iIntValue == 2) {
            str = "CHAT_SUGGESTION";
        } else {
            str = null;
            str2 = "messenger_community_messaging:channel_list_plus_button";
        }
        String strValueOf = String.valueOf(j);
        Jsp jspA00 = JwT.A00(context, r8, (CommunityChannelPrivacyType) null, (Long) null, "channel_list", (String) null, str2, strValueOf, str, j2);
        if (iIntValue != 2) {
            Fv7.A0k().A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, String.valueOf(j2), strValueOf, (String) null, (String) null, "create_button", "channel_list", "render_chat_creation_sheet", (String) null, (String) null, (java.util.Map) null));
            Jsp.A00(fbUserSession, jspA00, false);
            return true;
        }
        Fv7.A0k().A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, String.valueOf(j2), strValueOf, (String) null, (String) null, "create_chat_button", "channel_list", "render_chat_suggestion_bottom_sheet", "messenger", (String) null, (java.util.Map) null));
        Object objA03 = 190.A03(115387);
        Executor executorA1B = 7Br.A1B(16433);
        Object objA04 = 190.A03(16394);
        Xy7 xy7A00 = HqD.A0c().A00(context, 2132027163);
        xy7A00.ARb();
        SettableFuture settableFutureA05 = 68W.A05();
        HqC.A0J(fbUserSession).A09(Hqd.A00(settableFutureA05, 10), j2);
        1JE.A0G(new KYN(0, context, objA04, fbUserSession, xy7A00, jspA00, objA03), settableFutureA05, executorA1B);
        return true;
    }
}
