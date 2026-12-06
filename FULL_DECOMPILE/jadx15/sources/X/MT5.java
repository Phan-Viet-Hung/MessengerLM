package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MT5 {
    public static final MOW A00(LM2 lm2) {
        String strA0F = lm2.A0F("entity");
        ImmutableList immutableListA0A = lm2.A0A("prompts", LM1.class);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = immutableListA0A.iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectA1F = 4HW.A1F(it);
            String strA16 = 4HW.A16(jSONObjectA1F, "prompt_id");
            String strA17 = 4HW.A16(jSONObjectA1F, "prompt");
            C4394MNv c4394MNv = new C4394MNv();
            c4394MNv.A00 = strA16;
            c4394MNv.A01 = strA17;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c4394MNv);
        }
        String strA0v = 7Bt.A0v(lm2.A0D("entity_type", abk.A02));
        MOW mow = new MOW();
        mow.A00 = strA0F;
        mow.A02 = arrayListA0z;
        mow.A01 = strA0v;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mow;
    }
}
