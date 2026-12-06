package X;

/* JADX INFO: renamed from: X.MOj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4408MOj {
    public int A00;
    public int A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4408MOj) {
                C4408MOj c4408MOj = (C4408MOj) obj;
                if (!csz.areEqual(this.A03, c4408MOj.A03) || !csz.areEqual(this.A02, c4408MOj.A02) || this.A00 != c4408MOj.A00 || this.A01 != c4408MOj.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A06(this.A02, 18o.A03(this.A03) * 31) + this.A00) * 31) + this.A01;
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        StringBuilder sbA0w = 001.A0w("ArenaFoaPickImageProps(url=", str);
        sbA0w.append(", fallbackLabel=");
        sbA0w.append(str2);
        sbA0w.append(18j.A00(518));
        sbA0w.append(i);
        return AbstractC1604L6x.A0j(", size=", sbA0w, i2);
    }
}
