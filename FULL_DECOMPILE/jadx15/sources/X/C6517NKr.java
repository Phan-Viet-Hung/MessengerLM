package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NKr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6517NKr extends Vuw implements Function0 {
    public final /* synthetic */ float $blurPx;
    public final /* synthetic */ float $cornerRadiusPx;
    public final /* synthetic */ float $offsetYPx;
    public final /* synthetic */ C2855Ljf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6517NKr(C2855Ljf c2855Ljf, float f, float f2, float f3) {
        super(0);
        this.this$0 = c2855Ljf;
        this.$offsetYPx = f;
        this.$blurPx = f2;
        this.$cornerRadiusPx = f3;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        int i = this.this$0.A02;
        float f = this.$offsetYPx;
        float f2 = this.$blurPx;
        float f3 = this.$cornerRadiusPx;
        LAO lao = new LAO();
        lao.A04 = i;
        lao.A02 = f;
        lao.A00 = f3;
        lao.A03 = f2 / 2.0f;
        lao.A01 = f2 * 1.5f;
        lao.A05 = AbstractC1600L6t.A0E();
        lao.A06 = AbstractC1600L6t.A0G();
        lao.A07 = QJa.A00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lao;
    }
}
