package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MO9 {
    public int A00;
    public MPK A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MO9) {
                MO9 mo9 = (MO9) obj;
                if (!csz.areEqual(this.A01, mo9.A01) || this.A00 != mo9.A00 || this.A02 != mo9.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, (18k.A07(this.A01) + this.A00) * 31);
    }

    public String toString() {
        MPK mpk = this.A01;
        int i = this.A00;
        boolean z = this.A02;
        StringBuilder sbA0t = 001.A0t(mpk, "CaptionDeckItem(caption=");
        sbA0t.append(", slotTopPx=");
        sbA0t.append(i);
        return 7Bt.A0w(", alignToSlotBottom=", sbA0t, z);
    }
}
