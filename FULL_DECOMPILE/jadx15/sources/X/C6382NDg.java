package X;

import org.json.JSONObject;

/* JADX INFO: renamed from: X.NDg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6382NDg implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        if ((abstractC4550MUb instanceof NQE) && (lm3 = ((NQE) abstractC4550MUb).A00) != null && 4HX.A04(lm3) == -1023598215) {
            JSONObject jSONObject = lm3.A00;
            String strA16 = 4HW.A16(jSONObject, "title");
            String strA17 = 4HW.A16(jSONObject, "url");
            if (strA16.length() != 0 && strA17.length() != 0) {
                return C5307Mm5.A02(new N6B(new C4853Mck(AbstractC1600L6t.A12("📎 [", strA16, "](", strA17), QJa.A00), null, null, null, null, null, null, false));
            }
        }
        return null;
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
