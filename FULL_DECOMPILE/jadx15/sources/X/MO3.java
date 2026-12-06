package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MO3 {
    public Drawable A00;
    public Integer A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MO3) {
                MO3 mo3 = (MO3) obj;
                if (!csz.areEqual(this.A00, mo3.A00) || !csz.areEqual(this.A01, mo3.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A04(this.A00) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        Drawable drawable = this.A00;
        return 18n.A0U(this.A01, ANQ.A00(427), 001.A0t(drawable, "ZeroPlaceholderParams(overlayDrawable="));
    }
}
