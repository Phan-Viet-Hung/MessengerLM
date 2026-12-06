package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.memberlistitem.blockedmemberslistitem.BlockedMembersListItemImplementation;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KR5 implements Q9h {
    public final /* synthetic */ Fragment A00;
    public final /* synthetic */ 19I A01;
    public final /* synthetic */ CommunityExtraData A02;
    public final /* synthetic */ BlockedMembersListItemImplementation A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public KR5(Fragment fragment, 19I r2, CommunityExtraData communityExtraData, BlockedMembersListItemImplementation blockedMembersListItemImplementation, String str, String str2) {
        this.A03 = blockedMembersListItemImplementation;
        this.A02 = communityExtraData;
        this.A05 = str;
        this.A04 = str2;
        this.A00 = fragment;
        this.A01 = r2;
    }

    public final void onClick(View view) {
        BlockedMembersListItemImplementation blockedMembersListItemImplementation = this.A03;
        K21 k21 = (K21) 19I.A0F(this.A01);
        CommunityExtraData communityExtraData = this.A02;
        String str = this.A05;
        String str2 = this.A04;
        csz.A0p(str2);
        LifecycleOwner viewLifecycleOwner = this.A00.getViewLifecycleOwner();
        String str3 = communityExtraData.A07;
        long j = Long.parseLong(str3);
        long j2 = Long.parseLong(str);
        long j3 = Long.parseLong(str2);
        long j4 = communityExtraData.A00;
        k21.A08((ParcelableSecondaryData) null, (Long) null, 1, j, j2, j3, j4, false, false).observe(viewLifecycleOwner, new KBR(blockedMembersListItemImplementation, str));
        HqC.A0W(blockedMembersListItemImplementation.A03).A03(blockedMembersListItemImplementation.A02, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, String.valueOf(j4), str3, (String) null, (String) null, "unblock_button", "blocked_list", "community_admin_unblock_members", "community_member_list", (String) null, (java.util.Map) null));
    }
}
