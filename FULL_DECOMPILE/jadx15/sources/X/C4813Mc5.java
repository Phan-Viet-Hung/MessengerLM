package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mc5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4813Mc5 {
    public C4736Mao A00;
    public C5123MhN A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public boolean A05;

    public C4813Mc5() {
        C4736Mao c4736Mao = new C4736Mao();
        c4736Mao.A00 = 3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Integer num = 0Rv.A00;
        Integer num2 = 0Rv.A01;
        C5123MhN c5123MhN = new C5123MhN();
        c5123MhN.A01 = 350;
        c5123MhN.A02 = true;
        c5123MhN.A00 = 16;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c4736Mao;
        this.A02 = num;
        this.A03 = num;
        this.A05 = false;
        this.A04 = num2;
        this.A01 = c5123MhN;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4813Mc5) {
                C4813Mc5 c4813Mc5 = (C4813Mc5) obj;
                if (!csz.areEqual(this.A00, c4813Mc5.A00) || this.A02 != c4813Mc5.A02 || this.A03 != c4813Mc5.A03 || this.A05 != c4813Mc5.A05 || this.A04 != c4813Mc5.A04 || !csz.areEqual(this.A01, c4813Mc5.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA07 = 18k.A07(this.A00);
        int iIntValue = this.A02.intValue();
        int iA0I = Dhl.A0I(1 != iIntValue ? "START" : "END", iIntValue, iA07);
        int iIntValue2 = this.A03.intValue();
        int iA03 = 2n6.A03(this.A05, Dhl.A0I(1 != iIntValue2 ? "RESOURCE" : "CANVAS", iIntValue2, iA0I));
        int iIntValue3 = this.A04.intValue();
        return 18k.A08(this.A01, Dhl.A0I(1 != iIntValue3 ? "TOP" : "CENTER", iIntValue3, iA03));
    }

    public String toString() {
        String str;
        String str2;
        String str3;
        C4736Mao c4736Mao = this.A00;
        Integer num = this.A02;
        Integer num2 = this.A03;
        boolean z = this.A05;
        Integer num3 = this.A04;
        C5123MhN c5123MhN = this.A01;
        StringBuilder sbA0t = 001.A0t(c4736Mao, "MetaAIPlannerUIConfig(badgeContainerConfig=");
        sbA0t.append(", iconAlignment=");
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "START" : "END";
        } else {
            str = "null";
        }
        sbA0t.append(str);
        sbA0t.append(", iconMode=");
        if (num2 != null) {
            str2 = 1 - num2.intValue() != 0 ? "RESOURCE" : "CANVAS";
        } else {
            str2 = "null";
        }
        sbA0t.append(str2);
        sbA0t.append(", showStopButton=");
        sbA0t.append(z);
        sbA0t.append(", stepHeaderAlignment=");
        if (num3 != null) {
            str3 = 1 - num3.intValue() != 0 ? "TOP" : "CENTER";
        } else {
            str3 = "null";
        }
        sbA0t.append(str3);
        return 18n.A0U(c5123MhN, ", stepConfig=", sbA0t);
    }
}
