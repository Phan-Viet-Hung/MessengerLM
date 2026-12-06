package X;

import android.content.Context;
import com.facebook.messaging.groups.invitelink.join.BaseGroupInviteLinkJoinFragment;
import com.facebook.messaging.groups.invitelink.join.GroupInviteLinkJoinFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNN implements InterfaceC0779KpU {
    public final /* synthetic */ GroupInviteLinkJoinFragment A00;

    public KNN(GroupInviteLinkJoinFragment groupInviteLinkJoinFragment) {
        this.A00 = groupInviteLinkJoinFragment;
    }

    @Override // X.InterfaceC0779KpU
    public void EUD() {
        GroupInviteLinkJoinFragment groupInviteLinkJoinFragment = this.A00;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        19I.A0H(groupInviteLinkJoinFragment.A05);
        K28.A00(((BaseMigBottomSheetDialogFragment) groupInviteLinkJoinFragment).fbUserSession);
        19I.A0H(groupInviteLinkJoinFragment.A03);
        HqF.A0v(groupInviteLinkJoinFragment);
    }

    @Override // X.InterfaceC0779KpU
    public void EkY(String str) {
        GroupInviteLinkJoinFragment groupInviteLinkJoinFragment = this.A00;
        InterfaceC0787Kpc interfaceC0787Kpc = ((BaseGroupInviteLinkJoinFragment) groupInviteLinkJoinFragment).A01;
        if (interfaceC0787Kpc != null) {
            interfaceC0787Kpc.EkZ();
        }
        19I.A0H(groupInviteLinkJoinFragment.A05);
        K28.A01(((BaseMigBottomSheetDialogFragment) groupInviteLinkJoinFragment).fbUserSession);
        ((Bpk) 19I.A0F(groupInviteLinkJoinFragment.A04)).A09(groupInviteLinkJoinFragment.A25());
        GroupInviteLinkJoinFragment.A06(groupInviteLinkJoinFragment, str);
    }

    @Override // X.InterfaceC0779KpU
    public void F0x(Context context) {
        csz.A0n(context);
        GroupInviteLinkJoinFragment.A05(context, this.A00);
    }
}
