package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MhO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5124MhO {
    public static final C5124MhO A03;
    public String A00 = null;
    public boolean A02 = true;
    public boolean A01 = true;

    static {
        C5124MhO c5124MhO = new C5124MhO();
        c5124MhO.A00 = null;
        c5124MhO.A02 = true;
        c5124MhO.A01 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c5124MhO;
    }

    public C5124MhO() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5124MhO) {
                C5124MhO c5124MhO = (C5124MhO) obj;
                if (!csz.areEqual(this.A00, c5124MhO.A00) || this.A02 != c5124MhO.A02 || this.A01 != c5124MhO.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 2n6.A03(this.A02, 4HW.A07(this.A00) * 31));
    }

    public String toString() {
        String str = this.A00;
        boolean z = this.A02;
        boolean z2 = this.A01;
        StringBuilder sbA0t = 001.A0t((Object) null, "MapDisplayOptions(radiusCircle=");
        sbA0t.append(", polylineEncodedString=");
        sbA0t.append(str);
        sbA0t.append(", showMarkers=");
        sbA0t.append(z);
        return 7Bt.A0w(", showCarouselOverlay=", sbA0t, z2);
    }
}
