package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMX {
    public 1js A00;
    public Boolean A01;
    public Integer A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MMX) {
                MMX mmx = (MMX) obj;
                if (!csz.areEqual(this.A02, mmx.A02) || this.A00 != mmx.A00 || !csz.areEqual(this.A01, mmx.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = 2nh.A03(this.A02) * 31;
        1js r0 = this.A00;
        return ((AbstractC1604L6x.A03(2nh.A04(this.A01, (iA03 * 31) + (r0 == null ? -1 : r0.ordinal())) * 31 * 31, 1237) + 1237) * 31) + 1237;
    }
}
