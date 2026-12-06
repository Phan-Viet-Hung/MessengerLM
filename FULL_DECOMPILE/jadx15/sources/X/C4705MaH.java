package X;

import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MaH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4705MaH {
    public final /* synthetic */ LFO A00;

    public C4705MaH(LFO lfo) {
        this.A00 = lfo;
    }

    public void A00() {
        Object value;
        LDY ldy = AbstractC1601L6u.A0c(this.A00).A0A;
        long j = LDY.A0w;
        FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA00 = C5300Mlu.A00(ldy.A07);
        if (fOAMessagingAiVoiceLoggerA00 != null) {
            fOAMessagingAiVoiceLoggerA00.markerPointFirstVideoFrameRendered();
            fOAMessagingAiVoiceLoggerA00.setDeferUserPerceivedConnectionConnected(false);
            fOAMessagingAiVoiceLoggerA00.markerPointUserPerceivedConnectionConnected();
        }
        Yoq yoq = ldy.A0c;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, null, null, null, (C5338Mmi) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, -1, 1919, false, false, false, false, false, false, false, false, false, true)));
    }

    public void A01(Object obj, String str) {
        csz.A0o(obj);
        csz.A0f(str);
        cKR ckr = (cKR) obj;
        LDY ldy = AbstractC1601L6u.A0c(this.A00).A0A;
        1ww r2 = ldy.A02;
        if (r2 != null) {
            C1618L7l c1618L7lA04 = C1618L7l.A04(ldy, 95);
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) r2;
            C5166Mi5 c5166Mi5 = metaAiRsysSdkRealTimeSession.A0C;
            C1664L9f c1664L9fA03 = C1664L9f.A03(c1618L7lA04, metaAiRsysSdkRealTimeSession, 79);
            MMV mmv = new MMV();
            mmv.A00 = ckr;
            mmv.A01 = str;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            Smf smf = new Smf(mmv, c5166Mi5, ckr, str, c1664L9fA03);
            Db7 db7 = c5166Mi5.A0D;
            if (db7 != null) {
                smf.invoke(db7);
                return;
            }
            4de.A00.A02("MetaAiRsysSdkCall", "addPeerRenderTarget called before call object is available. Caching the action to execute later");
            java.util.Map map = c5166Mi5.A07;
            csz.A0Z(map);
            synchronized (map) {
                Function1 function1 = (Function1) map.put(mmv, smf);
                if (function1 != null) {
                    c5166Mi5.A00.A01.remove(function1);
                }
                c5166Mi5.A00.A01.add(smf);
            }
        }
    }
}
