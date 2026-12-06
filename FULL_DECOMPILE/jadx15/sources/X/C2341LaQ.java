package X;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: X.LaQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2341LaQ extends QMx {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 5xQ A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;

    public C2341LaQ(5xQ r1, int i, boolean z, boolean z2) {
        this.A03 = z;
        this.A01 = r1;
        this.A00 = i;
        this.A02 = z2;
    }

    public void A04(5EM r3) {
        this.A01.resumeWith((Object) null);
    }

    public void A05(Bitmap bitmap) {
        Bitmap bitmapA00;
        boolean z = this.A03;
        if (!z || this.A01.Dta()) {
            Bitmap bitmapCopy = null;
            if (bitmap != null) {
                float fMax = Math.max(bitmap.getWidth(), bitmap.getHeight()) / this.A00;
                if (fMax < 1.0f) {
                    fMax = 1.0f;
                }
                bitmapA00 = AbstractC1605L6y.A00(bitmap, fMax);
            } else {
                bitmapA00 = null;
            }
            if (!this.A02 || bitmapA00 != bitmap) {
                bitmapCopy = bitmapA00;
            } else if (bitmapA00 != null) {
                bitmapCopy = bitmapA00.copy(Bitmap.Config.ARGB_8888, false);
            }
            5xQ r2 = this.A01;
            if (z) {
                r2.FZb(bitmapCopy, new NPZ(bitmap, 18));
            } else {
                r2.resumeWith(bitmapCopy);
            }
        }
    }
}
