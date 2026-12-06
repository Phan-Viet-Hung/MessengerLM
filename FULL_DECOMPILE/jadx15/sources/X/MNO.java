package X;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNO {
    public Bitmap A00;
    public MNP A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNO) {
                MNO mno = (MNO) obj;
                if (!csz.areEqual(this.A00, mno.A00) || !csz.areEqual(this.A01, mno.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        return 18n.A0U(this.A01, ", verticalPadding=", 001.A0t(this.A00, "CachedBitmap(bitmap="));
    }
}
