package X;

import com.meta.metaai.shared.model.MetaAILoggingParams;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: X.Mb8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4756Mb8 {
    public 0Iz A00;
    public MetaAILoggingParams A01;

    public static final void A00(MHZ mhz, C4756Mb8 c4756Mb8, String str, java.util.Map map) {
        MetaAILoggingParams metaAILoggingParams = c4756Mb8.A01;
        if (metaAILoggingParams == null) {
            throw new InternalError("Logging params are null for MetaAI logger");
        }
        02y r7 = 02y.A00("app_session_id", metaAILoggingParams.A04);
        String str2 = metaAILoggingParams.A0C;
        LinkedHashMap linkedHashMapA0D = 4NS.A0D(new 02y[]{r7, 02y.A00("surface_session_id", str2), 02y.A00("entrypoint", metaAILoggingParams.A09), 02y.A00("camera_entry_point", metaAILoggingParams.A08), 02y.A00("camera_destination", metaAILoggingParams.A07)});
        if (!map.isEmpty()) {
            linkedHashMapA0D.putAll(map);
        }
        0K2 r3 = c4756Mb8.A00.A5Z(18j.A00(2711));
        if (r3.isSampled()) {
            r3.A7o(mhz, "event_name");
            r3.A9w("destination_session_id", metaAILoggingParams.A06);
            if (str2 == null) {
                str2 = "";
            }
            r3.A9w("referrer_session_id", str2);
            if (str == null && (str = metaAILoggingParams.A05) == null) {
                str = "";
            }
            r3.A9w("bot_response_id", str);
            r3.A7o(metaAILoggingParams.A00, Yor.A00(390));
            r3.A8a("app_context_data", linkedHashMapA0D);
            r3.EAs();
        }
    }

    public void A01(String str) {
        A00(MHZ.FIRST_RESPONSE_TOKEN_VPV, this, str, 4NS.A0N());
    }

    public void A02(String str) {
        A00(MHZ.LAST_RESPONSE_TOKEN_VPV, this, str, 4NS.A0N());
    }

    @NeverInline
    public void A03(String str) {
        A00(MHZ.RESPONSE_VPV, this, str, 4NS.A0N());
    }
}
