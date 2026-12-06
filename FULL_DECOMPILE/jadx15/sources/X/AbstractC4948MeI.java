package X;

import org.json.JSONObject;

/* JADX INFO: renamed from: X.MeI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4948MeI {
    public static final C5152Mhr A00(LMP lmp) {
        String strA0E = lmp.A0E("url");
        String strA0E2 = lmp.A0E("mime_type");
        JSONObject jSONObject = lmp.A00;
        return new C5152Mhr(strA0E, lmp.A0E("url_fallback"), strA0E2, lmp.A0E("media_id"), null, jSONObject.optInt("width"), jSONObject.optInt("height"), lmp.A04("expiration_timestamp_ms"));
    }

    public static final C5152Mhr A01(LMP lmp, MQ0 mq0) {
        String strA0E;
        if (lmp == null || (strA0E = lmp.A0E("url")) == null) {
            return null;
        }
        String strA0E2 = lmp.A0E("mime_type");
        JSONObject jSONObject = lmp.A00;
        return new C5152Mhr(strA0E, lmp.A0E("url_fallback"), strA0E2, lmp.A0E("media_id"), mq0, jSONObject.optInt("width"), jSONObject.optInt("height"), lmp.A04("expiration_timestamp_ms"));
    }
}
