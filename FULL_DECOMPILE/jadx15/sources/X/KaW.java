package X;

import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaW implements Runnable {
    public static final String __redex_internal_original_name = "IgnoreMessagesHandler$ignoreMessageThreadMsys$1$1";
    public final /* synthetic */ JtT A00;
    public final /* synthetic */ Boolean A01;

    @NeverInline
    public KaW(JtT jtT, Boolean bool) {
        this.A01 = bool;
        this.A00 = jtT;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue = this.A01.booleanValue();
        JtT jtT = this.A00;
        if (zBooleanValue) {
            jtT.A00();
        } else {
            jtT.A01(new Exception("Unable to ignore message"));
        }
    }
}
