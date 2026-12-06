package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: X.MMl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4359MMl {
    public FbUserSession A00;

    public void A00(emx emxVar) {
        Context context = emxVar.A00;
        if (context != null) {
            try {
                JSONObject jSONObjectA1B = 001.A1B();
                jSONObjectA1B.put("node_id", "meta_pay_wallet");
                jSONObjectA1B.put("should_skip_transition", "true");
                jSONObjectA1B.put("tab", "1");
                Uri uriBuild = new Uri.Builder().scheme("fb").authority("acredirect").appendQueryParameter("entrypoint", "autofill_browser_settings").appendQueryParameter(QJC.A00(36), "individual_setting").appendQueryParameter(4HV.A00(138), jSONObjectA1B.toString()).build();
                if (uriBuild != null) {
                    0e7.A09(context, 4HW.A0F(uriBuild));
                }
            } catch (JSONException e) {
                0sS.A0H("MPWDeepLinkHelper", "Failed to build Account Center deep link", e);
            }
        }
    }

    public void A01(emx emxVar) {
        Context context = emxVar.A00;
        if (context != null) {
            Intent intent = new Intent();
            intent.setClassName(context, "com.facebook.onsitesignals.autofill.AutofillFullScreenActivity");
            intent.addFlags(268435456);
            intent.putExtra("activity_resource", "browser_settings");
            18l.A0Q().A0A(context, intent);
        }
    }

    public void A02(emx emxVar, String str) {
        csz.A0o(str);
        Context context = emxVar.A00;
        if (context != null) {
            Intent intent = new Intent();
            intent.setClassName(context, "com.facebook.onsitesignals.autofill.AutofillFullScreenActivity");
            intent.putExtra("activity_resource", "open_link");
            intent.putExtra("link_type", (Serializable) duf.A03);
            intent.putExtra("link_url", str);
            0e7.A09(context, intent);
        }
    }
}
