package X;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LMP extends L76 implements 4YK {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LMP(JSONObject jSONObject) {
        super(jSONObject);
        csz.A0n(jSONObject);
    }

    public static LMP A02(L76 l76) {
        return new LMP(l76.A00);
    }
}
