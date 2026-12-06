package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMy {
    public String A00;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MMy) {
                MMy mMy = (MMy) obj;
                if (!csz.A11() || !csz.areEqual(this.A00, mMy.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        String str = this.A00;
        StringBuilder sbA0w = 001.A0w("NuxCellDescription(title=", (String) null);
        sbA0w.append(", icon=");
        sbA0w.append((Object) null);
        return 4HX.A0l(", description=", str, sbA0w);
    }
}
