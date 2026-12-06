package X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.invitelink.CommunityMessagingInviteLinkJoinBottomSheetFragment;
import com.facebook.messaging.communitymessaging.invitelink.joinv2.graphqlfetcher.JoinSheetCommunityDataGraphQlFetcher;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.google.common.util.concurrent.SettableFuture;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbU implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMessagingJoinFlowHandler$initiateJoinFlowWithData$1";
    public final /* synthetic */ K5M A00;
    public final /* synthetic */ CommunityMessagingInviteLinkData A01;
    public final /* synthetic */ SettableFuture A02;

    public KbU(K5M k5m, CommunityMessagingInviteLinkData communityMessagingInviteLinkData, SettableFuture settableFuture) {
        this.A02 = settableFuture;
        this.A00 = k5m;
        this.A01 = communityMessagingInviteLinkData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JoinSheetCommunityDataGraphQlFetcher.JoinSheetGraphQlCommunityData joinSheetGraphQlCommunityData = (JoinSheetCommunityDataGraphQlFetcher.JoinSheetGraphQlCommunityData) this.A02.get();
        if (joinSheetGraphQlCommunityData != null) {
            K5M k5m = this.A00;
            Parcelable parcelable = this.A01;
            InterfaceC0773KpO interfaceC0773KpO = k5m.A0D;
            Parcelable parcelable2 = k5m.A0G;
            String str = k5m.A0H;
            Serializable serializable = k5m.A02;
            CommunityMessagingInviteLinkJoinBottomSheetFragment communityMessagingInviteLinkJoinBottomSheetFragment = new CommunityMessagingInviteLinkJoinBottomSheetFragment();
            Bundle bundleA06 = 001.A06();
            bundleA06.putParcelable("arg_invite_link_data", parcelable);
            0Da.A02(bundleA06, joinSheetGraphQlCommunityData, "arg_join_sheet_graph_ql_data");
            bundleA06.putParcelable("arg_entrypoint", parcelable2);
            bundleA06.putString("arg_entrypoint_logging", str);
            bundleA06.putSerializable("arg_invite_send_source", serializable);
            communityMessagingInviteLinkJoinBottomSheetFragment.A01 = interfaceC0773KpO;
            communityMessagingInviteLinkJoinBottomSheetFragment.setArguments(bundleA06);
            0YG r2 = k5m.A01;
            csz.A0n(r2);
            if (08o.A01(r2) && r2.A0a("CommunityMessagingInviteLinkJoinBottomSheetFragment") == null) {
                communityMessagingInviteLinkJoinBottomSheetFragment.A1L(r2, "CommunityMessagingInviteLinkJoinBottomSheetFragment");
            }
        }
    }
}
