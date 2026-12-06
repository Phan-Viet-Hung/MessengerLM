package X;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NE4 implements NTJ {
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        Integer num;
        int iOrdinal;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != 590006504) {
            return null;
        }
        JSONObject jSONObject = lm3.A00;
        String strA0n = 4HX.A0n(jSONObject, "header");
        Integer numA0n = 4HW.A0n("current_step", jSONObject);
        Integer numA0n2 = 4HW.A0n(Nc0.A00(102), jSONObject);
        EnumC4187MFf enumC4187MFf = (EnumC4187MFf) 4HX.A0b(EnumC4187MFf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "status", jSONObject);
        if (enumC4187MFf == null || (iOrdinal = enumC4187MFf.ordinal()) == 3) {
            num = 0Rv.A00;
        } else if (iOrdinal == 2) {
            num = 0Rv.A01;
        } else if (iOrdinal == 1) {
            num = 0Rv.A0C;
        } else if (iOrdinal == 4) {
            num = 0Rv.A0N;
        } else {
            num = 0Rv.A00;
        }
        return C5307Mm5.A02(new N64(numA0n, numA0n2, num, strA0n));
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof N64) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N64) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
