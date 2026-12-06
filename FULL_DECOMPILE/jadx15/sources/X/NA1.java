package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NA1 implements Runnable {
    public static final String __redex_internal_original_name = "FDSSearchBar$render$postBlurCheck$1$blurCheck$1";
    public final /* synthetic */ 1R5 A00;
    public final /* synthetic */ Function1 A01;

    public NA1(1R5 r1, Function1 function1) {
        this.A01 = function1;
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.invoke(this.A00);
    }
}
