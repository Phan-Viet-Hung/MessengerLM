package X;

import com.facebook.auth.usersession.FbUserSession;
import com.meta.foa.facebook.performancelogging.s2s.FBFOAMediaMessagingSendToSentLogger;
import com.meta.foa.performancelogging.FOAMessagingPerformanceLogger;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7S implements Runnable {
    public static final String __redex_internal_original_name = "MediaS2SLogger$logMediaSendForegroundStart$1";
    public final /* synthetic */ FbUserSession A00;

    public L7S(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        Iterator itA17 = 001.A17(((3CD) 1DJ.A06(this.A00, 66033)).getActiveLoggers());
        while (itA17.hasNext()) {
            FBFOAMediaMessagingSendToSentLogger fBFOAMediaMessagingSendToSentLogger = (FOAMessagingPerformanceLogger) ((java.util.Map.Entry) itA17.next()).getValue();
            if (fBFOAMediaMessagingSendToSentLogger == null) {
                csz.A0t(fBFOAMediaMessagingSendToSentLogger, "null cannot be cast to non-null type com.meta.foa.facebook.performancelogging.s2s.FBFOAMediaMessagingSendToSentLogger");
                throw 0S4.createAndThrow();
            }
            fBFOAMediaMessagingSendToSentLogger.onMediaSendForegroundStart();
        }
    }
}
