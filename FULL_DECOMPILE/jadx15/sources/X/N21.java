package X;

import com.meta.metaai.imagine.service.model.SpotlightItem;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N21 implements NRH {
    public int A00;
    public int A01;
    public SpotlightItem A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N21) {
                N21 n21 = (N21) obj;
                if (!csz.areEqual(this.A02, n21.A02) || this.A00 != n21.A00 || this.A01 != n21.A01 || this.A03 != n21.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, (((18k.A07(this.A02) + this.A00) * 31) + this.A01) * 31);
    }

    public String toString() {
        SpotlightItem spotlightItem = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        boolean z = this.A03;
        StringBuilder sbA0t = 001.A0t(spotlightItem, "SpotlightItemClicked(spotlightItem=");
        AbstractC1603L6w.A1U(sbA0t, i);
        sbA0t.append(", maxIndex=");
        sbA0t.append(i2);
        return 7Bt.A0w(", isMEmu=", sbA0t, z);
    }
}
