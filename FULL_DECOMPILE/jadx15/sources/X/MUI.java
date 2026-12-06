package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MUI {
    public static final String A00(C6182N5m c6182N5m, java.util.Map map) {
        String str;
        boolean zA1Y = ANS.A1Y(c6182N5m, map);
        Object obj = map.get("is_bot_signature_verified");
        Boolean boolValueOf = Boolean.valueOf(zA1Y);
        if (!csz.areEqual(obj, boolValueOf) && !csz.areEqual(map.get("is_valid_sender"), boolValueOf) && !csz.A1A(map.get("is_forwarded_message")) && c6182N5m.A02 == 0Rv.A00 && c6182N5m.A03 == 0Rv.A01 && (c6182N5m.A01 instanceof N5O) && (str = c6182N5m.A06) != null && str.length() > 0) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if ('0' <= cCharAt && cCharAt < ':') {
                }
            }
            return str;
        }
        return null;
    }
}
