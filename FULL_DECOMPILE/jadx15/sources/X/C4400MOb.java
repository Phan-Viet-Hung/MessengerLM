package X;

/* JADX INFO: renamed from: X.MOb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4400MOb {
    public C4843Mca A00;
    public C4849Mcg A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4400MOb) {
                C4400MOb c4400MOb = (C4400MOb) obj;
                if (!csz.areEqual(this.A00, c4400MOb.A00) || !csz.areEqual(this.A01, c4400MOb.A01) || this.A02 != c4400MOb.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, (18k.A07(this.A00) + 002.A04(this.A01)) * 31);
    }

    public String toString() {
        C4843Mca c4843Mca = this.A00;
        C4849Mcg c4849Mcg = this.A01;
        boolean z = this.A02;
        StringBuilder sbA0t = 001.A0t(c4843Mca, "UIState(place=");
        sbA0t.append(", richDetails=");
        sbA0t.append(c4849Mcg);
        return 7Bt.A0w(", isLoading=", sbA0t, z);
    }
}
