package X;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEB implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE)) {
            return null;
        }
        LM3 lm3 = ((NQE) abstractC4550MUbA00).A00;
        if (4HX.A04(lm3) != -1309824918) {
            return null;
        }
        JSONObject jSONObject = lm3.A00;
        String strA16 = 4HW.A16(jSONObject, "task_id");
        if (QJX.A19(strA16)) {
            return null;
        }
        String strA17 = 4HW.A16(jSONObject, "title");
        String strA18 = 4HW.A16(jSONObject, "subtitle");
        String strA0n = 4HX.A0n(jSONObject, "prompt_to_run");
        long jOptInt = jSONObject.optInt("version");
        String strA0n2 = 4HX.A0n(jSONObject, "status");
        Long lValueOf = Long.valueOf(jOptInt);
        C6179N5j c6179N5j = new C6179N5j();
        c6179N5j.A05 = strA16;
        c6179N5j.A06 = strA17;
        c6179N5j.A04 = strA18;
        c6179N5j.A02 = strA0n;
        c6179N5j.A03 = strA0n2;
        c6179N5j.A00 = lValueOf;
        c6179N5j.A01 = "scheduled_task";
        c6179N5j.A07 = QJa.A00;
        return C5307Mm5.A03(c6179N5j);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof C6179N5j) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof C6179N5j) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
