package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6505NKe extends Vuw implements Function0 {
    public final /* synthetic */ boolean $shouldSuppress;
    public final /* synthetic */ boolean $suppressMicPermissionPromptAtStart;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6505NKe(boolean z, boolean z2) {
        super(0);
        this.$shouldSuppress = z;
        this.$suppressMicPermissionPromptAtStart = z2;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0009  */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        if (!this.$shouldSuppress) {
            z = this.$suppressMicPermissionPromptAtStart;
        }
        return Boolean.valueOf(z);
    }
}
