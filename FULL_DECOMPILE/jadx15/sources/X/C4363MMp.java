package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.MMp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4363MMp {
    public Drawable A00;

    public boolean equals(Object obj) {
        return (obj instanceof C4363MMp) && csz.areEqual(this.A00, ((C4363MMp) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("CachedDrawable(wrappedDrawable=", this.A00);
    }
}
