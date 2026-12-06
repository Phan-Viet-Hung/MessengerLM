package X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lr4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3314Lr4 extends 1NX {
    public final long A00;
    public final Drawable A01;
    public final Uri A02;
    public final 1Rt A03;

    public C3314Lr4(Drawable drawable, Uri uri, 1Rt r3, long j) {
        this.A02 = uri;
        this.A01 = drawable;
        this.A00 = j;
        this.A03 = r3;
    }

    public 1Jx render(2Gk r7) {
        csz.A0q(r7, 0);
        Uri uri = this.A02;
        Drawable drawable = this.A01;
        if (uri == null) {
            20X r0 = this.A03;
            if (drawable != null) {
                if (r0 == null) {
                    r0 = 1Rt.A02;
                }
                return 2ZU.A01(drawable, r0);
            }
            if (r0 == null) {
                r0 = 1Rt.A02;
            }
            return Fv8.A0a(r0, false);
        }
        long j = this.A00;
        1Rt r1 = this.A03;
        C3653LwZ c3653LwZ = new C3653LwZ();
        c3653LwZ.A02 = uri;
        c3653LwZ.A01 = drawable;
        c3653LwZ.A00 = j;
        c3653LwZ.A03 = r1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3653LwZ;
    }
}
