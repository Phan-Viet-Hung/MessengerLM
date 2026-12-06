package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NL7 extends Vuw implements Function0 {
    public final /* synthetic */ int $line;
    public final /* synthetic */ float $radius;
    public final /* synthetic */ int $stroke;
    public final /* synthetic */ int $surface;
    public final /* synthetic */ C3274LqQ this$0;
    public final /* synthetic */ C6002MzC this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NL7(C3274LqQ c3274LqQ, C6002MzC c6002MzC, float f, int i, int i2, int i3) {
        super(0);
        this.this$0 = c3274LqQ;
        this.this$1 = c6002MzC;
        this.$radius = f;
        this.$surface = i;
        this.$stroke = i2;
        this.$line = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.this$0.A00.A02 != MBP.OUTLINED) {
            return 2QY.A02(2BO.A0B, (5Dq) null, this.this$1.A01, this.$radius);
        }
        9A6 r4 = Fv6.A0j();
        int i = this.$surface;
        float f = this.$radius;
        int i2 = this.$stroke;
        int i3 = this.$line;
        r4.setColor(i);
        r4.setCornerRadius(f);
        r4.setStroke(i2, i3);
        return r4;
    }
}
