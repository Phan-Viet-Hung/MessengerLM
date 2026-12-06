package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MXP {
    public InterfaceC6740NTi A00;
    public Integer A01;

    public static final MXP A00(LGG lgg) {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((AbstractC1824LGq) lgg).A03 = EnumC4150MDt.A04;
        EnumC4149MDs enumC4149MDs = EnumC4149MDs.A05;
        ((AbstractC1824LGq) lgg).A02 = enumC4149MDs;
        EnumC4248MHx enumC4248MHx = enumC4149MDs.iconSize;
        csz.A0n(enumC4248MHx);
        Integer numValueOf = Integer.valueOf(enumC4248MHx.mSizeDp);
        MXP mxp = new MXP();
        mxp.A00 = lgg;
        mxp.A01 = numValueOf;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mxp;
    }
}
