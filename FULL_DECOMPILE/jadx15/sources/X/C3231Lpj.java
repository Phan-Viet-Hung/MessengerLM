package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.Lpj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3231Lpj extends 1NX {
    public final String A00;
    public final float A01;

    public C3231Lpj(String str, float f) {
        csz.A0n(str);
        this.A00 = str;
        this.A01 = f;
    }

    public 1Jx render(2Gk r5) {
        csz.A0q(r5, 0);
        r5.A09(531650739, 0);
        try {
            Drawable drawableA06 = Fv6.A06(r5, C6569NMr.A03(r5, this, 70), new Object[]{this.A00});
            if (drawableA06 == null) {
                return null;
            }
            return 2ZU.A01(drawableA06, Fv7.A0X(1Rt.A02, this.A01));
        } catch (Throwable th) {
            r5.A07();
            throw th;
        }
    }
}
