package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Kbx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0376Kbx implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSettingsLiveData$applyFacebookContentResultIfCurrent$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ HtJ A01;
    public final /* synthetic */ Function0 A02;

    public RunnableC0376Kbx(HtJ htJ, Function0 function0, int i) {
        this.A01 = htJ;
        this.A00 = i;
        this.A02 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zA0q;
        HtJ htJ = this.A01;
        if (htJ.hasActiveObservers()) {
            Jrb jrb = htJ.A0P;
            int i = this.A00;
            Function0 function0 = this.A02;
            synchronized (jrb) {
                zA0q = 002.A0q(i, jrb.A00);
            }
            if (zA0q) {
                function0.invoke();
            }
        }
    }
}
