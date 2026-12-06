package X;

import com.facebook.common.callercontext.CallerContext;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lgw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2686Lgw extends 1NX {
    public 5nA A00;
    public boolean A01;

    public 1Jx render(2Gk r6) {
        csz.A0n(r6);
        1PS r4 = Fv5.A0E(1k7.A02(r6.A0D.A0B));
        C1810LGc c1810LGc = new C1810LGc(r4);
        c1810LGc.A01 = ME2.A03;
        MJZ mjz = new MJZ();
        mjz.A00 = 2132476181;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1810LGc.A00 = mjz;
        c1810LGc.A02 = ME9.NETWORK_ERROR;
        LGJ lgj = new LGJ(r4);
        lgj.A0V(2132023380);
        lgj.A07 = this.A00;
        lgj.A05 = MEC.A04;
        lgj.A04 = MDy.A02;
        lgj.A06 = EnumC4139MDi.A02;
        C4277MJa c4277MJa = new C4277MJa();
        c4277MJa.A00 = lgj;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1810LGc.A03 = c4277MJa;
        c1810LGc.A07 = AbstractC5347Mmr.A0M(c1810LGc, 2132040304);
        if (this.A01) {
            c1810LGc.A01 = ME2.A04;
        }
        1Jx r0 = c1810LGc.A0D(CallerContext.A0A("FbShortsEndOfFeedErrorComponent"));
        if (r0 != null) {
            return r0;
        }
        throw 001.A0P();
    }
}
