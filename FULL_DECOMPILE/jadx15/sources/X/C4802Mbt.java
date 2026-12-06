package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mbt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4802Mbt {
    public MGY A00;
    public MGY A01;
    public MGY A02;
    public boolean A03;
    public boolean A04;

    public C4802Mbt() {
        MGY mgy = MGY.A3J;
        this.A04 = true;
        this.A01 = mgy;
        this.A02 = mgy;
        this.A00 = mgy;
        this.A03 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4802Mbt) {
                C4802Mbt c4802Mbt = (C4802Mbt) obj;
                if (this.A04 != c4802Mbt.A04 || this.A01 != c4802Mbt.A01 || this.A02 != c4802Mbt.A02 || this.A00 != c4802Mbt.A00 || this.A03 != c4802Mbt.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0A = 4HW.A0A(this.A04);
        int iA00 = 2n6.A00();
        return 2n6.A03(this.A03, AbstractC1600L6t.A06(002.A05(this.A02, 002.A05(this.A01, (AbstractC1604L6x.A03(iA0A, iA00) + iA00) * 31)), 002.A04(this.A00))) + iA00;
    }

    public String toString() {
        boolean z = this.A04;
        MGY mgy = this.A01;
        MGY mgy2 = this.A02;
        MGY mgy3 = this.A00;
        boolean z2 = this.A03;
        StringBuilder sbA0u = 18l.A0u("MetaAIContentUIConfig(useBackgroundForPicker=", z);
        sbA0u.append(", usePickerLeftAddOn=");
        sbA0u.append(false);
        sbA0u.append(", usePickerRightAddOn=");
        sbA0u.append(false);
        sbA0u.append(", shouldVerticallyAlignInputLabels=");
        sbA0u.append(false);
        sbA0u.append(", textInputFocussedBorderColor=");
        sbA0u.append(mgy);
        sbA0u.append(", textInputUnfoccusedBorderColor=");
        sbA0u.append(mgy2);
        sbA0u.append(", textInputBackgroundColor=");
        sbA0u.append(mgy3);
        sbA0u.append(", textInputBorderWidth=");
        sbA0u.append(0);
        sbA0u.append(", showBorderDivider=");
        sbA0u.append(z2);
        return 7Bt.A0w(", addSpaceBetweenDateTimePicker=", sbA0u, false);
    }
}
