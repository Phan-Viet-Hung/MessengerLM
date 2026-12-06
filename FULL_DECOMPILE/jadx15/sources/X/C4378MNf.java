package X;

/* JADX INFO: renamed from: X.MNf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4378MNf {
    public MJ7 A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4378MNf) {
                C4378MNf c4378MNf = (C4378MNf) obj;
                if (!csz.areEqual(this.A01, c4378MNf.A01) || !csz.areEqual(this.A00, c4378MNf.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A0A(this.A01));
    }

    public String toString() {
        return 18n.A0U(this.A00, ", headerImage=", 001.A0w("MetaAIConsentNuxProductConfig(headerTitle=", this.A01));
    }
}
