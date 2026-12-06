package X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.facebook.rsys.metaaivoicestate.gen.TurnMetaData;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MVV {
    public static Integer A00;

    public static final void A00(1ww r23, FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLogger, InterfaceC6707NSb interfaceC6707NSb, AbstractC4520MSx abstractC4520MSx, C4418MOt c4418MOt, int i, boolean z) {
        1Vl r2;
        String str;
        TurnMetaData turnMetaData;
        String str2;
        A00 = Integer.valueOf(i);
        1YE r7 = C5003MfC.A00;
        HashMap mapA12 = 001.A12();
        String str3 = null;
        1YQ r4 = new 1YQ((52n) null, 1YK.A03, r7, 1YN.A03, 1YG.A02, 0Rv.A0C, 7Br.A1A(), i, false, false, false, false);
        3CD r3 = (3CD) 1DJ.A06(interfaceC6707NSb, 131290);
        QuickPerformanceLogger quickPerformanceLoggerA00 = QuickPerformanceLoggerProvider.A00();
        AtomicBoolean atomicBooleanA1B = 4HW.A1B(false);
        C3896M3m c3896M3m = new C3896M3m(interfaceC6707NSb, quickPerformanceLoggerA00, mapA12, false, new 1XU(), false, null, 104, null);
        c3896M3m.A01 = r4;
        c3896M3m.A00 = r3;
        c3896M3m.A02 = interfaceC6707NSb;
        c3896M3m.A03 = atomicBooleanA1B;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3896M3m.onStartFlow(null);
        37n r5 = 4IE.A00();
        if (r5 != null && (str2 = r5.A03) != null) {
            c3896M3m.annotateLocalCallId(str2);
        }
        MetaAiVoiceState metaAiVoiceState = c4418MOt.A01;
        if (metaAiVoiceState != null && (turnMetaData = metaAiVoiceState.turnMetaData) != null) {
            str3 = turnMetaData.turnUuid;
        }
        c3896M3m.annotateTurnId(str3);
        c3896M3m.markerPointVoiceSessionStatus(abstractC4520MSx);
        if (r23 != null && (r2 = ((MetaAiRsysSdkRealTimeSession) r23).A0Z) != null) {
            if (!r2.isEmpty() && (str = (String) ((02y) r2.A0T()).first) != null) {
                c3896M3m.annotateLastContextToken(str);
            }
            c3896M3m.annotateContextTokenList(r2);
        }
        if (z) {
            c3896M3m.markerPointFirstResponseReceived();
        } else if (fOAMessagingAiVoiceLogger != null && fOAMessagingAiVoiceLogger.isFirstUserPrompt()) {
            fOAMessagingAiVoiceLogger.setIsFirstUserPrompt(false);
            c3896M3m.annotateIsFirstUserPrompt();
        }
        c3896M3m.annotateIsProactivePrompt(z);
    }
}
