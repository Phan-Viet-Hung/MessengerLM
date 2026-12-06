package X;

import org.json.JSONObject;

/* JADX INFO: renamed from: X.NDa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6376NDa implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        String strOptString;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != -1764220598) {
            return null;
        }
        JSONObject jSONObject = lm3.A00;
        String strA16 = 4HW.A16(jSONObject, "prompt_text");
        String strA0n = 4HX.A0n(jSONObject, "intent_category");
        MG5 mg5 = (MG5) 4HX.A0b(MG5.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 4HV.A00(75), jSONObject);
        String strA00 = 4HV.A00(81);
        if (jSONObject.isNull(strA00) || (strOptString = jSONObject.optString(strA00)) == null || QJX.A19(strOptString)) {
            strOptString = null;
        }
        return C5307Mm5.A02(new N67(mg5, null, strA16, strA0n, null, strOptString));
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
