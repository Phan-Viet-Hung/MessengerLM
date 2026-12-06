package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNA {
    public int A00;
    public Drawable A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNA) {
                MNA mna = (MNA) obj;
                if (!csz.areEqual(this.A01, mna.A01) || this.A00 != mna.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A04(this.A01) * 31) + this.A00;
    }

    public String toString() {
        Drawable drawable = this.A01;
        return AbstractC1604L6x.A0j(", sizeDp=", 001.A0t(drawable, "IconStyleValues(drawable="), this.A00);
    }
}
