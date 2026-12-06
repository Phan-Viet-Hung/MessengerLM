package X;

import java.util.Collections;

/* JADX INFO: renamed from: X.NDm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6388NDm implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        N6F n6fA00;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != 1506934596 || (n6fA00 = MT1.A00(new LK9(lm3.A00))) == null) {
            return null;
        }
        return C5307Mm5.A02(new C6185N5p(Collections.singletonList(n6fA00)));
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return !(interfaceC6732NTa instanceof N6F) ? null : 200;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N6F) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
