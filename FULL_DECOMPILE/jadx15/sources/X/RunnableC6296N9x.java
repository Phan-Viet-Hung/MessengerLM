package X;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: X.N9x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6296N9x implements Runnable {
    public static final String __redex_internal_original_name = "PerfOverlayController$addPerfMetric$1";
    public final /* synthetic */ 87f A00;
    public final /* synthetic */ 3NL A01;

    public RunnableC6296N9x(87f r1, 3NL r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3873M1f c3873M1f;
        87f r0 = this.A00;
        87f.A00(r0);
        WeakReference weakReference = r0.A00;
        if (weakReference == null || (c3873M1f = (C3873M1f) weakReference.get()) == null) {
            return;
        }
        String str = this.A01.A01;
        csz.A0n(str);
        if (c3873M1f.A00.get(str) == null) {
            C3873M1f.A02(c3873M1f, str, "");
        }
    }
}
