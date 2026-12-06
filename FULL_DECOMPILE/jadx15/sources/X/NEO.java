package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEO implements NTJ, DY2 {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if ((abstractC4550MUbA00 instanceof NQE) && (lm3 = ((NQE) abstractC4550MUbA00).A00) != null && 4HX.A04(lm3) == -1467746608) {
            return C5307Mm5.A02(C5238MkJ.A00.A02(new LKT(lm3.A00)));
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        N6B n6b;
        csz.A0n(interfaceC6732NTa);
        if (interfaceC6732NTa instanceof N6B) {
            n6b = (N6B) interfaceC6732NTa;
        } else {
            if (!(interfaceC6732NTa instanceof C6175N5f)) {
                return null;
            }
            n6b = ((C6175N5f) interfaceC6732NTa).A01;
        }
        return AbstractC1601L6u.A0x(n6b.A00.A00);
    }

    public CharSequence DFf(Context context, CGZ cgz) {
        csz.A0q(cgz, 0);
        if (4HX.A04(cgz) != -1467746608) {
            return null;
        }
        return C5285MlC.A00(QJX.A0x(new LKT(cgz.A00).A0F("text"), new char[]{' '}));
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        InterfaceC6732NTa interfaceC6732NTaA01 = C5307Mm5.A01(c4797Mbo);
        if (!(interfaceC6732NTaA01 instanceof N6B)) {
            if (interfaceC6732NTaA01 instanceof C6175N5f) {
                return C4797Mbo.A00(c4797Mbo);
            }
            return null;
        }
        N6B n6b = (N6B) interfaceC6732NTaA01;
        int i = c4797Mbo.A00;
        C6175N5f c6175N5f = new C6175N5f();
        c6175N5f.A01 = n6b;
        c6175N5f.A00 = i;
        c6175N5f.A02 = n6b.A01;
        c6175N5f.A04 = true;
        c6175N5f.A03 = n6b.A02;
        C5307Mm5 c5307Mm5A03 = C5307Mm5.A03(c6175N5f);
        NQA nqa = new NQA();
        nqa.A00 = c5307Mm5A03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nqa;
    }
}
