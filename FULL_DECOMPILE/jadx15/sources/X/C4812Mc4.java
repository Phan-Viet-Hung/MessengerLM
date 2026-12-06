package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mc4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4812Mc4 {
    public boolean A03 = false;
    public int A01 = 0;
    public boolean A04 = false;
    public int A00 = 0;
    public boolean A02 = false;
    public boolean A05 = false;

    public C4812Mc4() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4812Mc4) {
                C4812Mc4 c4812Mc4 = (C4812Mc4) obj;
                if (this.A03 != c4812Mc4.A03 || this.A01 != c4812Mc4.A01 || this.A04 != c4812Mc4.A04 || this.A00 != c4812Mc4.A00 || this.A02 != c4812Mc4.A02 || this.A05 != c4812Mc4.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A05, 2n6.A03(this.A02, AbstractC1600L6t.A06(2n6.A03(this.A04, (4HW.A0A(this.A03) + this.A01) * 31), this.A00))) + 2n6.A00();
    }

    public String toString() {
        boolean z = this.A03;
        int i = this.A01;
        boolean z2 = this.A04;
        int i2 = this.A00;
        boolean z3 = this.A02;
        boolean z4 = this.A05;
        StringBuilder sbA0s = 001.A0s(0, "MetaAiMapConfig(inlineViewMode=");
        sbA0s.append(", fullScreenViewMode=");
        sbA0s.append(0);
        sbA0s.append(", isMarkerAnimationEnabled=");
        sbA0s.append(z);
        sbA0s.append(", markerType=");
        sbA0s.append(i);
        sbA0s.append(", isViewCachingEnabled=");
        sbA0s.append(z2);
        sbA0s.append(", inlineRenderingType=");
        sbA0s.append(i2);
        sbA0s.append(", fullScreenRenderingType=");
        sbA0s.append(0);
        sbA0s.append(", isInlineMapInteractionLocked=");
        sbA0s.append(z3);
        sbA0s.append(", showMarkerLabels=");
        sbA0s.append(z4);
        return 7Bt.A0w(", isFitCameraToPlacesEnabled=", sbA0s, false);
    }
}
