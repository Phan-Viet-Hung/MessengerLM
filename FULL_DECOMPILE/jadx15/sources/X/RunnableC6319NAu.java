package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NAu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6319NAu implements Runnable {
    public static final String __redex_internal_original_name = "QuotaToastUiController$renderToast$dismissRunnable$1";
    public final /* synthetic */ C5282Ml9 A00;
    public final /* synthetic */ Function1 A01;

    public RunnableC6319NAu(C5282Ml9 c5282Ml9, Function1 function1) {
        this.A00 = c5282Ml9;
        this.A01 = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5282Ml9.A02(this.A00);
        18l.A1V(true, this.A01);
    }
}
