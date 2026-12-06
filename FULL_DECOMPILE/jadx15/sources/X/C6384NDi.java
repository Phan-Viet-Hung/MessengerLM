package X;

import org.json.JSONObject;

/* JADX INFO: renamed from: X.NDi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6384NDi implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        Integer num;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != -2127476802) {
            return null;
        }
        JSONObject jSONObject = lm3.A00;
        String str = c5146Mhl.A02;
        String strA16 = 4HW.A16(jSONObject, "cta_text");
        Integer[] numArrA00 = 0Rv.A00(8);
        int length = numArrA00.length;
        for (int i = 0; i < length; i++) {
            num = numArrA00[i];
            if (AbstractC4539MTq.A00(num).equals(AbstractC1602L6v.A0y(MFQ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "cta_type", jSONObject).toString())) {
                return C5307Mm5.A02(new N65(num, str, strA16, 4HX.A0n(jSONObject, "cta_url"), c5146Mhl.A03));
            }
        }
        num = null;
        return C5307Mm5.A02(new N65(num, str, strA16, 4HX.A0n(jSONObject, "cta_url"), c5146Mhl.A03));
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof N65) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N65) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
