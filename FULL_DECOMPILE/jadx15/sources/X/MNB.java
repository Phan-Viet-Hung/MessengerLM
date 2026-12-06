package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNB {
    public int A00;
    public Drawable A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNB) {
                MNB mnb = (MNB) obj;
                if (this.A00 != mnb.A00 || !csz.areEqual(this.A01, mnb.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, this.A00 * 31);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", indeterminateDrawable=", 001.A0s(this.A00, "SpinnerStyleValues(sizeDp="));
    }
}
