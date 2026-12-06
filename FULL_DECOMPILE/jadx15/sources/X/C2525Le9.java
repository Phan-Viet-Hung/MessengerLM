package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: X.Le9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2525Le9 extends DataClassSuper implements Sde {
    public String A00;
    public JSONObject A01;

    public String B0V() {
        return this.A00;
    }

    public String FK5() {
        return 18k.A0w(FK6());
    }

    public JSONObject FK6() throws JSONException {
        JSONObject jSONObjectPut = 001.A1B().put("params", 001.A1B().put(QJC.A00(2), this.A01));
        csz.A0a(jSONObjectPut);
        return jSONObjectPut;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2525Le9) {
                C2525Le9 c2525Le9 = (C2525Le9) obj;
                if (!csz.areEqual(this.A00, c2525Le9.A00) || !csz.areEqual(this.A01, c2525Le9.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, 18k.A0A(this.A00)) + 2n6.A00();
    }
}
