package X;

import android.graphics.Canvas;
import android.graphics.RadialGradient;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLS extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLS(Object obj, Object obj2, float f, float f2, float f3, float f4, int i) {
        super(0);
        this.$t = i;
        this.A04 = obj;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
        this.A03 = f4;
        this.A05 = obj2;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.$t != 0) {
            Canvas canvas = (Canvas) this.A04;
            canvas.translate(this.A00, this.A01);
            canvas.scale(this.A02, this.A03);
            AbstractC1712LBe abstractC1712LBe = (AbstractC1712LBe) this.A05;
            RadialGradient radialGradient = AbstractC1712LBe.A0R;
            canvas.drawCircle(0.0f, 0.0f, 100.0f, abstractC1712LBe.A08);
            return Unit.INSTANCE;
        }
        MAY may = ((LHU) this.A05).A01;
        float f = this.A01;
        Number number = (Number) this.A04;
        float f2 = this.A03;
        float f3 = this.A00;
        float f4 = this.A02;
        if (number == null) {
            return null;
        }
        if (may == MAY.FIXED_1_5_COLUMN) {
            f = (f * 3.0f) + (f4 * 2.0f);
        }
        return Float.valueOf(((f2 - f) / number.intValue()) - f3);
    }
}
