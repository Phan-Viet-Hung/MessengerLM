package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M7U extends AbstractC4347MLs {
    public C4444MPt A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M7U) {
                M7U m7u = (M7U) obj;
                if (!csz.areEqual(this.A00, m7u.A00) || !csz.areEqual(this.A01, m7u.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        return 4HX.A0l(", key=", this.A01, 001.A0t(this.A00, "CitationEntity(citation="));
    }
}
