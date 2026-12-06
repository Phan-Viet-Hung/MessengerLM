package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LaU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2345LaU extends 4sI {
    public int A03 = 20;
    public float A00 = 4.0f;
    public float A01 = 0.3f;
    public int A02 = 2;
    public int A04 = 1593835520;

    public C2345LaU() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 5vS CfF() {
        int i = this.A03;
        float f = this.A00;
        StringBuilder sbA0s = 001.A0s(i, "fadeawayblur:radius=");
        sbA0s.append(":downscale=");
        sbA0s.append(f);
        return new 5Dd(sbA0s.toString());
    }

    public 2Wr FNO(Bitmap bitmap, D2B d2b) {
        boolean zA1Q = 18m.A1Q(bitmap, d2b);
        float width = bitmap.getWidth();
        float f = this.A00;
        2Wr r9 = d2b.A05((int) (width / f), (int) (bitmap.getHeight() / f));
        float f2 = 1.0f - this.A01;
        try {
            Paint paintA0F = AbstractC1600L6t.A0F(zA1Q ? 1 : 0);
            Bitmap bitmap2 = (Bitmap) r9.A09();
            Canvas canvas = new Canvas(bitmap2);
            Rect rect = new Rect(0, (int) (bitmap2.getHeight() * f2), bitmap2.getWidth(), bitmap2.getHeight());
            Rect rect2 = new Rect(0, (int) (bitmap.getHeight() * f2), bitmap.getWidth(), bitmap.getHeight());
            paintA0F.setColorFilter(new PorterDuffColorFilter(this.A04, PorterDuff.Mode.SRC_ATOP));
            canvas.drawBitmap(bitmap, rect2, rect, paintA0F);
            NativeBlurFilter.iterativeBoxBlur(bitmap2, this.A02, this.A03);
            2Wr r0 = r9.A07();
            r9.close();
            return r0;
        } catch (Throwable th) {
            2Wr.A04(r9);
            throw th;
        }
    }

    public String getName() {
        String strA01 = 1X1.A01(C2345LaU.class);
        return strA01 == null ? "FadeAwayBlurPostprocessor" : strA01;
    }
}
