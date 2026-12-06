package X;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M6D extends AbstractC4951MeL {
    public Bitmap A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M6D) && csz.areEqual(this.A00, ((M6D) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("PhotoBitmapReady(bitmap=", this.A00);
    }
}
