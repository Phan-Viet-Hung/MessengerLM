package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.KZy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0325KZy implements Runnable {
    public static final String __redex_internal_original_name = "MetaAiSearchBarComponent$render$3$1$newRunnable$1";
    public final /* synthetic */ GQS A00;
    public final /* synthetic */ String A01;

    public RunnableC0325KZy(GQS gqs, String str) {
        this.A00 = gqs;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Function1 function1 = this.A00.A05;
        if (function1 != null) {
            function1.invoke(this.A01);
        }
    }
}
