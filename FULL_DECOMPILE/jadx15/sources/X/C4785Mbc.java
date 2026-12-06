package X;

/* JADX INFO: renamed from: X.Mbc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4785Mbc {
    public final C4393MNu A00;
    public final String A01;
    public final String A02;

    public C4785Mbc(C4393MNu c4393MNu, String str, String str2) {
        this.A01 = str;
        this.A02 = str2;
        this.A00 = c4393MNu;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4785Mbc) {
                C4785Mbc c4785Mbc = (C4785Mbc) obj;
                if (!this.A01.equals(c4785Mbc.A01) || !csz.areEqual(this.A02, c4785Mbc.A02) || !csz.areEqual(this.A00, c4785Mbc.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A0A(this.A01) + 18o.A03(this.A02)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A02;
        C4393MNu c4393MNu = this.A00;
        StringBuilder sbA0w = 001.A0w("SportsTeam(name=", str);
        sbA0w.append(", abbreviation=");
        sbA0w.append(str2);
        return 18n.A0U(c4393MNu, ", icon=", sbA0w);
    }
}
