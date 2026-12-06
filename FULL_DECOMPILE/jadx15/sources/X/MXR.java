package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MXR {
    public float A00;
    public InterfaceC6740NTi A01;

    public static final MXR A00(LGB lgb) {
        ((AbstractC1825LGr) lgb).A01 = EnumC4126MCv.A03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MXR mxr = new MXR();
        mxr.A01 = lgb;
        mxr.A00 = 33.333336f;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mxr;
    }
}
