package X;

import android.net.Uri;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MT2 {
    public static final C4834McQ A00(Uri uri, LMP lmp, Double d, String str, String str2, String str3, double d2, double d3) {
        Integer numA0n;
        Integer numA0n2;
        int iHashCode;
        if (lmp != null) {
            JSONObject jSONObject = lmp.A00;
            numA0n = 4HW.A0n("height", jSONObject);
            numA0n2 = 4HW.A0n("width", jSONObject);
            iHashCode = lmp.hashCode();
        } else {
            numA0n = null;
            numA0n2 = null;
            iHashCode = 0;
        }
        return new C4834McQ(uri, Float.valueOf((float) d2), Float.valueOf((float) d3), d != null ? Float.valueOf((float) d.doubleValue()) : null, numA0n, numA0n2, Long.valueOf(iHashCode), "RichResponseLatexUtils", str, str2, str3);
    }
}
