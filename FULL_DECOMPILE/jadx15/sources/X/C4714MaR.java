package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MaR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4714MaR {
    public int A00;
    public C5077MgZ A01;
    public EnumC4248MHx A02;
    public EnumC4250MHz A03;
    public MCB A04;

    public C4714MaR(C5077MgZ c5077MgZ, EnumC4248MHx enumC4248MHx, EnumC4250MHz enumC4250MHz, MCB mcb, int i) {
        HqD.A1P(c5077MgZ, enumC4250MHz, enumC4248MHx, mcb);
        this.A01 = c5077MgZ;
        this.A03 = enumC4250MHz;
        this.A02 = enumC4248MHx;
        this.A00 = i;
        this.A04 = mcb;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && 002.A0r(obj, this)) {
                C4714MaR c4714MaR = (C4714MaR) obj;
                if (this.A04 != c4714MaR.A04 || this.A00 != c4714MaR.A00 || !this.A01.equals(c4714MaR.A01) || this.A03 != c4714MaR.A03 || this.A02 != c4714MaR.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        ady adyVar = this.A01.A00;
        int iOrdinal = (this.A04.ordinal() * 31) + this.A00;
        if (adyVar != null) {
            iOrdinal = (iOrdinal * 31) + adyVar.ordinal();
        }
        return (((iOrdinal * 31) + this.A03.ordinal()) * 31) + this.A02.ordinal();
    }
}
