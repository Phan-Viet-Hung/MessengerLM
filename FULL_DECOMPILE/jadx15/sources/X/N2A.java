package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2A implements NRI {
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2A) {
                N2A n2a = (N2A) obj;
                if (!csz.areEqual(this.A02, n2a.A02) || !csz.areEqual(this.A03, n2a.A03) || this.A00 != n2a.A00 || !csz.areEqual(this.A04, n2a.A04) || !csz.areEqual(this.A01, n2a.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 002.A06(this.A04, (002.A06(this.A03, 18k.A0A(this.A02)) + this.A00) * 31));
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A03;
        int i = this.A00;
        String str3 = this.A04;
        String str4 = this.A01;
        StringBuilder sbA0w = 001.A0w("LogSuggestionTileImpression(sectionId=", str);
        sbA0w.append(", tileId=");
        sbA0w.append(str2);
        sbA0w.append(", tileIndex=");
        sbA0w.append(i);
        sbA0w.append(", tileText=");
        sbA0w.append(str3);
        return 4HX.A0l(", intent=", str4, sbA0w);
    }
}
