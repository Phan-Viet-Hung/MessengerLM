package X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcR implements Runnable {
    public static final String __redex_internal_original_name = "GroupMemberAddModeFragment$onCreateView$1$onGroupMemberAddModeSelected$1$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ J3s A02;
    public final /* synthetic */ Boolean A03;

    public KcR(ThreadKey threadKey, J3s j3s, Boolean bool, int i) {
        this.A03 = bool;
        this.A02 = j3s;
        this.A00 = i;
        this.A01 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.A03.booleanValue()) {
            0sS.A0K("GroupMemberAddModeFragment", "Group Member Add Mode update failed for threadPk: %s", new Object[]{this.A01});
            return;
        }
        J3s j3s = this.A02;
        j3s.A03 = 2hm.A01(Integer.valueOf(this.A00));
        j3s.A1q();
    }
}
