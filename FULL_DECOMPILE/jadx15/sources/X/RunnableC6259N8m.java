package X;

import com.facebook.litho.LithoView;

/* JADX INFO: renamed from: X.N8m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6259N8m implements Runnable {
    public static final String __redex_internal_original_name = "NoteViewerConsumptionFragment$onFragmentCreate$4$1";
    public final /* synthetic */ L9j A00;

    public RunnableC6259N8m(L9j l9j) {
        this.A00 = l9j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        L9j l9j = this.A00;
        LithoView lithoView = l9j.A06;
        if (lithoView != null) {
            ViewOnClickListenerC5443Mpy.A00(lithoView, l9j, 29);
        }
    }
}
