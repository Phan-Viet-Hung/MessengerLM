package X;

import com.facebook.messaging.blocking.GroupCreateAskToUnblockDialog;
import com.facebook.user.model.User;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ka4 implements Runnable {
    public static final String __redex_internal_original_name = "GroupCreateAskToUnblockDialog$handleSuccess$1";
    public final /* synthetic */ Xy7 A00;
    public final /* synthetic */ GroupCreateAskToUnblockDialog A01;

    public Ka4(Xy7 xy7, GroupCreateAskToUnblockDialog groupCreateAskToUnblockDialog) {
        this.A00 = xy7;
        this.A01 = groupCreateAskToUnblockDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Kn8 kn8;
        this.A00.Fxb();
        GroupCreateAskToUnblockDialog groupCreateAskToUnblockDialog = this.A01;
        User user = groupCreateAskToUnblockDialog.A03;
        if (user == null || (kn8 = groupCreateAskToUnblockDialog.A01) == null) {
            return;
        }
        kn8.G1N(user);
    }
}
