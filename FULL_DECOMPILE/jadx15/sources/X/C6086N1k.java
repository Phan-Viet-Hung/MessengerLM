package X;

import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;

/* JADX INFO: renamed from: X.N1k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6086N1k implements NRF {
    public 0Iz A00;
    public MHN A01;
    public ImagineEditParams A02;
    public java.util.Map A03;

    public static final void A00(C6086N1k c6086N1k, String str) {
        ImagineEditParams imagineEditParams = c6086N1k.A02;
        ImagineSource imagineSource = imagineEditParams.A04;
        String strA02 = AbstractC5295Mlp.A02(imagineSource);
        MetaAILoggingParams metaAILoggingParams = imagineEditParams.A08;
        java.util.Map mapA0M = 4NS.A0M(new 02y[]{02y.A00("app_session_id", metaAILoggingParams.A04), 02y.A00("surface_session_id", metaAILoggingParams.A0C), 02y.A00("entrypoint", metaAILoggingParams.A09), 02y.A00("camera_entry_point", metaAILoggingParams.A08), 02y.A00("unknown_source", strA02)});
        0K2 r2 = c6086N1k.A00.A5Z("meta_ai_intents_image_editing_events");
        if (r2.isSampled()) {
            AbstractC5295Mlp.A03(r2, imagineSource, str);
            r2.A7o(c6086N1k.A01, "source_image_type");
            r2.A9w("bottom_sheet_session_id", metaAILoggingParams.A06);
            r2.A9w("response_image_type", "");
            r2.A8a("app_context_data", mapA0M);
            r2.A9w("surface_string_override", imagineEditParams.A0C);
            r2.A7o(imagineEditParams.A00, "ls_thread_type");
            r2.A8a("variant_metadata", 4NS.A0I(c6086N1k.A03));
            r2.EAs();
        }
    }
}
