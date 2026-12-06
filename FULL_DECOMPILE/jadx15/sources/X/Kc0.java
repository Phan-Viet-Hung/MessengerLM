package X;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kc0 implements Runnable {
    public static final String __redex_internal_original_name = "SpectraAddContactsFragment$showCancelResultSnackbar$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ J3U A01;
    public final /* synthetic */ boolean A02;

    public Kc0(View view, J3U j3u, boolean z) {
        this.A01 = j3u;
        this.A02 = z;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        J3U j3u = this.A01;
        if (!j3u.isAdded() || j3u.isStateSaved()) {
            return;
        }
        HqC.A0o(j3u.A02).A04(this.A00, 18m.A0H(), Fv4.A0m(j3u, this.A02 ? 2132038213 : 2132038214));
    }
}
