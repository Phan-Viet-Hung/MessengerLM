package X;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: X.Mua, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5728Mua implements Yh4 {
    public Interpolator A00;

    public float G0O(float f) {
        return this.A00.getInterpolation(f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5728Mua) {
            return this.A00.getClass().equals(((C5728Mua) obj).A00.getClass());
        }
        return false;
    }

    public int hashCode() {
        return this.A00.getClass().hashCode();
    }

    public String toString() {
        return 18n.A0V("InterpolatorEasing(", this.A00);
    }
}
