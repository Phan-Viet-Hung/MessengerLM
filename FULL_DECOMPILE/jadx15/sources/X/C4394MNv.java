package X;

/* JADX INFO: renamed from: X.MNv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4394MNv {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4394MNv) {
                C4394MNv c4394MNv = (C4394MNv) obj;
                if (!csz.areEqual(this.A00, c4394MNv.A00) || !csz.areEqual(this.A01, c4394MNv.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 18k.A0A(this.A00));
    }

    public String toString() {
        return AbstractC1600L6t.A12("ThreadSurfingPrompt(id=", this.A00, ", prompt=", this.A01);
    }
}
