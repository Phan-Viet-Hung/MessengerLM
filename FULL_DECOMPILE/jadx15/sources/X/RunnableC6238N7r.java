package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.N7r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6238N7r implements Runnable {
    public static final String __redex_internal_original_name = "FDSSearchBar$QueryChangedRunnable";
    public MXL A00;
    public Function1 A01;

    @Override // java.lang.Runnable
    public void run() {
        Function1 function1 = this.A01;
        if (function1 != null) {
            function1.invoke(this.A00.A00);
        }
    }
}
