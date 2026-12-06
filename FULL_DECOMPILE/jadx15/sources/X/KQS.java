package X;

import android.view.View;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation;
import com.facebook.user.model.User;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQS implements InterfaceC0696Ko9 {
    public final /* synthetic */ ThreadSummaryGroupMemberDataProviderImplementation A00;

    public KQS(ThreadSummaryGroupMemberDataProviderImplementation threadSummaryGroupMemberDataProviderImplementation) {
        this.A00 = threadSummaryGroupMemberDataProviderImplementation;
    }

    @Override // X.InterfaceC0696Ko9
    public final void ETO(View view, User user) {
        this.A00.A0B.A00(view, user);
    }
}
