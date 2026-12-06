package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mm6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5308Mm6 {
    public C5287MlS A00;
    public C4816Mc8 A01;
    public MJG A02;
    public MJH A03;
    public MJI A04;
    public MUP A05;
    public Integer A06;
    public Integer A07;
    public boolean A08;
    public boolean A09;

    public C5308Mm6() {
        C5287MlS c5287MlS = new C5287MlS(null, null, C1655L8w.A01(54), C1655L8w.A01(55));
        this.A05 = null;
        this.A02 = null;
        this.A01 = null;
        this.A07 = null;
        this.A06 = null;
        this.A03 = null;
        this.A04 = null;
        this.A00 = c5287MlS;
        this.A09 = false;
        this.A08 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C4816Mc8 A00(Yoq yoq) {
        return ((C5308Mm6) yoq.getValue()).A01;
    }

    public static /* synthetic */ C5308Mm6 A01(C4816Mc8 c4816Mc8, MJG mjg, MJH mjh, MJI mji, MUP mup, C5308Mm6 c5308Mm6, Integer num, Integer num2, int i, boolean z) {
        if ((i & 1) != 0) {
            mup = c5308Mm6.A05;
        }
        if ((i & 2) != 0) {
            mjg = c5308Mm6.A02;
        }
        if ((i & 4) != 0) {
            c4816Mc8 = c5308Mm6.A01;
        }
        if ((i & 8) != 0) {
            num = c5308Mm6.A07;
        }
        if ((i & 16) != 0) {
            num2 = c5308Mm6.A06;
        }
        if ((i & 32) != 0) {
            mjh = c5308Mm6.A03;
        }
        if ((i & 64) != 0) {
            mji = c5308Mm6.A04;
        }
        C5287MlS c5287MlS = c5308Mm6.A00;
        boolean z2 = c5308Mm6.A09;
        if ((i & 512) != 0) {
            z = c5308Mm6.A08;
        }
        csz.A0k(c5287MlS);
        C5308Mm6 c5308Mm7 = new C5308Mm6();
        c5308Mm7.A05 = mup;
        c5308Mm7.A02 = mjg;
        c5308Mm7.A01 = c4816Mc8;
        c5308Mm7.A07 = num;
        c5308Mm7.A06 = num2;
        c5308Mm7.A03 = mjh;
        c5308Mm7.A04 = mji;
        c5308Mm7.A00 = c5287MlS;
        c5308Mm7.A09 = z2;
        c5308Mm7.A08 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5308Mm7;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5308Mm6) {
                C5308Mm6 c5308Mm6 = (C5308Mm6) obj;
                if (!csz.areEqual(this.A05, c5308Mm6.A05) || !csz.areEqual(this.A02, c5308Mm6.A02) || !csz.areEqual(this.A01, c5308Mm6.A01) || !csz.areEqual(this.A07, c5308Mm6.A07) || !csz.areEqual(this.A06, c5308Mm6.A06) || !csz.areEqual(this.A03, c5308Mm6.A03) || !csz.areEqual(this.A04, c5308Mm6.A04) || !csz.areEqual(this.A00, c5308Mm6.A00) || this.A09 != c5308Mm6.A09 || this.A08 != c5308Mm6.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A08, 2n6.A03(this.A09, 002.A05(this.A00, ((((((((((((002.A04(this.A05) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A07)) * 31) + 002.A04(this.A06)) * 31) + 002.A04(this.A03)) * 31) + 18l.A04(this.A04)) * 31)));
    }

    public String toString() {
        MUP mup = this.A05;
        MJG mjg = this.A02;
        C4816Mc8 c4816Mc8 = this.A01;
        Integer num = this.A07;
        Integer num2 = this.A06;
        MJH mjh = this.A03;
        MJI mji = this.A04;
        C5287MlS c5287MlS = this.A00;
        boolean z = this.A09;
        boolean z2 = this.A08;
        StringBuilder sbA0t = 001.A0t(mup, "TaskUIState(taskManagementState=");
        sbA0t.append(", fddTaskConfirmationState=");
        sbA0t.append(mjg);
        sbA0t.append(", inProgressTask=");
        sbA0t.append(c4816Mc8);
        sbA0t.append(", editTaskIndex=");
        sbA0t.append(num);
        sbA0t.append(", deleteTaskIndex=");
        sbA0t.append(num2);
        sbA0t.append(", promptContent=");
        sbA0t.append(mjh);
        sbA0t.append(", taskEditState=");
        sbA0t.append(mji);
        sbA0t.append(", errorInfo=");
        sbA0t.append(c5287MlS);
        sbA0t.append(", showTaskEditSheet=");
        sbA0t.append(z);
        return 7Bt.A0w(", hasUserInteractedWithInput=", sbA0t, z2);
    }
}
