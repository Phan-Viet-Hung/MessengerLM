package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MRY {
    public static final List A00(String str) {
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        String strOptString2;
        if (str == null || str.length() == 0) {
            return QJa.A00;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("references_title");
            if (jSONArrayOptJSONArray2 != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("search_result_uri")) != null) {
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("references_subtitle");
                JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("references_favicon_url");
                1L5 r0 = 1Zw.A0G(Math.min(jSONArrayOptJSONArray2.length(), jSONArrayOptJSONArray.length()));
                ArrayList arrayListA0z = 001.A0z();
                Iterator it = r0.iterator();
                while (it.hasNext()) {
                    int iA06 = 18k.A06(it);
                    String strOptString3 = jSONArrayOptJSONArray2.optString(iA06, "");
                    csz.A0p(strOptString3);
                    C2420Lbh c2420Lbh = null;
                    str = null;
                    str = null;
                    str = null;
                    String str2 = null;
                    c2420Lbh = null;
                    if (strOptString3.length() <= 0 || strOptString3.equals("null")) {
                        strOptString3 = null;
                    }
                    String strOptString4 = jSONArrayOptJSONArray.optString(iA06, "");
                    csz.A0p(strOptString4);
                    if (strOptString4.length() <= 0 || strOptString4.equals("null")) {
                        strOptString4 = null;
                    }
                    if (strOptString3 != null && strOptString4 != null) {
                        if (jSONArrayOptJSONArray3 == null || (strOptString = jSONArrayOptJSONArray3.optString(iA06)) == null || strOptString.length() <= 0 || strOptString.equals("null")) {
                            strOptString = null;
                        }
                        if (jSONArrayOptJSONArray4 != null && (strOptString2 = jSONArrayOptJSONArray4.optString(iA06)) != null && strOptString2.length() > 0 && !strOptString2.equals("null")) {
                            str2 = strOptString2;
                        }
                        C2420Lbh c2420Lbh2 = new C2420Lbh();
                        c2420Lbh2.A02 = strOptString3;
                        c2420Lbh2.A03 = strOptString4;
                        c2420Lbh2.A01 = strOptString;
                        c2420Lbh2.A00 = str2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c2420Lbh = c2420Lbh2;
                    }
                    if (c2420Lbh != null) {
                        arrayListA0z.add(c2420Lbh);
                    }
                }
                return arrayListA0z;
            }
            return QJa.A00;
        } catch (Exception e) {
            0sS.A0I("TopicSubscriptionSourceUtils", "Failed to parse sources JSON", e);
            return QJa.A00;
        }
    }
}
