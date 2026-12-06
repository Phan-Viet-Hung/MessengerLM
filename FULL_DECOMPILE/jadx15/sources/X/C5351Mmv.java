package X;

import android.animation.TimeAnimator;

/* JADX INFO: renamed from: X.Mmv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5351Mmv implements TimeAnimator.TimeListener {
    public final int $t;
    public final Object A00;

    public C5351Mmv(1PX r1, int i) {
        this.$t = i;
        this.A00 = r1;
    }

    @Override // android.animation.TimeAnimator.TimeListener
    public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
        float f;
        if (this.$t != 0) {
            float f2 = j;
            float f3 = (f2 % 1000.0f) / 1000.0f;
            float f4 = ((f2 % 500.0f) / 500.0f) * 16.0f;
            f = (352.0f + f4) % 360.0f;
            if (f3 >= 0.5d) {
                f = (8.0f - f4) % 360.0f;
            }
        } else {
            float f5 = (j % 500) / 500;
            f = (((double) ((float) ((j % 1000) / 1000))) >= 0.5d ? 8.0f - (f5 * 16.0f) : (f5 * 16.0f) + 352.0f) % 360.0f;
        }
        Fv4.A1G((1PX) this.A00, f);
    }
}
