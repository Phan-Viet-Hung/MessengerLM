package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N0E implements Sce {
    public final /* synthetic */ Function1 A00;
    public final /* synthetic */ 5xQ A01;

    public N0E(Function1 function1, 5xQ r2) {
        this.A00 = function1;
        this.A01 = r2;
    }

    public void F2L(java.util.Map map) {
        boolean zA1W = 001.A1W(map.get("android.permission.RECORD_AUDIO"), R5F.A02);
        Function1 function1 = this.A00;
        Boolean boolValueOf = Boolean.valueOf(zA1W);
        function1.invoke(boolValueOf);
        this.A01.resumeWith(boolValueOf);
    }
}
