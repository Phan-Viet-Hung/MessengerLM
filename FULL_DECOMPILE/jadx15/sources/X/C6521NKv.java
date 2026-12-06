package X;

import android.net.Uri;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6521NKv extends Vuw implements Function0 {
    public final /* synthetic */ float $cardHeight;
    public final /* synthetic */ float $cardWidth;
    public final /* synthetic */ boolean $shouldLoadBackground;
    public final /* synthetic */ C3368Lrw this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6521NKv(C3368Lrw c3368Lrw, float f, float f2, boolean z) {
        super(0);
        this.this$0 = c3368Lrw;
        this.$cardHeight = f;
        this.$cardWidth = f2;
        this.$shouldLoadBackground = z;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        java.util.Map mapA0N;
        C3368Lrw c3368Lrw = this.this$0;
        long j = C3368Lrw.A05;
        Uri uriA04 = 09E.A04(c3368Lrw.A01.A0K);
        C6403NEb c6403NEb = this.this$0.A00;
        if (c6403NEb == null || (mapA0N = c6403NEb.A0V) == null) {
            mapA0N = 4NS.A0N();
        }
        Fqo fqoA03 = 8f3.A03(uriA04, 4NS.A0B(4NS.A0B(mapA0N, AbstractC4576MVb.A00), 39C.A04("meta_ai_max_width", Float.valueOf(this.$cardWidth), 02y.A00("meta_ai_max_height", Float.valueOf(this.$cardHeight)))));
        if (this.$shouldLoadBackground) {
            return fqoA03;
        }
        return null;
    }
}
