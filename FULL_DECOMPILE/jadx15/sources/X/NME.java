package X;

import android.graphics.drawable.GradientDrawable;
import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NME extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final int A01;
    public final int A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NME(int i, int i2, float f, int i3) {
        super(0);
        this.$t = i3;
        if (1 - i3 != 0) {
            this.A02 = i;
            this.A01 = i2;
        } else {
            this.A01 = i;
            this.A02 = i2;
        }
        this.A00 = f;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return new LA8(Float.valueOf(this.A02), this.A00, this.A01);
            case TonePalette.NEUTRAL /* 1 */:
                int i = this.A01;
                int i2 = this.A02;
                float f = this.A00 * 18.0f;
                GradientDrawable gradientDrawableA08 = Fv6.A08(GradientDrawable.Orientation.LEFT_RIGHT, i, i2);
                float[] fArr = new float[8];
                Fv8.A1S(fArr, f);
                Fv8.A1T(fArr, 0.0f);
                gradientDrawableA08.setCornerRadii(fArr);
                return gradientDrawableA08;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                9A6 r4 = Fv6.A0j();
                int i3 = this.A02;
                int i4 = this.A01;
                float f2 = this.A00;
                r4.setStroke(i3, i4);
                r4.setCornerRadius(f2);
                return r4;
            default:
                GradientDrawable gradientDrawableA09 = Fv3.A09();
                float f3 = this.A00;
                int i5 = this.A02;
                int i6 = this.A01;
                gradientDrawableA09.setShape(0);
                gradientDrawableA09.setColor(0);
                gradientDrawableA09.setCornerRadius(f3);
                gradientDrawableA09.setStroke(i5, i6);
                return gradientDrawableA09;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NME(float f, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.A00 = f;
        this.A02 = i;
        this.A01 = i2;
    }
}
