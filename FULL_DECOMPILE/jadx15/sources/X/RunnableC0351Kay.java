package X;

import java.util.List;

/* JADX INFO: renamed from: X.Kay, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0351Kay implements Runnable {
    public static final String __redex_internal_original_name = "ThreadDetailsOpenFirstPageLoader$scheduleTimeout$backstop$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ HtQ A01;

    public RunnableC0351Kay(HtQ htQ, int i) {
        this.A01 = htQ;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HtQ.A00(JEW.A06, this.A01, (List) null, this.A00, true, false);
    }
}
