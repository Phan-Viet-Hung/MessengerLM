package X;

import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: X.N1j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6085N1j implements NTZ {
    public 0Iz A00;
    public ImagineCanvasParams A01;
    public InterfaceC6738NTg A02;
    public String A03;
    public java.util.Map A04;
    public 1Vl A05;

    public static java.util.Map A00(C6085N1j c6085N1j) {
        A01(c6085N1j);
        return c6085N1j.A04;
    }

    public static final void A01(C6085N1j c6085N1j) {
        java.util.Map map = c6085N1j.A04;
        map.clear();
        String str = c6085N1j.A01.A0C;
        if (str == null) {
            str = "2";
        }
        map.put("intents_version", str);
        ImagineCanvasParams imagineCanvasParams = c6085N1j.A01;
        if (imagineCanvasParams.A0Y) {
            map.put("product_type", "FB_FEED_SOCIAL_AI_CREATION");
            String str2 = imagineCanvasParams.A0J;
            if (str2 != null) {
                map.put("entrypoint", str2);
            }
            String str3 = imagineCanvasParams.A0K;
            if (str3 != null) {
                map.put("social_ai_creation_session_id", str3);
            }
            String str4 = imagineCanvasParams.A0L;
            if (str4 != null) {
                map.put("sub_entrypoint", str4);
            }
            String str5 = imagineCanvasParams.A0G;
            if (str5 != null) {
                map.put("post_id", str5);
            }
        }
    }

    public static void A02(C6085N1j c6085N1j, String str) {
        A03(c6085N1j, str, "suggested", false);
    }

    public static final void A03(C6085N1j c6085N1j, String str, String str2, boolean z) {
        ImagineCanvasParams imagineCanvasParams = c6085N1j.A01;
        ImagineSource imagineSource = imagineCanvasParams.A06;
        String strA02 = AbstractC5295Mlp.A02(imagineSource);
        MetaAILoggingParams metaAILoggingParams = imagineCanvasParams.A08;
        LinkedHashMap linkedHashMapA0D = 4NS.A0D(new 02y[]{02y.A00("app_session_id", metaAILoggingParams.A04), 02y.A00("surface_session_id", metaAILoggingParams.A0C), 02y.A00("entrypoint", metaAILoggingParams.A09), 02y.A00("unknown_source", strA02)});
        if (imagineCanvasParams.A0Y) {
            linkedHashMapA0D.put("product_type", "FB_FEED_SOCIAL_AI_CREATION");
            String str3 = imagineCanvasParams.A0K;
            if (str3 != null) {
                linkedHashMapA0D.put("social_ai_creation_session_id", str3);
            }
        }
        0K2 r2 = c6085N1j.A00.A5Z("meta_ai_intents_image_creation_events");
        if (r2.isSampled()) {
            String str4 = c6085N1j.A03;
            if (str4 != null) {
                c6085N1j.A04.put("region", str4);
            }
            AbstractC5295Mlp.A03(r2, imagineSource, str);
            String str5 = (String) c6085N1j.A05.A0U();
            if (str5 == null) {
                str5 = "";
            }
            r2.A9w("intent_session_id", str5);
            r2.A9w("bottom_sheet_session_id", imagineCanvasParams.A0B);
            r2.A9w("surface_session_id", imagineCanvasParams.A0N);
            r2.A9w("prompt_source", str2);
            r2.A9w("flash_session_id", "");
            Fv6.A1A(r2, imagineCanvasParams.A0W);
            r2.A7P("is_edited", false);
            r2.A7P("is_personalized", Boolean.valueOf(z));
            r2.A8a("app_context_data", linkedHashMapA0D);
            r2.A9w("surface_string_override", imagineCanvasParams.A0M);
            r2.A7o((07b) null, "current_screen");
            r2.A7o(imagineCanvasParams.A02, "ls_thread_type");
            r2.A8a("variant_metadata", 4NS.A0I(c6085N1j.A04));
            r2.EAs();
        }
    }

    public static void A04(C6085N1j c6085N1j, String str, boolean z) {
        A03(c6085N1j, str, "suggested", z);
    }

    @Override // X.NTZ
    public void EC3(String str) {
        java.util.Map mapA00 = A00(this);
        mapA00.put("current_screen", "results");
        mapA00.put("button_name", str);
        A04(this, "ui_button_tap", false);
    }

    @Override // X.NTZ
    public void ECN(String str, String str2, String str3, String str4, String str5, int i) {
        Fv6.A17(0, str, str2, str3);
        csz.A0h(str4);
        java.util.Map mapA00 = A00(this);
        mapA00.put("suggestion_section", str);
        AbstractC1601L6u.A1W("suggestion_text", str3, str2, mapA00);
        mapA00.put("tile_index", String.valueOf(i));
        mapA00.put("intent", str4);
        AbstractC1600L6t.A1Z(mapA00);
        mapA00.put("suggestion_type", "tile");
        if (str5 != null) {
            mapA00.put("preset_id", str5);
        }
        A04(this, "suggestion_tile_impression", false);
    }

    @Override // X.NTZ
    public void ECO(String str, String str2, String str3, String str4, String str5, int i) {
        Fv6.A17(0, str, str2, str3);
        csz.A0h(str4);
        java.util.Map mapA00 = A00(this);
        mapA00.put("suggestion_section", str);
        AbstractC1601L6u.A1W("suggestion_text", str3, str2, mapA00);
        mapA00.put("tile_index", String.valueOf(i));
        mapA00.put("intent", str4);
        AbstractC1600L6t.A1Z(mapA00);
        mapA00.put("suggestion_type", "tile");
        if (str5 != null) {
            mapA00.put("preset_id", str5);
        }
        A04(this, "suggestion_tile_tap", false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.NTZ
    public void ED9() throws 0Up {
        InterfaceC6738NTg interfaceC6738NTg = this.A02;
        ImagineCanvasParams imagineCanvasParams = this.A01;
        interfaceC6738NTg.EDA(EnumC4237MHm.CREATE, AbstractC5295Mlp.A00(imagineCanvasParams.A06), imagineCanvasParams.A0M);
    }

    @Override // X.NTZ
    public void EEm(String str) {
        csz.A0q(str, 0);
        java.util.Map mapA00 = A00(this);
        AbstractC1600L6t.A1Z(mapA00);
        mapA00.put("toolbar_text", str);
        A04(this, "toolbar_tile_impression", false);
    }

    @Override // X.NTZ
    public void EEn(String str) {
        csz.A0q(str, 0);
        java.util.Map mapA00 = A00(this);
        AbstractC1600L6t.A1Z(mapA00);
        mapA00.put("toolbar_text", str);
        A04(this, "toolbar_tile_tap", false);
    }
}
