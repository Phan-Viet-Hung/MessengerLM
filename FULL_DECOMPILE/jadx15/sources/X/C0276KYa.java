package X;

import android.view.View;
import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: X.KYa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0276KYa implements ViK {
    public final /* synthetic */ I0a A00;

    public C0276KYa(I0a i0a) {
        this.A00 = i0a;
    }

    public final void EQI() {
        I0a i0a = this.A00;
        View view = ((Fragment) i0a).mView;
        if (view != null) {
            view.post(new KZN(i0a));
        }
    }
}
