package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MP9 {
    public long A00;
    public long A01;
    public boolean A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MP9) {
                MP9 mp9 = (MP9) obj;
                if (this.A00 != mp9.A00 || this.A01 != mp9.A01 || this.A02 != mp9.A02 || this.A03 != mp9.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = 2n6.A03(this.A03, 2n6.A03(this.A02, 002.A02(this.A01, 002.A01(this.A00))));
        int iA00 = 2n6.A00();
        return ((iA03 + iA00) * 31) + iA00;
    }

    public String toString() {
        String strA09 = 1S9.A09(this.A00);
        String strA010 = 1S9.A09(this.A01);
        boolean z = this.A02;
        boolean z2 = this.A03;
        StringBuilder sbA0w = 001.A0w("Corners(cornerRadius=", strA09);
        sbA0w.append(", elevation=");
        sbA0w.append(strA010);
        sbA0w.append(", clipTopLeft=");
        sbA0w.append(z);
        sbA0w.append(", clipTopRight=");
        sbA0w.append(z2);
        sbA0w.append(", clipBottomLeft=");
        sbA0w.append(false);
        return 7Bt.A0w(", clipBottomRight=", sbA0w, false);
    }
}
