package X;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LMM extends L76 implements 4YK {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LMM(JSONObject jSONObject) {
        super(jSONObject);
        csz.A0n(jSONObject);
    }

    public LKM A0H() {
        L76 l76A05 = A05(C1909LKk.class, "location");
        if (l76A05 != null) {
            return new LKM(l76A05.A00);
        }
        return null;
    }
}
