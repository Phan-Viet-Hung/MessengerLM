package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.adminactions.mutedmemberbanner.MutedMemberBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.adminactions.promotetomoderatorinvitationbanner.PromoteToModeratorInvitationBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitymessagingdisabling.communitymessagingdisablingbanner.CommunityMessagingDisablingBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitymessagingdisabling.communitymessagingdisablingbottomsheet.CommunityMessagingDisablingBottomSheetDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRO implements HnX {
    public final int $t;
    public final Object A00;

    public KRO(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public void EZm(View view) {
    }

    public void ExP(View view) {
        if (1 - this.$t == 0) {
            PromoteToModeratorInvitationBannerImplementation promoteToModeratorInvitationBannerImplementation = (PromoteToModeratorInvitationBannerImplementation) this.A00;
            ThreadKey threadKey = promoteToModeratorInvitationBannerImplementation.A08.A00;
            if (threadKey != null) {
                MutableLiveData mutableLiveDataA03 = ((K21) 19I.A0F(promoteToModeratorInvitationBannerImplementation.A06)).A03(promoteToModeratorInvitationBannerImplementation.A00, 2, threadKey.A12());
                promoteToModeratorInvitationBannerImplementation.A03 = mutableLiveDataA03;
                KBh.A01(promoteToModeratorInvitationBannerImplementation.A01, mutableLiveDataA03, view, promoteToModeratorInvitationBannerImplementation, 23);
            }
        }
    }

    public void F3z(View view) {
        switch (this.$t) {
            case 0:
                190.A03(115577);
                MutedMemberBannerImplementation mutedMemberBannerImplementation = (MutedMemberBannerImplementation) this.A00;
                H93.A00(mutedMemberBannerImplementation.A04, mutedMemberBannerImplementation.A02);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                PromoteToModeratorInvitationBannerImplementation promoteToModeratorInvitationBannerImplementation = (PromoteToModeratorInvitationBannerImplementation) this.A00;
                ThreadKey threadKey = promoteToModeratorInvitationBannerImplementation.A08.A00;
                if (threadKey != null) {
                    ((K21) 19I.A0F(promoteToModeratorInvitationBannerImplementation.A06)).A03(promoteToModeratorInvitationBannerImplementation.A00, 3, threadKey.A12());
                }
                promoteToModeratorInvitationBannerImplementation.A07.EPi("cm_channel_list_moderator_invite_banner");
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                CommunityMessagingDisablingBannerImplementation communityMessagingDisablingBannerImplementation = (CommunityMessagingDisablingBannerImplementation) this.A00;
                HqC.A0W(communityMessagingDisablingBannerImplementation.A06).A03(communityMessagingDisablingBannerImplementation.A04, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, communityMessagingDisablingBannerImplementation.A0B, communityMessagingDisablingBannerImplementation.A0D, (String) null, (String) null, "learn_more_button", "cm_offboarding_channel_list_banner", (String) null, "channel_list", (String) null, (java.util.Map) null));
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                String str = communityMessagingDisablingBannerImplementation.A0B;
                String str2 = communityMessagingDisablingBannerImplementation.A0D;
                String str3 = communityMessagingDisablingBannerImplementation.A0C;
                Bundle bundleA06 = 001.A06();
                bundleA06.putString("COMMUNITY_ID", str);
                bundleA06.putString("GROUP_ID", str2);
                bundleA06.putString("DISABLE_DATE", str3);
                CommunityMessagingDisablingBottomSheetDialogFragment communityMessagingDisablingBottomSheetDialogFragment = new CommunityMessagingDisablingBottomSheetDialogFragment();
                communityMessagingDisablingBottomSheetDialogFragment.setArguments(bundleA06);
                0YG r1 = communityMessagingDisablingBannerImplementation.A01;
                csz.A0n(r1);
                if (08o.A01(r1)) {
                    communityMessagingDisablingBottomSheetDialogFragment.A1L(r1, "CommunityMessagingDisablingBottomSheetDialogFragment");
                }
                break;
            default:
                View.OnClickListener onClickListener = ((Ins) this.A00).A01;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                break;
        }
    }
}
