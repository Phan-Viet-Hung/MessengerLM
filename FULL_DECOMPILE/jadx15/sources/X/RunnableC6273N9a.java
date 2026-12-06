package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.N9a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6273N9a implements Runnable {
    public static final String __redex_internal_original_name = "DeterministicThreadFragment$onViewCreated$6";
    public final /* synthetic */ C4015M8m A00;

    public RunnableC6273N9a(C4015M8m c4015M8m) {
        this.A00 = c4015M8m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Function1 function1;
        C4015M8m c4015M8m = this.A00;
        if (!c4015M8m.isAdded() || AbstractC1601L6u.A1Y(c4015M8m) || (function1 = ((N0N) c4015M8m.A0D()).A01) == null) {
            return;
        }
        function1.invoke(C6612NOj.A03(c4015M8m, 37));
    }
}
