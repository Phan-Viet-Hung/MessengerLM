package X;

import android.animation.TimeInterpolator;
import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLF extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final int A01;
    public final int A02;
    public final Object A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLF(Object obj, float f, int i, int i2, int i3, boolean z) {
        super(0);
        this.$t = i3;
        this.A03 = obj;
        this.A01 = i;
        this.A02 = i2;
        this.A00 = f;
        this.A04 = z;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.$t != 0) {
            GradientDrawable gradientDrawableA09 = Fv3.A09();
            Number number = (Number) this.A03;
            boolean z = this.A04;
            int i = this.A02;
            int i2 = this.A01;
            float f = this.A00;
            gradientDrawableA09.setShape(0);
            if (number != null) {
                gradientDrawableA09.setColor(number.intValue());
            }
            if (z) {
                gradientDrawableA09.setStroke(i, i2);
            }
            gradientDrawableA09.setCornerRadius(f);
            return gradientDrawableA09;
        }
        GZX gzx = (GZX) this.A03;
        if (gzx.A08) {
            return T4u.A00(this.A00, this.A01, this.A02, gzx.A00);
        }
        TimeInterpolator timeInterpolator = C1656L8x.A09;
        boolean z2 = this.A04;
        L96 l96 = L96.RECTANGLE;
        int i3 = gzx.A00;
        int i4 = this.A01;
        float f2 = this.A00;
        MKS mks = new MKS();
        mks.A01 = 0.3f;
        mks.A00 = 0.5f;
        MKS mks2 = new MKS();
        mks2.A01 = 0.066f;
        mks2.A00 = 0.11f;
        return new C1656L8x(L98.A02, mks, mks2, l96, null, f2, i3, i4, z2);
    }
}
