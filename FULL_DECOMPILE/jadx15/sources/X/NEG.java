package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEG implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if ((abstractC4550MUbA00 instanceof NQE) && (lm3 = ((NQE) abstractC4550MUbA00).A00) != null && 4HX.A04(lm3) == -1802682238) {
            return C5307Mm5.A02(new C6187N5r(4HW.A16(lm3.A00, "text")));
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        if (interfaceC6732NTa instanceof C6187N5r) {
            return AbstractC1601L6u.A0x(((C6187N5r) interfaceC6732NTa).A00);
        }
        return null;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        csz.A0q(c4797Mbo, 0);
        InterfaceC6732NTa interfaceC6732NTa = c4797Mbo.A01.A00;
        if (!(interfaceC6732NTa instanceof C6187N5r)) {
            return null;
        }
        MO4 mo4A00 = AbstractC4552MUd.A00(((C6187N5r) interfaceC6732NTa).A00, c4797Mbo.A00, false);
        String string = mo4A00.A00.toString();
        boolean z = mo4A00.A01;
        csz.A0q(string, 0);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!z) {
            return C4797Mbo.A00(c4797Mbo);
        }
        C5307Mm5 c5307Mm5A02 = C5307Mm5.A02(new C6187N5r(string.toString()));
        NQA nqa = new NQA();
        nqa.A00 = c5307Mm5A02;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nqa;
    }
}
