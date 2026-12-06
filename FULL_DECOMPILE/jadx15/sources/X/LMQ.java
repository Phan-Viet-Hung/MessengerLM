package X;

import java.util.AbstractCollection;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LMQ extends L76 implements 4YK {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LMQ(JSONObject jSONObject) {
        super(jSONObject);
        csz.A0n(jSONObject);
    }

    public static void A02(L76 l76, AbstractCollection abstractCollection) {
        abstractCollection.add(C5068MgO.A00.A00(new LMQ(l76.A00)));
    }
}
