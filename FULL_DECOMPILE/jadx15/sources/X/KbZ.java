package X;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbZ implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMessagingReceiver$showDeclineToast$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 19I A01;
    public final /* synthetic */ boolean A02;

    public KbZ(Context context, 19I r2, boolean z) {
        this.A02 = z;
        this.A00 = context;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((7tO) 19I.A0F(this.A01)).A02(new A2j(this.A00.getString(this.A02 ? 2132021147 : 2132021146)));
    }
}
