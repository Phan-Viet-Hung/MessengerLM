package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lqw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3306Lqw extends 1NX {
    public int A00;
    public emx A01;
    public 2Qs A02;
    public Integer A03;

    public C3306Lqw(emx emxVar, 2Qs r3, Integer num, int i) {
        csz.A0n(emxVar);
        this.A01 = emxVar;
        this.A00 = i;
        this.A02 = r3;
        this.A03 = num;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r10) {
        csz.A0q(r10, 0);
        String strA0I = 2ZT.A0I(r10, this.A00);
        Integer num = this.A03;
        int iIntValue = num != null ? num.intValue() : C4850Mch.A00(this.A01.A0O, 1js.A1h);
        long jA04 = 2J6.A04();
        1PS r0 = r10.A0D;
        return 8hY.A0C(AbstractC1602L6v.A0M(r0.A0B, 4MF.A01(r0), MEL.BODY3), r10, this.A02, strA0I, iIntValue, jA04);
    }
}
