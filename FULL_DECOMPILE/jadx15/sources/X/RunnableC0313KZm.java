package X;

import com.facebook.messaging.wellbeing.selfremediation.block.user.bottomsheet.BlockUserBottomSheetFragment;

/* JADX INFO: renamed from: X.KZm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0313KZm implements Runnable {
    public static final String __redex_internal_original_name = "BlockUserBottomSheetPresenter$handleSuccess$1";
    public final /* synthetic */ K5Y A00;

    public RunnableC0313KZm(K5Y k5y) {
        this.A00 = k5y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BlockUserBottomSheetFragment blockUserBottomSheetFragment = this.A00.A0R;
        if (blockUserBottomSheetFragment != null) {
            blockUserBottomSheetFragment.A1O();
        }
    }
}
