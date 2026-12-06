package X;

import android.animation.TimeInterpolator;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2473Lch extends DataClassSuper {
    public final float A00;
    public final long A01;
    public final TimeInterpolator A02;

    public C2473Lch(TimeInterpolator timeInterpolator, float f, long j) {
        this.A00 = f;
        this.A02 = timeInterpolator;
        this.A01 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2473Lch) {
                C2473Lch c2473Lch = (C2473Lch) obj;
                if (Float.compare(this.A00, c2473Lch.A00) != 0 || !csz.areEqual(this.A02, c2473Lch.A02) || this.A01 != c2473Lch.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhl.A02(this.A01, 002.A05(this.A02, Dhg.A01(this.A00)));
    }
}
