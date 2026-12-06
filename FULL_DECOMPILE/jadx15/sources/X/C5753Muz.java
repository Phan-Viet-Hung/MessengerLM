package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: X.Muz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5753Muz implements InterfaceC6723NSr {
    public final /* synthetic */ C3823LzL A00;

    public C5753Muz(C3823LzL c3823LzL) {
        this.A00 = c3823LzL;
    }

    @Override // X.InterfaceC6723NSr
    public void FGR() {
        C3823LzL c3823LzL = this.A00;
        Bundle bundle = ((Fragment) c3823LzL).mArguments;
        if (bundle == null || !bundle.getBoolean(4HV.A00(232)) || c3823LzL.A00) {
            return;
        }
        c3823LzL.A00 = true;
        C3822LzK c3822LzK = ((4xl) c3823LzL).A02;
        if (c3822LzK != null) {
            c3822LzK.A02(7HZ.A0A);
        }
    }

    @Override // X.InterfaceC6723NSr
    public void onBackPressed() {
        this.A00.A02.ErQ();
    }
}
