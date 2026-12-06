package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M3X extends AbstractC4256MIf {
    public int A00;
    public Drawable A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M3X) {
                M3X m3x = (M3X) obj;
                if (!csz.areEqual(this.A01, m3x.A01) || this.A00 != m3x.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + this.A00;
    }

    public String toString() {
        Drawable drawable = this.A01;
        return AbstractC1604L6x.A0j(", shadowInsetPx=", 001.A0t(drawable, "WithDrawableShadow(drawable="), this.A00);
    }
}
