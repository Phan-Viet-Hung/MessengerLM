package X;

import android.view.animation.PathInterpolator;

/* JADX INFO: renamed from: X.Muc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5730Muc implements Yh4 {
    public final float A00;
    public final float A01;
    public final PathInterpolator A02;

    public C5730Muc(float f, float f2) {
        this.A00 = f;
        this.A01 = f2;
        this.A02 = new PathInterpolator(f, 0.0f, f2, 1.0f);
    }

    public float G0O(float f) {
        return this.A02.getInterpolation(f);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5730Muc) {
                C5730Muc c5730Muc = (C5730Muc) obj;
                if (this.A00 != c5730Muc.A00 || this.A01 != c5730Muc.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(18o.A01(18o.A01(Dhg.A01(this.A00), 0.0f), this.A01), 1.0f);
    }

    public String toString() {
        return 0SF.A16("CubicBezierEasing(", ", ", ", ", ", ", ")", this.A00, 0.0f, this.A01, 1.0f);
    }
}
