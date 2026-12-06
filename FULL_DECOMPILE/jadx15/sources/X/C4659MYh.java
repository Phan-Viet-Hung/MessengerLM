package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MYh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4659MYh {
    public C6231N7j A00;
    public boolean A01;
    public final NTB A02;
    public final Scg A03;
    public final Yoq A04;

    public C4659MYh(NTB ntb) {
        csz.A0n(ntb);
        this.A02 = ntb;
        3Bf r3 = Dhh.A0z(this.A01);
        this.A04 = r3;
        NIF nif = new NIF(this, null, 66);
        YMN ymn = new YMN();
        ymn.A01 = r3;
        ymn.A00 = nif;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = NIK.A00(this, ymn, 17);
    }
}
