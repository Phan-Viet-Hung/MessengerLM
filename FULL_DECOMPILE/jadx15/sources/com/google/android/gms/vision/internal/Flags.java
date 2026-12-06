package com.google.android.gms.vision.internal;

import X.001;
import X.C4287MJk;
import X.C5021MfU;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class Flags {
    public static final C4287MJk A00;

    static {
        C5021MfU c5021MfU;
        Boolean boolA0M = 001.A0M();
        C4287MJk c4287MJk = new C4287MJk();
        c4287MJk.A00 = boolA0M;
        synchronized (C5021MfU.class) {
            c5021MfU = C5021MfU.A01;
        }
        c5021MfU.A00.A00.add(c4287MJk);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c4287MJk;
    }
}
