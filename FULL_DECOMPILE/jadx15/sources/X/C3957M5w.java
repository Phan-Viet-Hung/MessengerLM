package X;

import com.meta.metaai.imagine.service.model.SpotlightItem;

/* JADX INFO: renamed from: X.M5w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3957M5w extends AbstractC4273MIw {
    public int A00;
    public int A01;
    public SpotlightItem A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3957M5w) {
                C3957M5w c3957M5w = (C3957M5w) obj;
                if (!csz.areEqual(this.A02, c3957M5w.A02) || this.A00 != c3957M5w.A00 || this.A01 != c3957M5w.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC1602L6v.A08((18k.A07(this.A02) + this.A00) * 31, this.A01);
    }

    public String toString() {
        SpotlightItem spotlightItem = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        StringBuilder sbA0t = 001.A0t(spotlightItem, "Spotlight(spotlightItem=");
        AbstractC1603L6w.A1U(sbA0t, i);
        sbA0t.append(", maxIndex=");
        sbA0t.append(i2);
        return 7Bt.A0w(", isStartingWithMemuOnboarding=", sbA0t, false);
    }
}
