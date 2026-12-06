package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N4H implements NRV {
    public int A00;
    public long A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N4H) {
                N4H n4h = (N4H) obj;
                if (this.A01 != n4h.A01 || this.A00 != n4h.A00 || !csz.areEqual(this.A02, n4h.A02) || this.A03 != n4h.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, (((7Bt.A04(this.A01) + this.A00) * 31) + 18o.A03(this.A02)) * 31);
    }

    public String toString() {
        long j = this.A01;
        int i = this.A00;
        String str = this.A02;
        boolean z = this.A03;
        StringBuilder sbA0t = 18l.A0t("OpenImagePicker(requestId=", j);
        sbA0t.append(", maxImages=");
        sbA0t.append(i);
        AbstractC1604L6x.A1Q(sbA0t, str);
        return 7Bt.A0w(", showAlbumPicker=", sbA0t, z);
    }
}
