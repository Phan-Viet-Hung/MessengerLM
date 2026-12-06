package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZs {
    public 1Jx A00;
    public 1Jx A01;
    public 2JS A02 = 2JS.A04;
    public 2JR A03 = 2JR.A06;

    public final MYY A00() {
        1Jx r4 = this.A00;
        1Jx r3 = this.A01;
        2JS r2 = this.A02;
        2JR r0 = this.A03;
        MYY myy = new MYY();
        myy.A00 = r4;
        myy.A01 = r3;
        myy.A02 = r2;
        myy.A03 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return myy;
    }
}
