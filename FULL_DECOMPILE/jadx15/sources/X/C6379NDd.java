package X;

/* JADX INFO: renamed from: X.NDd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6379NDd implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        Integer num;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != 1913990470) {
            return null;
        }
        String string = AbstractC1602L6v.A0y(MFN.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "type", lm3.A00).toString();
        if (string.equals("HORIZONTAL_LINE")) {
            num = 0Rv.A00;
        } else {
            if (!string.equals("DOT")) {
                throw 001.A0O(string);
            }
            num = 0Rv.A01;
        }
        N5T n5t = new N5T();
        n5t.A00 = num;
        n5t.A01 = QJa.A00;
        return C5307Mm5.A03(n5t);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof N5T) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N5T) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
