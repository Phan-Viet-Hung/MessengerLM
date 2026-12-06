package X;

import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NL2 extends Vuw implements Function0 {
    public final /* synthetic */ int $blue;
    public final /* synthetic */ float $endOpacity;
    public final /* synthetic */ boolean $isRtl;
    public final /* synthetic */ float $startOpacity;
    public final /* synthetic */ int $surface;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NL2(float f, float f2, int i, int i2, boolean z) {
        super(0);
        this.$isRtl = z;
        this.$surface = i;
        this.$blue = i2;
        this.$startOpacity = f;
        this.$endOpacity = f2;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        return Fv6.A08(this.$isRtl ? GradientDrawable.Orientation.TR_BL : GradientDrawable.Orientation.TL_BR, 1xk.A03(this.$startOpacity, this.$surface, this.$blue), 1xk.A03(this.$endOpacity, this.$surface, this.$blue));
    }
}
