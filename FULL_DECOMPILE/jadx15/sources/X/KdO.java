package X;

import com.facebook.messaging.publicchats.join.ChannelNotificationGroupInviteFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class KdO implements 5Vb, InterfaceC0640KnF {
    public final /* synthetic */ ChannelNotificationGroupInviteFragment A00;

    public KdO(ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment) {
        this.A00 = channelNotificationGroupInviteFragment;
    }

    @Override // X.InterfaceC0640KnF
    public final void ETK() {
        ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment = this.A00;
        5v9[] r0 = ChannelNotificationGroupInviteFragment.A06;
        19I.A0H(channelNotificationGroupInviteFragment.A03);
        K28.A00(((BaseMigBottomSheetDialogFragment) channelNotificationGroupInviteFragment).fbUserSession);
        19I.A0H(channelNotificationGroupInviteFragment.A04);
        HqF.A0v(channelNotificationGroupInviteFragment);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC0640KnF) && (obj instanceof 5Vb)) {
            return 5Vb.A00(obj, getFunctionDelegate());
        }
        return false;
    }

    public final 0V4 getFunctionDelegate() {
        return new ct3(0, this.A00, ChannelNotificationGroupInviteFragment.class, "onPublicChatsBottomSheetCloseButtonClicked", "onPublicChatsBottomSheetCloseButtonClicked()V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
