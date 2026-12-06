package X;

/* JADX INFO: renamed from: X.MNh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4380MNh {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4380MNh) {
                C4380MNh c4380MNh = (C4380MNh) obj;
                if (!csz.areEqual(this.A01, c4380MNh.A01) || !csz.areEqual(this.A00, c4380MNh.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A00, 18k.A0A(this.A01));
    }

    public String toString() {
        return AbstractC1600L6t.A12("LocalMediaCta(text=", this.A01, ", deeplinkUrl=", this.A00);
    }
}
