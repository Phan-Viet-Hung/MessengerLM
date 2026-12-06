package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBB implements Runnable {
    public static final String __redex_internal_original_name = "CallLogBottomSheetContentComponentKt$useCallDetailsReadState$1$publish$notifyTerminal$1";
    public final /* synthetic */ MBH A00;
    public final /* synthetic */ Function0 A01;
    public final /* synthetic */ Function1 A02;

    public NBB(MBH mbh, Function0 function0, Function1 function1) {
        this.A01 = function0;
        this.A02 = function1;
        this.A00 = mbh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.invoke();
        this.A02.invoke(this.A00);
    }
}
