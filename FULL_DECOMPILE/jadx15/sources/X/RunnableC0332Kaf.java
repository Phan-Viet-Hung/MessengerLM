package X;

import com.facebook.messaging.montage.msys.plugins.threadsettings.MontageThreadSettingsData;
import com.facebook.user.model.User;

/* JADX INFO: renamed from: X.Kaf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0332Kaf implements Runnable {
    public static final String __redex_internal_original_name = "MontageThreadSettingsData$onThreadUpdated$1";
    public final /* synthetic */ MontageThreadSettingsData A00;
    public final /* synthetic */ User A01;

    public RunnableC0332Kaf(MontageThreadSettingsData montageThreadSettingsData, User user) {
        this.A01 = user;
        this.A00 = montageThreadSettingsData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strA11;
        User user = this.A01;
        if (user == null || (strA11 = user.A18) == null) {
            strA11 = 4HW.A11(this.A00.A03);
        }
        MontageThreadSettingsData montageThreadSettingsData = this.A00;
        montageThreadSettingsData.A04.A01(0BX.A01(((2jA) 19I.A0F(montageThreadSettingsData.A01)).A01(strA11)), "montage");
    }
}
