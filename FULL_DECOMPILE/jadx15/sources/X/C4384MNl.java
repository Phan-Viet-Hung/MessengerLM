package X;

/* JADX INFO: renamed from: X.MNl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4384MNl {
    public Integer A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4384MNl) {
                C4384MNl c4384MNl = (C4384MNl) obj;
                if (!csz.areEqual(this.A01, c4384MNl.A01) || !csz.areEqual(this.A00, c4384MNl.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (18o.A03(this.A01) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str = this.A01;
        return 18n.A0U(this.A00, 4HV.A00(415), 001.A0w("ReviewSentimentData(theme=", str));
    }
}
