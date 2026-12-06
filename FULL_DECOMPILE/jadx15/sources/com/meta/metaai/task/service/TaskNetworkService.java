package com.meta.metaai.task.service;

import X.0Up;
import X.18k;
import X.4HW;
import X.5tF;
import X.AbstractC1601L6u;
import X.InterfaceC6707NSb;
import X.MDQ;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class TaskNetworkService {
    public final 5tF A00;
    public final InterfaceC6707NSb A01;

    public /* synthetic */ TaskNetworkService(InterfaceC6707NSb interfaceC6707NSb) {
        5tF r0 = AbstractC1601L6u.A0N(interfaceC6707NSb);
        this.A01 = interfaceC6707NSb;
        this.A00 = r0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final String A00(MDQ mdq) throws 0Up {
        String str;
        int iOrdinal = mdq.ordinal();
        if (iOrdinal == 0) {
            str = "HOURLY";
        } else if (iOrdinal == 1) {
            str = "DAILY";
        } else if (iOrdinal == 2) {
            str = "WEEKLY";
        } else if (iOrdinal == 3) {
            str = "MONTHLY";
        } else {
            if (iOrdinal != 4) {
                throw 18k.A1A();
            }
            str = "ONE_TIME";
        }
        return 4HW.A15(str);
    }
}
