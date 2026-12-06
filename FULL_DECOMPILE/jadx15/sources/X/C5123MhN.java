package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MhN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5123MhN {
    public int A01 = 350;
    public boolean A02 = true;
    public int A00 = 16;

    public C5123MhN() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C4813Mc5 A00(C4736Mao c4736Mao, Integer num, boolean z) {
        C5123MhN c5123MhN = new C5123MhN();
        c5123MhN.A01 = 350;
        c5123MhN.A02 = true;
        c5123MhN.A00 = 16;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4813Mc5 c4813Mc5 = new C4813Mc5();
        c4813Mc5.A00 = c4736Mao;
        c4813Mc5.A02 = num;
        c4813Mc5.A03 = num;
        c4813Mc5.A05 = z;
        c4813Mc5.A04 = num;
        c4813Mc5.A01 = c5123MhN;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4813Mc5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5123MhN) {
                C5123MhN c5123MhN = (C5123MhN) obj;
                if (this.A01 != c5123MhN.A01 || this.A02 != c5123MhN.A02 || !csz.A11() || this.A00 != c5123MhN.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (2n6.A03(this.A02, this.A01 * 31) * 31) + this.A00;
    }

    public String toString() {
        int i = this.A01;
        boolean z = this.A02;
        int i2 = this.A00;
        StringBuilder sbA0s = 001.A0s(i, "MetaAIPlannerStepConfig(transitionDurationMs=");
        sbA0s.append(", showLearnMoreInSingleStep=");
        sbA0s.append(z);
        sbA0s.append(", learnMoreUri=");
        sbA0s.append((String) null);
        return AbstractC1604L6x.A0j(", singleStepContentPaddingDp=", sbA0s, i2);
    }
}
