package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLO extends Vuw implements Function0 {
    public final /* synthetic */ float $chipHeight;
    public final /* synthetic */ int $cornerRadiusPx;
    public final /* synthetic */ float $gap;
    public final /* synthetic */ float $padding;
    public final /* synthetic */ int $selectedBackground;
    public final /* synthetic */ MBK $surface;
    public final /* synthetic */ int $unselectedBackground;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLO(MBK mbk, float f, float f2, float f3, int i, int i2, int i3) {
        super(0);
        this.$surface = mbk;
        this.$selectedBackground = i;
        this.$unselectedBackground = i2;
        this.$cornerRadiusPx = i3;
        this.$chipHeight = f;
        this.$padding = f2;
        this.$gap = f3;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        MBK mbk = this.$surface;
        int i = this.$selectedBackground;
        int i2 = this.$unselectedBackground;
        int i3 = this.$cornerRadiusPx;
        float f = this.$chipHeight;
        float f2 = this.$padding;
        float f3 = this.$gap;
        csz.A0n(mbk);
        C4333MLe c4333MLe = new C4333MLe();
        c4333MLe.A06 = mbk;
        c4333MLe.A04 = i;
        c4333MLe.A05 = i2;
        c4333MLe.A03 = i3;
        c4333MLe.A00 = f;
        c4333MLe.A02 = f2;
        c4333MLe.A01 = f3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4333MLe;
    }
}
