package X;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.LgU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2658LgU extends 1NX {
    public long A00;
    public emx A01;

    public 1Jx render(2Gk r7) {
        csz.A0q(r7, 0);
        Context context = this.A01.A00;
        if (context == null) {
            context = r7.A0D.A0B;
        }
        int iFzs = r7.Fzs(this.A00);
        r7.A09(-1944974759, 0);
        try {
            Drawable drawableA06 = Fv6.A06(r7, new VvV(context, 45), new Object[]{context});
            csz.A0p(drawableA06);
            return new 98C(drawableA06, Fv8.A0R(1Rt.A02, iFzs), 0, 0);
        } catch (Throwable th) {
            r7.A07();
            throw th;
        }
    }
}
