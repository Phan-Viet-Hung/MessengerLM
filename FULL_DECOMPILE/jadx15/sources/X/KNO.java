package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.publicchats.join.ChannelNotificationGroupInviteFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNO implements InterfaceC0779KpU {
    public final /* synthetic */ ChannelNotificationGroupInviteFragment A00;

    public KNO(ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment) {
        this.A00 = channelNotificationGroupInviteFragment;
    }

    @Override // X.InterfaceC0779KpU
    public void EUD() {
        ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment = this.A00;
        5v9[] r0 = ChannelNotificationGroupInviteFragment.A06;
        19I.A0H(channelNotificationGroupInviteFragment.A03);
        K28.A00(((BaseMigBottomSheetDialogFragment) channelNotificationGroupInviteFragment).fbUserSession);
        19I.A0H(channelNotificationGroupInviteFragment.A04);
        HqF.A0v(channelNotificationGroupInviteFragment);
    }

    @Override // X.InterfaceC0779KpU
    public void EkY(String str) {
        ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment = this.A00;
        5v9[] r0 = ChannelNotificationGroupInviteFragment.A06;
        19I.A0H(channelNotificationGroupInviteFragment.A03);
        K28.A01(((BaseMigBottomSheetDialogFragment) channelNotificationGroupInviteFragment).fbUserSession);
        ((Bpk) 19I.A0F(channelNotificationGroupInviteFragment.A02)).A09(channelNotificationGroupInviteFragment.A25());
        channelNotificationGroupInviteFragment.A27();
        String strA03 = ChannelNotificationGroupInviteFragment.A03(channelNotificationGroupInviteFragment);
        HqW hqWA02 = HqW.A02(channelNotificationGroupInviteFragment, 163);
        HqW hqWA03 = HqW.A02(channelNotificationGroupInviteFragment, 164);
        InterfaceC0653KnS interfaceC0653KnS = (InterfaceC0653KnS) 190.A03(115574);
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) channelNotificationGroupInviteFragment).fbUserSession;
        JF0 jf0 = channelNotificationGroupInviteFragment.A25().A04;
        csz.A0a(jf0);
        interfaceC0653KnS.E81(fbUserSession, jf0, str, strA03, null, null).observe(channelNotificationGroupInviteFragment, new KBS(channelNotificationGroupInviteFragment, str, hqWA02, hqWA03));
    }

    @Override // X.InterfaceC0779KpU
    public void F0x(Context context) {
        csz.A0n(context);
        ChannelNotificationGroupInviteFragment.A05(context, this.A00);
    }
}
