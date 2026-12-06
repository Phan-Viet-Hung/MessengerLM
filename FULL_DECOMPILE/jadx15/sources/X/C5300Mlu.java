package X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mlu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5300Mlu {
    public static final /* synthetic */ C5300Mlu A01 = new C5300Mlu();
    public static final 1YE A00 = new 1YE(229115775, "FOA_AI_AGENTS_AI_VOICE_MESSAGE");

    public static final FOAMessagingAiVoiceLogger A00(InterfaceC6707NSb interfaceC6707NSb) {
        csz.A0n(interfaceC6707NSb);
        return ((C3897M3n) 1DJ.A06(interfaceC6707NSb, 131294)).A00(0);
    }

    public static final C3895M3l A01(InterfaceC6707NSb interfaceC6707NSb) {
        csz.A0q(interfaceC6707NSb, 0);
        1YE r10 = A00;
        HashMap mapA12 = 001.A12();
        1YG r12 = 1YG.A02;
        Integer num = 0Rv.A0C;
        1YQ r7 = new 1YQ((52n) null, 1YK.A03, r10, 1YN.A03, r12, num, 7Br.A1A(), 0, false, false, false, false);
        A02("start_connect_funnel", mapA12, 1);
        Integer num2 = 0Rv.A00;
        A02("start_observing_session", mapA12, 1);
        A02("start_session_with_rsys_sdk", mapA12, 1);
        A02("voice_session_connection", mapA12, 1);
        A02("initial_voice_state_ambient", mapA12, 1);
        A02("failure", mapA12, 1);
        A02("initial_voice_state_listening", mapA12, 1);
        A02("initial_voice_state_thinking", mapA12, 1);
        A02("initial_voice_state_connecting", mapA12, 1);
        A02("ended", mapA12, 1);
        A02("initial_voice_state_responding", mapA12, 1);
        A02("initial_bot_proactive_prompt", mapA12, 1);
        A02("initial_user_prompt", mapA12, 1);
        A02("observer_initial_connection_connected", mapA12, 1);
        A02("user_perceived_connection_connected", mapA12, 1);
        A02("minimode_did_appear", mapA12, 5);
        A02("minimode_did_disappear", mapA12, 5);
        A02("voice_sheet_did_appear", mapA12, 10);
        A02("voice_sheet_did_disappear", mapA12, 10);
        A02("banner_did_appear", mapA12, 10);
        A02("banner_did_disappear", mapA12, 10);
        A02("voice_banner_clicked", mapA12, 10);
        A02("first_caption_frame_received", mapA12, 1);
        A02("first_video_frame_received", mapA12, 1);
        3CD r5 = (3CD) 1DJ.A06(interfaceC6707NSb, 131294);
        QuickPerformanceLogger quickPerformanceLoggerA00 = QuickPerformanceLoggerProvider.A00();
        AtomicBoolean atomicBooleanA1B = 4HW.A1B(false);
        AtomicBoolean atomicBooleanA1B2 = 4HW.A1B(true);
        C3895M3l c3895M3l = new C3895M3l(interfaceC6707NSb, quickPerformanceLoggerA00, mapA12, false, new 1XU(), false, null, 104, null);
        c3895M3l.A01 = r7;
        c3895M3l.A00 = r5;
        c3895M3l.A02 = interfaceC6707NSb;
        c3895M3l.A09 = atomicBooleanA1B;
        c3895M3l.A08 = atomicBooleanA1B2;
        c3895M3l.A07 = 4HW.A1B(false);
        c3895M3l.A03 = num2;
        c3895M3l.A05 = 001.A0V();
        c3895M3l.A04 = num2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3895M3l;
    }

    public static void A02(String str, AbstractMap abstractMap, int i) {
        abstractMap.put(str, new 1fb(str, i, false));
    }
}
