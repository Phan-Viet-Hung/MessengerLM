package X;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaX implements Runnable {
    public static final String __redex_internal_original_name = "FoldersFragment$onFragmentCreate$5$notifyChanged$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 1oU A01;

    public KaX(Context context, 1oU r2) {
        this.A01 = r2;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        1oU r1 = this.A01;
        if (r1.isAdded()) {
            1oU.A06(this.A00, r1);
            1oU.A0F(r1, false);
        }
    }
}
