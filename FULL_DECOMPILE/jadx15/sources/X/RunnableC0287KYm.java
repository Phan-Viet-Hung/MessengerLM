package X;

import android.content.Context;

/* JADX INFO: renamed from: X.KYm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0287KYm implements Runnable {
    public static final String __redex_internal_original_name = "AppIconSettingFragment$benefitsListener$1$onActiveBenefitsUpdated$1";
    public final /* synthetic */ J3N A00;

    public RunnableC0287KYm(J3N j3n) {
        this.A00 = j3n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        J3N j3n = this.A00;
        j3n.A1q();
        if (!j3n.A03) {
            j3n.A03 = true;
            return;
        }
        Context context = j3n.getContext();
        if (context == null || Fv8.A0F(j3n, j3n.A06) == null) {
            return;
        }
        AbstractC4968Mec.A00(context);
    }
}
