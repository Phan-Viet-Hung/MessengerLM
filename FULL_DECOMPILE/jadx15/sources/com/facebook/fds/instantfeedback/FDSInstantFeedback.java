package com.facebook.fds.instantfeedback;

import X.0Rv;
import X.1PS;
import X.AbstractC4862Mct;
import X.AbstractC5347Mmr;
import X.C1822LGo;
import X.C1845LHy;
import X.C2355Lae;
import X.C5072MgU;
import X.C5210Mjm;
import X.EnumC4114MCj;
import X.LI4;
import X.MMk;
import X.MXK;
import X.NS7;
import X.csz;
import com.facebook.common.callercontext.CallerContext;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSInstantFeedback {
    public final MMk A00;

    public FDSInstantFeedback(C2355Lae c2355Lae, NS7 ns7, C5072MgU c5072MgU, 1PS r13) {
        C5210Mjm c5210MjmA01;
        csz.A0n(r13);
        MXK mxk = MXK.A01;
        C1822LGo c1822LGo = new C1822LGo(r13);
        LI4 li4A01 = c5072MgU.A01();
        if (li4A01.A02 == null) {
            ((AbstractC5347Mmr) c1822LGo).A00 = true;
        } else {
            c1822LGo.A04 = li4A01;
        }
        if (c2355Lae != null) {
            C1845LHy c1845LHy = new C1845LHy(r13);
            c1845LHy.A00 = EnumC4114MCj.A02;
            c1845LHy.A0X(c2355Lae.A00);
            c5210MjmA01 = C5210Mjm.A01(c1845LHy);
        } else {
            c5210MjmA01 = null;
        }
        c1822LGo.A02 = c5210MjmA01;
        c1822LGo.A03 = ns7 != null ? ns7.Dsb(r13) : null;
        c1822LGo.A06 = 0Rv.A00;
        c1822LGo.A05 = null;
        this.A00 = AbstractC4862Mct.A00(CallerContext.A08, mxk, c1822LGo, null, null, r13, null);
    }
}
