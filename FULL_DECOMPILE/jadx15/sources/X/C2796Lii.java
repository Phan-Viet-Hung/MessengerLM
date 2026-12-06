package X;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lii, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2796Lii extends 1NX {
    public 1Rt A00;
    public MOG A01;
    public Function1 A02;

    public 1Jx render(2Gk r10) {
        csz.A0q(r10, 0);
        r10.A09(-883873397, 0);
        try {
            Bitmap bitmap = this.A01.A01;
            Paint paint = (Paint) C6556NMe.A00(r10, this, new Object[]{Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight())}, 77);
            r10.A07();
            r10.A09(-883873396, 0);
            Paint paint2 = (Paint) C6556NMe.A00(r10, this, new Object[]{Integer.valueOf(bitmap.getHeight())}, 78);
            r10.A07();
            r10.A09(-883873395, 0);
            BitmapDrawable bitmapDrawable = (BitmapDrawable) 2Gp.A00(r10, new C6571NMt(paint, r10, this, 103), new Object[]{bitmap, paint});
            r10.A07();
            r10.A09(-883873394, 0);
            BitmapDrawable bitmapDrawable2 = (BitmapDrawable) 2Gp.A00(r10, new C6571NMt(paint2, r10, this, 102), new Object[]{bitmap});
            r10.A07();
            1Rt r7 = this.A00;
            2JR r5 = 2JR.A03;
            2JS r4 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            if (bitmapDrawable2 != null) {
                arrayListA0z.add(new GVG(bitmapDrawable2, ImageView.ScaleType.FIT_XY, 20Y.A0C(Fv7.A0W(AbstractC1600L6t.A0S()), 0.4f)));
            }
            if (bitmapDrawable != null) {
                arrayListA0z.add(new GVG(bitmapDrawable, ImageView.ScaleType.CENTER_CROP, 2H1.A0V(2QL.A05(2H1.A08(1Rt.A02, 75.0f)), Fv5.A0t())));
            }
            return Fv5.A0c(r7, r4, r5, arrayListA0z);
        } catch (Throwable th) {
            r10.A07();
            throw th;
        }
    }
}
