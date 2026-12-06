package X;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEH implements NTJ {
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        List listA1O;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != -1047686426) {
            return null;
        }
        JSONObject jSONObject = lm3.A00;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("trusted_sources");
        if (jSONArrayOptJSONArray != null) {
            ImmutableList.Builder builderA0q = 7Br.A0q();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                builderA0q.add(jSONArrayOptJSONArray.optString(i));
            }
            ImmutableList immutableListBuild = builderA0q.build();
            if (immutableListBuild == null || (listA1O = QJb.A1O(immutableListBuild)) == null) {
                listA1O = QJa.A00;
            }
        } else {
            listA1O = QJa.A00;
        }
        return C5307Mm5.A02(new C6194N5y(4HW.A16(jSONObject, "payload"), 4HX.A0n(jSONObject, "url"), listA1O));
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof C6194N5y) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof C6194N5y) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
