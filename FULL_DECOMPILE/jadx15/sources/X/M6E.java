package X;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M6E extends AbstractC4951MeL {
    public JSONObject A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M6E) && csz.areEqual(this.A00, ((M6E) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("ProcessPlatformEvent(jsonObject=", this.A00);
    }
}
