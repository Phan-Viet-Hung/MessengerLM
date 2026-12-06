package X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.KZx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0324KZx implements Runnable {
    public static final String __redex_internal_original_name = "MetaAiDigestLoader$start$criticalPathTask$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ JRN A01;

    @NeverInline
    public RunnableC0324KZx(Context context, JRN jrn) {
        this.A01 = jrn;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JRN jrn = this.A01;
        jrn.A05.set(HqR.A01(this.A00, jrn, (5Bx) null, 1EX.A08(), 2));
    }
}
