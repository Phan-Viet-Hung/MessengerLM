package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NKl extends Vuw implements Function0 {
    public final /* synthetic */ float $density;
    public final /* synthetic */ boolean $isRingEnabled;
    public final /* synthetic */ float $profileImageSizeFloat;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NKl(float f, float f2, boolean z) {
        super(0);
        this.$isRingEnabled = z;
        this.$density = f;
        this.$profileImageSizeFloat = f2;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        Bitmap bitmap;
        if (!this.$isRingEnabled) {
            return null;
        }
        float f = this.$density;
        float f2 = this.$profileImageSizeFloat + 8.0f;
        float f3 = (f2 / 2.0f) * f;
        int iA02 = Dhg.A02(f2 + 32.0f, f);
        C2423Lbk c2423Lbk = new C2423Lbk();
        c2423Lbk.A02 = iA02;
        c2423Lbk.A00 = f3;
        c2423Lbk.A01 = 8.0f * f;
        c2423Lbk.A03 = 436207616;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        java.util.Map map = C3620Lw1.A0d;
        synchronized (map) {
            Object obj = map.get(c2423Lbk);
            Object obj2 = obj;
            if (obj == null) {
                int i = c2423Lbk.A02;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                float f4 = i / 2.0f;
                Paint paintA0F = AbstractC1600L6t.A0F(1);
                paintA0F.setColor(-16777216);
                paintA0F.setShadowLayer(c2423Lbk.A01, 0.0f, 0.0f, c2423Lbk.A03);
                float f5 = c2423Lbk.A00;
                canvas.drawCircle(f4, f4, f5, paintA0F);
                Paint paintA0F2 = AbstractC1600L6t.A0F(1);
                7Bs.A1B(paintA0F2, PorterDuff.Mode.CLEAR);
                canvas.drawCircle(f4, f4, f5, paintA0F2);
                bitmapCreateBitmap.prepareToDraw();
                map.put(c2423Lbk, bitmapCreateBitmap);
                obj2 = bitmapCreateBitmap;
            }
            bitmap = (Bitmap) obj2;
        }
        LAV lav = new LAV();
        lav.A00 = bitmap;
        lav.A03 = c2423Lbk;
        lav.A01 = AbstractC1600L6t.A0F(3);
        lav.A02 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lav;
    }
}
