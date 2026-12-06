package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.LiB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2763LiB extends 1NX {
    public int A00;
    public int A01;
    public 1Rt A02;

    public 1Jx render(2Gk r3) {
        csz.A0q(r3, 0);
        r3.A09(-2127816053, 0);
        try {
            Drawable drawableA06 = Fv6.A06(r3, C6569NMr.A03(r3, this, 124), new Object[]{Integer.valueOf(this.A01), Integer.valueOf(this.A00)});
            csz.A0p(drawableA06);
            return 2ZU.A01(drawableA06, this.A02);
        } catch (Throwable th) {
            r3.A07();
            throw th;
        }
    }
}
