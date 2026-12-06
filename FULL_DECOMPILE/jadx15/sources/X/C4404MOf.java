package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.MOf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4404MOf {
    public Drawable A00;
    public Fqo A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4404MOf) {
                C4404MOf c4404MOf = (C4404MOf) obj;
                if (!csz.areEqual(this.A01, c4404MOf.A01) || !csz.areEqual(this.A00, c4404MOf.A00) || this.A02 != c4404MOf.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, 002.A05(this.A00, 18k.A07(this.A01)));
    }

    public String toString() {
        Fqo fqo = this.A01;
        String strA0j = 001.A0j(")", 001.A0t(this.A00, "CachedDrawable(wrappedDrawable="));
        boolean z = this.A02;
        StringBuilder sbA0t = 001.A0t(fqo, "ConversationStarterItemImageSource(imageSource=");
        sbA0t.append(", placeholderDrawable=");
        sbA0t.append(strA0j);
        sbA0t.append(", isIcon=");
        sbA0t.append(z);
        return 001.A0j(")", sbA0t);
    }
}
