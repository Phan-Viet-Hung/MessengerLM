package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mbg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4789Mbg {
    public int A00;
    public MEJ A01;
    public MGV A02;

    public C4789Mbg() {
        MGV mgv = MGV.A0l;
        MEJ mej = MEJ.Default;
        this.A02 = mgv;
        this.A01 = mej;
        this.A00 = Integer.MAX_VALUE;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4789Mbg) {
                C4789Mbg c4789Mbg = (C4789Mbg) obj;
                if (!csz.A11() || this.A02 != c4789Mbg.A02 || this.A01 != c4789Mbg.A01 || this.A00 != c4789Mbg.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA07 = 18k.A07(this.A02);
        int iA00 = 2n6.A00();
        return ((AbstractC1600L6t.A06(002.A05(this.A01, AbstractC1604L6x.A03(iA07, iA00)), iA00) + iA00) * 31) + this.A00;
    }

    public String toString() {
        MGV mgv = this.A02;
        MEJ mej = this.A01;
        int i = this.A00;
        StringBuilder sbA0w = 001.A0w("UnifiedResponseViewModelConfig(threadThemeId=", (String) null);
        sbA0w.append(", textType=");
        sbA0w.append(mgv);
        sbA0w.append(", isOutgoingMessage=");
        sbA0w.append(false);
        sbA0w.append(", isStreaming=");
        sbA0w.append(false);
        sbA0w.append(", darkModeConfig=");
        sbA0w.append(mej);
        sbA0w.append(", hasContainerSpacing=");
        sbA0w.append(false);
        sbA0w.append(", enableQuizSection=");
        sbA0w.append((Object) null);
        sbA0w.append(", vStackEnableTruncation=");
        sbA0w.append(false);
        return AbstractC1604L6x.A0j(", vStackMaxVisibleItems=", sbA0w, i);
    }
}
