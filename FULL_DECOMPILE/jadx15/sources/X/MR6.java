package X;

import com.facebook.sharedinterfaces.gemstone.logging.GemstoneLoggingData;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MR6 {
    public static final GemstoneLoggingData A00() {
        String strA0f = 18l.A0f();
        String strA0f2 = 18l.A0f();
        GemstoneLoggingData gemstoneLoggingData = new GemstoneLoggingData();
        gemstoneLoggingData.A00 = strA0f;
        gemstoneLoggingData.A01 = null;
        gemstoneLoggingData.A02 = "MESSAGE_THREAD_VIEW";
        gemstoneLoggingData.A03 = strA0f2;
        if (strA0f == null) {
            throw 001.A0Q("Required value was null.");
        }
        if (strA0f2 == null) {
            throw 001.A0Q("Required value was null.");
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gemstoneLoggingData;
    }
}
