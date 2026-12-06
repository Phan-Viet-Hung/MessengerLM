package X;

import android.content.Context;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.composer.send.metadata.GenAIPromptContextMetadata;
import java.util.HashMap;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MRD {
    public static final void A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, GenAIPromptContextMetadata genAIPromptContextMetadata, String str, String str2) {
        Integer num;
        18m.A1B(context, fbUserSession, str);
        synchronized (AbstractC5203Mjf.A00) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            HashMap map = AbstractC5203Mjf.A01;
            Iterator itA15 = 001.A15(map);
            while (itA15.hasNext()) {
                Object value = ((java.util.Map.Entry) 18l.A0d(itA15)).getValue();
                csz.A0a(value);
                if (jElapsedRealtime - ((C2367Laq) value).A00 > 30000) {
                    itA15.remove();
                }
            }
            num = 0Rv.A00;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            C2367Laq c2367Laq = new C2367Laq();
            c2367Laq.A01 = num;
            c2367Laq.A00 = jElapsedRealtime2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(str2, c2367Laq);
        }
        1F2 r1 = 1Ef.A01(1EX.A03(1EW.A03));
        1G9.A03(num, 1Eu.A00, new NI0(context, fbUserSession, threadKey, genAIPromptContextMetadata, str, str2, null), r1);
    }
}
