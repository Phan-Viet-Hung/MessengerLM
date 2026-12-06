package X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.Community;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaK implements Runnable {
    public static final String __redex_internal_original_name = "RequestToJoinDialogUtils$fetchMemberRequestCount$1$onResult$1";
    public final /* synthetic */ JoQ A00;
    public final /* synthetic */ boolean A01;

    public KaK(JoQ joQ, boolean z) {
        this.A00 = joQ;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        JoQ joQ = this.A00;
        LiveData liveDataA01 = ((Ju0) 1DJ.A06(joQ.A03, 115204)).A01(joQ.A00);
        boolean z = this.A01;
        Community community = (Community) liveDataA01.getValue();
        int i = community != null ? community.A0B : 0;
        K3y k3yA0a = HqC.A0a(joQ.A07);
        FbUserSession fbUserSession = joQ.A03;
        String strValueOf = String.valueOf(joQ.A00);
        String str3 = joQ.A09;
        csz.A0q(fbUserSession, 0);
        K3q k3qA0W = HqC.A0W(k3yA0a.A00);
        if (z) {
            str = "approve_all_button";
            str2 = "approve_all_initiated";
        } else {
            str = "decline_all_button";
            str2 = "decline_all_initiated";
        }
        k3qA0W.A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strValueOf, str3, (String) null, (String) null, str, "manage_members_requests_menu", str2, "member_requests", (String) null, (java.util.Map) null));
        19I.A0H(joQ.A04);
        Context context = joQ.A01;
        HvU hvUA03 = 7lj.A03(context, joQ.A08);
        hvUA03.A0O(4HX.A0i(context.getResources(), i, z ? 2131886105 : 2131886167));
        HqB.A0n(context, hvUA03, z ? 2132027773 : 2132027774);
        hvUA03.A0G(new K6e(0, joQ, z), z ? 2132019040 : 2132022301);
        hvUA03.A0F(K7b.A00, 2132021413);
        Fv4.A12(hvUA03);
    }
}
