package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.N8b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6248N8b implements Runnable {
    public static final String __redex_internal_original_name = "MusePromoCardBodyLineRotator$tick$1";
    public final /* synthetic */ C5037Mfo A00;

    public RunnableC6248N8b(C5037Mfo c5037Mfo) {
        this.A00 = c5037Mfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        C5037Mfo c5037Mfo = this.A00;
        Function0 function0 = c5037Mfo.A03;
        if (function0 != null) {
            function0.invoke();
        }
        c5037Mfo.A01.postDelayed(this, 3000L);
    }
}
