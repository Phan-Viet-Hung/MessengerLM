package X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.threadsettings2.activity.ThreadSettingsActivity;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPJ implements InterfaceC0756Kp7 {
    public final /* synthetic */ ThreadSettingsActivity A00;

    public KPJ(ThreadSettingsActivity threadSettingsActivity) {
        this.A00 = threadSettingsActivity;
    }

    @Override // X.InterfaceC0756Kp7
    public void FBM(int i, Bundle bundle) {
        Intent intentA0D = 4HW.A0D();
        if (bundle != null) {
            intentA0D.putExtras(bundle);
        }
        ThreadSettingsActivity threadSettingsActivity = this.A00;
        if (!0jl.A03(threadSettingsActivity, intentA0D, i)) {
            threadSettingsActivity.setResult(0);
        }
        threadSettingsActivity.finish();
    }

    @Override // X.InterfaceC0756Kp7
    public void FEB() {
        this.A00.finish();
    }
}
