package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.channellist.communityinviteentrypoint.CommunityInviteEntrypointImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KP3 implements InterfaceC0687Ko0 {
    public final /* synthetic */ 19I A00;
    public final /* synthetic */ CommunityInviteEntrypointImplementation A01;
    public final /* synthetic */ String A02;

    public KP3(19I r1, CommunityInviteEntrypointImplementation communityInviteEntrypointImplementation, String str) {
        this.A01 = communityInviteEntrypointImplementation;
        this.A02 = str;
        this.A00 = r1;
    }

    @Override // X.InterfaceC0687Ko0
    public final boolean EkG(View view) {
        csz.A0n(view);
        0MK r7 = HqA.A09(this.A00);
        CommunityInviteEntrypointImplementation communityInviteEntrypointImplementation = this.A01;
        FbUserSession fbUserSession = communityInviteEntrypointImplementation.A01;
        5KX r5 = communityInviteEntrypointImplementation.A02;
        ThreadKey threadKey = communityInviteEntrypointImplementation.A04;
        if (threadKey == null) {
            throw 001.A0Q("Required value was null.");
        }
        ParcelableSecondaryData parcelableSecondaryData = communityInviteEntrypointImplementation.A05;
        CommunityExtraData communityExtraDataA00 = ParcelableSecondaryData.A00(parcelableSecondaryData, CommunityExtraData.class, (String) null);
        if (communityExtraDataA00 == null) {
            throw 001.A0Q("Required value was null.");
        }
        String str = communityExtraDataA00.A07;
        String str2 = this.A02;
        JF3 jf3 = JF3.A03;
        2zL r8 = 2zL.A17;
        HqJ.A03(fbUserSession, r5, jf3, threadKey, str, str2);
        r7.get();
        Context context = communityInviteEntrypointImplementation.A00;
        String strA0j = 18m.A0j(threadKey);
        CommunityExtraData communityExtraDataA01 = ParcelableSecondaryData.A00(parcelableSecondaryData, CommunityExtraData.class, (String) null);
        if (communityExtraDataA01 == null) {
            throw 001.A0Q("Required value was null.");
        }
        HqJ.A01(context, r8, fbUserSession, threadKey, strA0j, communityExtraDataA01.A07, str2, "messenger", "channel_list", "invite_button", Fv2.A00(66));
        return true;
    }
}
