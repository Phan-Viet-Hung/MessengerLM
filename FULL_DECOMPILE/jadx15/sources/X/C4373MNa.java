package X;

/* JADX INFO: renamed from: X.MNa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4373MNa {
    public 5Jf A00;
    public Fuj A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4373MNa) {
                C4373MNa c4373MNa = (C4373MNa) obj;
                if (!csz.areEqual(this.A01, c4373MNa.A01) || !csz.areEqual(this.A00, c4373MNa.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A07(this.A01));
    }

    public String toString() {
        return 18n.A0U(this.A00, ", job=", 001.A0t(this.A01, "PrefetchEntry(flow="));
    }
}
