package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLB extends Vuw implements Function0 {
    public final /* synthetic */ float $blurRadiusPx;
    public final /* synthetic */ int[] $normalizedColors;
    public final /* synthetic */ int $sizeInPixels;
    public final /* synthetic */ 2Gk $this_useCachedGradientDrawable;
    public final /* synthetic */ float $tilt;
    public final /* synthetic */ C3349Lrd this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLB(2Gk r2, C3349Lrd c3349Lrd, int[] iArr, float f, float f2, int i) {
        super(0);
        this.this$0 = c3349Lrd;
        this.$this_useCachedGradientDrawable = r2;
        this.$normalizedColors = iArr;
        this.$sizeInPixels = i;
        this.$tilt = f;
        this.$blurRadiusPx = f2;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        2Gk r7 = this.$this_useCachedGradientDrawable;
        int[] iArr = this.$normalizedColors;
        int i = this.$sizeInPixels;
        float f = this.$tilt;
        float f2 = this.$blurRadiusPx;
        int i2 = i / 4;
        if (i2 < 1) {
            i2 = 1;
        }
        int i3 = (int) (f2 / 4.0f);
        if (i3 < 1) {
            i3 = 1;
        } else if (i3 > 25) {
            i3 = 25;
        }
        int iA04 = 1Zw.A04(i3, 0, i2 / 2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float fA01 = AbstractC1600L6t.A01(i2);
        canvas.rotate(f, fA01, fA01);
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        gradientDrawableA09.setColors(iArr);
        gradientDrawableA09.setGradientType(2);
        gradientDrawableA09.setShape(1);
        int i4 = i2 - iA04;
        gradientDrawableA09.setBounds(iA04, iA04, i4, i4);
        gradientDrawableA09.draw(canvas);
        apM.A00(bitmapCreateBitmap, 3, i3);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(Fv7.A08(r7), bitmapCreateBitmap);
        bitmapDrawable.setFilterBitmap(true);
        return bitmapDrawable;
    }
}
