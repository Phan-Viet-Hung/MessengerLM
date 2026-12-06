package X;

/* JADX INFO: renamed from: X.MNr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4390MNr {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4390MNr) {
                C4390MNr c4390MNr = (C4390MNr) obj;
                if (!csz.areEqual(this.A01, c4390MNr.A01) || !csz.areEqual(this.A00, c4390MNr.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A0A(this.A01) + 18o.A03(this.A00);
    }

    public String toString() {
        return AbstractC1600L6t.A12("GenAIP13NUISignalValue(value=", this.A01, ", id=", this.A00);
    }
}
