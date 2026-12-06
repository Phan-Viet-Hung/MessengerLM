package X;

/* JADX INFO: renamed from: X.MNg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4379MNg {
    public C4380MNh A00;
    public N6F A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4379MNg) {
                C4379MNg c4379MNg = (C4379MNg) obj;
                if (!csz.areEqual(this.A01, c4379MNg.A01) || !csz.areEqual(this.A00, c4379MNg.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + 002.A04(this.A00);
    }

    public String toString() {
        return 18n.A0U(this.A00, ", cta=", 001.A0t(this.A01, "ResolvedMediaGridItem(media="));
    }
}
