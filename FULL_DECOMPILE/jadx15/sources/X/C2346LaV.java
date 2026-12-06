package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;

/* JADX INFO: renamed from: X.LaV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2346LaV extends 4sI {
    public final float A00;
    public final int A01;
    public final int A02;
    public final Paint A03;
    public final 5vS A04;

    public C2346LaV(int i, float f, int i2) {
        this.A01 = i;
        this.A00 = f;
        this.A02 = i2;
        this.A03 = AbstractC1601L6u.A0A();
        StringBuilder sbA0s = 001.A0s(i2, "tintblur:tint=");
        sbA0s.append(":radius=");
        sbA0s.append(i);
        sbA0s.append(":downscale=");
        sbA0s.append(f);
        this.A04 = new 5Dd(sbA0s.toString());
    }

    public 5vS CfF() {
        return this.A04;
    }

    public 2Wr FNO(Bitmap bitmap, D2B d2b) {
        boolean zA1U = 18m.A1U(bitmap, d2b);
        float width = bitmap.getWidth();
        float f = this.A00;
        2Wr r7 = d2b.A05((int) (width / f), (int) (bitmap.getHeight() / f));
        try {
            Bitmap bitmap2 = (Bitmap) r7.A09();
            Canvas canvas = new Canvas(bitmap2);
            Rect rect = new Rect(zA1U ? 1 : 0, zA1U ? 1 : 0, bitmap2.getWidth(), bitmap2.getHeight());
            Paint paint = this.A03;
            paint.setColorFilter(new PorterDuffColorFilter(this.A02, PorterDuff.Mode.SRC_ATOP));
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            NativeBlurFilter.iterativeBoxBlur(bitmap2, 2, this.A01);
            2Wr r0 = r7.A07();
            r7.close();
            return r0;
        } catch (Throwable th) {
            2Wr.A04(r7);
            throw th;
        }
    }

    public String getName() {
        return "MetaAiTintAndBlurPostprocessor";
    }

    public C2346LaV() {
        this(20, 4.0f, 335544320);
    }
}
