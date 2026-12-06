package com.facebook.messaging.socialmessenger.creation.audience.logic;

import X.04M;
import X.0MK;
import X.0sS;
import X.18k;
import X.18w;
import X.1HI;
import X.5Bx;
import X.7Hy;
import X.C5786MvW;
import X.FYC;
import X.InterfaceC6657NQc;
import X.NHd;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StoredAudienceListResolver {
    public final 0MK A00 = 18w.A00(165514);

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    public final Object A00(FbUserSession fbUserSession, String str, 5Bx r14, boolean z) {
        FYC fyc;
        if (r14 instanceof FYC) {
            fyc = (FYC) r14;
            if (fyc.$t == 4) {
                int i = fyc.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    fyc.A00 = i - Integer.MIN_VALUE;
                } else {
                    fyc = new FYC(this, r14, 4);
                }
            } else {
                fyc = new FYC(this, r14, 4);
            }
        } else {
            fyc = new FYC(this, r14, 4);
        }
        Object objA00 = fyc.A03;
        1HI r1 = 1HI.A02;
        int i2 = fyc.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA00);
                NHd nHd = new NHd(fbUserSession, this, str, null, 1, z);
                fyc.A01 = null;
                fyc.A02 = null;
                fyc.A05 = z;
                fyc.A00 = 1;
                objA00 = 7Hy.A00(fyc, nHd);
                if (objA00 == r1) {
                    return r1;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(objA00);
            }
            InterfaceC6657NQc interfaceC6657NQc = (InterfaceC6657NQc) objA00;
            return interfaceC6657NQc == null ? C5786MvW.A00 : interfaceC6657NQc;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            0sS.A0N("StoredAudienceListResolver", e2, "Failed to resolve the stored Share with audience");
            return C5786MvW.A00;
        }
    }
}
