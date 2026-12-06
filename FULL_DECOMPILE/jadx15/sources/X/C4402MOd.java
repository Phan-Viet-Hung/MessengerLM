package X;

/* JADX INFO: renamed from: X.MOd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4402MOd {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4402MOd) {
                C4402MOd c4402MOd = (C4402MOd) obj;
                if (!csz.areEqual(this.A02, c4402MOd.A02) || !csz.areEqual(this.A01, c4402MOd.A01) || !csz.areEqual(this.A00, c4402MOd.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A00, (18k.A0A(this.A02) + 18o.A03(this.A01)) * 31);
    }

    public String toString() {
        return 0SF.A1E("WelcomeToast(title=", this.A02, ", subtitle=", this.A01, ", ctaLabel=", this.A00, ")");
    }
}
