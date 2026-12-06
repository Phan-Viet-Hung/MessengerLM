package X;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N3B implements NRN {
    public Bitmap A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N3B) {
                N3B n3b = (N3B) obj;
                if (!csz.areEqual(this.A01, n3b.A01) || !csz.areEqual(this.A00, n3b.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A0A(this.A01));
    }

    public String toString() {
        return 18n.A0U(this.A00, ", bitmap=", 001.A0w("AddBitmapToCache(imageId=", this.A01));
    }
}
