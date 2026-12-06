package X;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N02 implements NR2 {
    public Bitmap A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N02) && csz.areEqual(this.A00, ((N02) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Bitmap(bitmap=", this.A00);
    }
}
