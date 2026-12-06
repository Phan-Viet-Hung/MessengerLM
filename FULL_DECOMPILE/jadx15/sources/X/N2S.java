package X;

import com.meta.metaai.imagine.service.model.SpotlightItem;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2S implements NRK {
    public int A00;
    public int A01;
    public SpotlightItem A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2S) {
                N2S n2s = (N2S) obj;
                if (!csz.areEqual(this.A02, n2s.A02) || this.A00 != n2s.A00 || this.A01 != n2s.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A07(this.A02) + this.A00) * 31) + this.A01;
    }

    public String toString() {
        SpotlightItem spotlightItem = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        StringBuilder sbA0t = 001.A0t(spotlightItem, "SpotlightItemClicked(spotlightItem=");
        AbstractC1603L6w.A1U(sbA0t, i);
        return AbstractC1604L6x.A0j(", maxIndex=", sbA0t, i2);
    }
}
