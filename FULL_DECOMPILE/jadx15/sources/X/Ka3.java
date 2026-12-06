package X;

import com.facebook.messaging.blocking.GroupCreateAskToUnblockDialog;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ka3 implements Runnable {
    public static final String __redex_internal_original_name = "GroupCreateAskToUnblockDialog$handleFailure$1";
    public final /* synthetic */ Xy7 A00;
    public final /* synthetic */ GroupCreateAskToUnblockDialog A01;

    public Ka3(Xy7 xy7, GroupCreateAskToUnblockDialog groupCreateAskToUnblockDialog) {
        this.A00 = xy7;
        this.A01 = groupCreateAskToUnblockDialog;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        this.A00.Fxb();
        GroupCreateAskToUnblockDialog groupCreateAskToUnblockDialog = this.A01;
        0Jy r0 = groupCreateAskToUnblockDialog.A02;
        if (r0 == null) {
            csz.A0x("errorDialogs");
            throw 0S4.createAndThrow();
        }
        7hV r2 = (7hV) r0.get();
        0Jy r1 = groupCreateAskToUnblockDialog.A02;
        if (r1 == null) {
            csz.A0x("errorDialogs");
            throw 0S4.createAndThrow();
        }
        K1g.A00(K4g.A00(((7hV) r1.get()).A00), r2, 2132024463);
    }
}
