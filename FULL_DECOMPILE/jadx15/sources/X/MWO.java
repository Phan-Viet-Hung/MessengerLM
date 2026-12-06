package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MWO {
    public InterfaceC6740NTi A00;

    public static final MWO A00(LGD lgd) {
        ((AbstractC1825LGr) lgd).A01 = EnumC4126MCv.A03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MWO mwo = new MWO();
        mwo.A00 = lgd;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mwo;
    }
}
