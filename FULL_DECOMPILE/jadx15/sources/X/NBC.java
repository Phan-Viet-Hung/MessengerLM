package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBC implements Runnable {
    public static final String __redex_internal_original_name = "CallsSearchRootComponent$Companion$loadAndGroupCallLogs$1$onSuccess$1";
    public final /* synthetic */ 2Vu A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ List A02;

    public NBC(2Vu r1, 2Vu r2, List list) {
        this.A00 = r1;
        this.A02 = list;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A02(this.A02);
        this.A01.A02(EnumC4060MAf.SUCCEEDED);
    }
}
