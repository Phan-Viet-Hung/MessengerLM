package X;

import com.facebook.auth.usersession.FbUserSession;
import com.meta.foa.facebook.performancelogging.s2s.FBFOAMediaMessagingSendToSentLogger;
import com.meta.foa.performancelogging.FOAMessagingPerformanceLogger;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N9F implements Runnable {
    public static final String __redex_internal_original_name = "MediaS2SLogger$logMediaSendForegroundSuccess$1";
    public final /* synthetic */ FbUserSession A00;

    public N9F(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator itA17 = 001.A17(((3CD) 1DJ.A06(this.A00, 66033)).getActiveLoggers());
        while (itA17.hasNext()) {
            FBFOAMediaMessagingSendToSentLogger fBFOAMediaMessagingSendToSentLogger = (FOAMessagingPerformanceLogger) 18m.A0f(itA17);
            csz.A0t(fBFOAMediaMessagingSendToSentLogger, "null cannot be cast to non-null type com.meta.foa.facebook.performancelogging.s2s.FBFOAMediaMessagingSendToSentLogger");
            fBFOAMediaMessagingSendToSentLogger.onMediaSendForegroundSuccess();
        }
    }
}
