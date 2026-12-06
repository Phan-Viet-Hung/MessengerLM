package X;

import java.util.List;

/* JADX INFO: renamed from: X.MNb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4374MNb {
    public List A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4374MNb) {
                C4374MNb c4374MNb = (C4374MNb) obj;
                if (!csz.areEqual(this.A00, c4374MNb.A00) || this.A01 != c4374MNb.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        List list = this.A00;
        return 7Bt.A0w(", isEmptyResponse=", 001.A0t(list, "DepBodyState(visibleSections="), this.A01);
    }
}
