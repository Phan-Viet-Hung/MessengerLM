package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Kku, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0577Kku extends Vuw implements Function0 {
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ boolean $success;
    public final /* synthetic */ String $tId;
    public final /* synthetic */ I0e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0577Kku(I0e i0e, String str, boolean z, boolean z2) {
        super(0);
        this.$success = z;
        this.$enabled = z2;
        this.this$0 = i0e;
        this.$tId = str;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z = this.$success;
        boolean zA0o = this.$enabled;
        if (!z) {
            zA0o = 002.A0o(zA0o ? 1 : 0);
        }
        this.this$0.A02 = zA0o;
        String str = this.$tId;
        ConcurrentHashMap concurrentHashMap = BqB.A00;
        csz.A0q(str, 0);
        18l.A1R(str, concurrentHashMap, zA0o);
        this.this$0.A07 = false;
        if (!this.$success) {
            BqB.A01();
        }
        I0e i0e = this.this$0;
        if (i0e.isAdded()) {
            I0e.A01(i0e);
        }
        return Unit.INSTANCE;
    }
}
