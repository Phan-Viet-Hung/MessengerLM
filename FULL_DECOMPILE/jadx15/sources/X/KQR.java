package X;

import android.view.View;
import com.facebook.messaging.communitymessaging.block.plugins.core.groupmemberdata.CommunityGroupMemberDataProviderImplementation;
import com.facebook.user.model.User;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQR implements InterfaceC0696Ko9 {
    public final /* synthetic */ CommunityGroupMemberDataProviderImplementation A00;

    public KQR(CommunityGroupMemberDataProviderImplementation communityGroupMemberDataProviderImplementation) {
        this.A00 = communityGroupMemberDataProviderImplementation;
    }

    @Override // X.InterfaceC0696Ko9
    public final void ETO(View view, User user) {
        this.A00.A09.A00(view, user);
    }
}
