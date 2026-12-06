package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NE9 implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        CGd cGd;
        CGa cGaA0J;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQD) || (cGd = ((NQD) abstractC4550MUbA00).A00) == null || (cGaA0J = cGd.A0J()) == null) {
            return null;
        }
        LM3 lm3 = new LM3(cGaA0J.A0H().A00);
        C5086Mgk c5086Mgk = C5086Mgk.A00;
        NQE nqe = new NQE();
        nqe.A00 = lm3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5086Mgk.A01(new C5146Mhl(c5146Mhl.A02, null, c5146Mhl.A03, nqe, c5146Mhl.A05, c5146Mhl.A00, c5146Mhl.A06));
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        return null;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        return null;
    }
}
