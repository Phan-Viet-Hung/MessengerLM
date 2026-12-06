package X;

import android.view.View;
import com.facebook.messaging.communitymessaging.block.plugins.core.graphqlthreadmemberdata.CommunityBlockThreadMemberGraphQLDataSource;
import com.facebook.user.model.User;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQQ implements InterfaceC0696Ko9 {
    public final /* synthetic */ CommunityBlockThreadMemberGraphQLDataSource A00;

    public KQQ(CommunityBlockThreadMemberGraphQLDataSource communityBlockThreadMemberGraphQLDataSource) {
        this.A00 = communityBlockThreadMemberGraphQLDataSource;
    }

    @Override // X.InterfaceC0696Ko9
    public final void ETO(View view, User user) {
        this.A00.A0D.A00(view, user);
    }
}
