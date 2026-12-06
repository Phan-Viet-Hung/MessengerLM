package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: renamed from: X.LaS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2343LaS extends 4sI {
    public int A00;
    public int A01;
    public int A02;
    public Paint A03;
    public boolean A04;

    public void A01(Bitmap bitmap) {
        float f;
        float f2;
        float f3;
        float f4;
        csz.A0n(bitmap);
        Canvas canvas = new Canvas(bitmap);
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        boolean zA0p = 002.A0p((height > width ? 1 : (height == width ? 0 : -1)));
        if (zA0p) {
            f = width / 2.0f;
            f2 = height - width;
        } else {
            f = height / 2.0f;
            f2 = width - height;
        }
        float f5 = f2 / 2.0f;
        float f6 = 2.0f * f;
        float f7 = f6 / this.A02;
        float f8 = this.A01 * f7;
        float f9 = this.A00 * f7;
        boolean z = this.A04;
        if (!zA0p) {
            if (z) {
                f4 = (f8 - f5) + f6;
            } else {
                f3 = (f8 + f5) - f9;
            }
            float f10 = (f8 - f9) - f;
            Path pathA0G = AbstractC1600L6t.A0G();
            pathA0G.addCircle(f3, f10, f, Path.Direction.CW);
            canvas.drawPath(pathA0G, this.A03);
        }
        if (z) {
            f4 = f8 - f6;
        } else {
            f3 = (f8 - f9) - f;
        }
        f8 += f5;
        float f11 = (f8 - f9) - f;
        Path pathA0G2 = AbstractC1600L6t.A0G();
        pathA0G2.addCircle(f3, f11, f, Path.Direction.CW);
        canvas.drawPath(pathA0G2, this.A03);
        f3 = (0.0f - f4) + f + f9;
        if (zA0p) {
            f8 += f5;
        }
        float f12 = (f8 - f9) - f;
        Path pathA0G3 = AbstractC1600L6t.A0G();
        pathA0G3.addCircle(f3, f12, f, Path.Direction.CW);
        canvas.drawPath(pathA0G3, this.A03);
    }

    public 5vS CfF() {
        int i = this.A02;
        int i2 = this.A00;
        int i3 = this.A01;
        boolean z = this.A04;
        StringBuilder sbA0u = 001.A0u("ProfilePhotoClipPostprocessor");
        sbA0u.append(":");
        sbA0u.append(i);
        sbA0u.append(":");
        sbA0u.append(i2);
        sbA0u.append(":");
        sbA0u.append(i3);
        return new 5Dd(18n.A0Y(":", sbA0u, z));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2343LaS) {
                C2343LaS c2343LaS = (C2343LaS) obj;
                if (this.A02 != c2343LaS.A02 || this.A00 != c2343LaS.A00 || this.A01 != c2343LaS.A01 || this.A04 != c2343LaS.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public String getName() {
        return "ProfilePhotoClipPostprocessor";
    }

    public int hashCode() {
        return 2n6.A02(this.A04, ((((this.A02 * 31) + this.A00) * 31) + this.A01) * 31);
    }
}
