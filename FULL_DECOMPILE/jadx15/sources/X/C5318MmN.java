package X;

import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: X.MmN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5318MmN {
    public 0Iz A00;
    public MH1 A01;
    public MHN A02;
    public ImagineEditCanvasParams A03;
    public InterfaceC6738NTg A04;
    public String A05;
    public String A06;
    public String A07;
    public java.util.Map A08;

    public static java.util.Map A00(C5318MmN c5318MmN) {
        A02(c5318MmN);
        java.util.Map map = c5318MmN.A08;
        map.put("current_screen", "landing_page");
        return map;
    }

    public static void A01(C5318MmN c5318MmN) {
        A02(c5318MmN);
        c5318MmN.A08.put("current_screen", "landing_page");
    }

    public static final void A02(C5318MmN c5318MmN) {
        java.util.Map map = c5318MmN.A08;
        map.clear();
        map.put("intents_version", "2");
        String str = c5318MmN.A07;
        if (str != null) {
            map.put("region", str);
        }
        String str2 = c5318MmN.A06;
        if (str2 != null) {
            map.put("prompt_id", str2);
        }
        ImagineEditCanvasParams imagineEditCanvasParams = c5318MmN.A03;
        if (imagineEditCanvasParams.A0L) {
            map.put("product_type", "FB_FEED_SOCIAL_AI_CREATION");
            String str3 = imagineEditCanvasParams.A0B;
            if (str3 != null) {
                map.put("entrypoint", str3);
            }
            String str4 = imagineEditCanvasParams.A0C;
            if (str4 != null) {
                map.put("social_ai_creation_session_id", str4);
            }
            String str5 = imagineEditCanvasParams.A0D;
            if (str5 != null) {
                map.put("sub_entrypoint", str5);
            }
            String str6 = imagineEditCanvasParams.A09;
            if (str6 != null) {
                map.put("post_id", str6);
            }
        }
        String str7 = c5318MmN.A05;
        if (str7 != null) {
            map.put("button_name", str7);
        }
    }

    public static void A03(C5318MmN c5318MmN, Object obj, boolean z) {
        A02(c5318MmN);
        java.util.Map map = c5318MmN.A08;
        map.put("current_screen", "landing_page");
        map.put("error_message", obj);
        map.put(18j.A00(120), String.valueOf(z));
    }

    public static final void A04(C5318MmN c5318MmN, String str) {
        ImagineEditCanvasParams imagineEditCanvasParams = c5318MmN.A03;
        ImagineSource imagineSource = imagineEditCanvasParams.A03;
        String strA02 = AbstractC5295Mlp.A02(imagineSource);
        MetaAILoggingParams metaAILoggingParams = imagineEditCanvasParams.A04;
        LinkedHashMap linkedHashMapA0D = 4NS.A0D(new 02y[]{02y.A00("app_session_id", metaAILoggingParams.A04), 02y.A00("surface_session_id", metaAILoggingParams.A0C), 02y.A00("entrypoint", metaAILoggingParams.A09), 02y.A00("camera_entry_point", metaAILoggingParams.A08), 02y.A00("unknown_source", strA02)});
        if (imagineEditCanvasParams.A0L) {
            linkedHashMapA0D.put("product_type", "FB_FEED_SOCIAL_AI_CREATION");
            String str2 = imagineEditCanvasParams.A0B;
            if (str2 != null) {
                linkedHashMapA0D.put("entrypoint", str2);
            }
            String str3 = imagineEditCanvasParams.A0C;
            if (str3 != null) {
                linkedHashMapA0D.put("social_ai_creation_session_id", str3);
            }
        }
        0K2 r2 = c5318MmN.A00.A5Z("meta_ai_intents_image_editing_events");
        if (r2.isSampled()) {
            AbstractC5295Mlp.A03(r2, imagineSource, str);
            r2.A7o(c5318MmN.A02, "source_image_type");
            r2.A9w("bottom_sheet_session_id", metaAILoggingParams.A06);
            r2.A9w("response_image_type", "");
            MH1 mh1 = c5318MmN.A01;
            if (mh1 != null) {
                r2.A7o(mh1, "product_type");
            }
            r2.A8a("app_context_data", linkedHashMapA0D);
            r2.A9w("surface_string_override", imagineEditCanvasParams.A0E);
            r2.A7o(imagineEditCanvasParams.A00, "ls_thread_type");
            r2.A8a("variant_metadata", 4NS.A0I(c5318MmN.A08));
            r2.EAs();
        }
    }

    public static void A05(Object obj, Object obj2, Object obj3, Object obj4, java.util.Map map) {
        map.put(obj, obj2);
        map.put("current_screen", "landing_page");
        map.put("tile_index", obj3);
        map.put("media_id", obj4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void A06() throws 0Up {
        InterfaceC6738NTg interfaceC6738NTg = this.A04;
        ImagineEditCanvasParams imagineEditCanvasParams = this.A03;
        N50.A01(EnumC4237MHm.EDIT, AbstractC5295Mlp.A00(imagineEditCanvasParams.A03), (N50) interfaceC6738NTg, "download_button_click", imagineEditCanvasParams.A0E, null, 4NS.A0N());
        A01(this);
        A04(this, "download_button_click");
    }

    public void A07(String str) {
        A00(this).put("button_name", str);
        A04(this, "feature_entry");
    }

    public void A08(String str) {
        csz.A0n(str);
        A02(this);
        java.util.Map map = this.A08;
        map.put("suggestion_type", "pill");
        AbstractC1601L6u.A1W("content_type", "suggestion", str, map);
        map.put("current_screen", "prompt");
        A04(this, "suggestion_tile_impression");
    }

    public void A09(String str) {
        csz.A0n(str);
        A02(this);
        java.util.Map map = this.A08;
        AbstractC1601L6u.A1W("suggestion_type", "pill", str, map);
        map.put("current_screen", "prompt");
        A04(this, "suggestion_tile_tap");
    }

    public void A0A(String str, String str2, String str3, String str4) {
        csz.A0n(str);
        csz.A0o(str2);
        csz.A0f(str3);
        A02(this);
        java.util.Map map = this.A08;
        AbstractC1601L6u.A1W("suggestion_type", "pill", str, map);
        A05("title", str2, str3, str4, map);
        A04(this, "suggestion_tile_impression");
    }

    public void A0B(String str, String str2, String str3, String str4) {
        csz.A0n(str);
        csz.A0o(str2);
        csz.A0f(str3);
        A02(this);
        java.util.Map map = this.A08;
        AbstractC1601L6u.A1W("suggestion_type", "tile", str, map);
        map.put("prompt_id", str);
        map.put("prompt", str2);
        map.put("tile_index", str3);
        map.put("current_screen", "landing_page");
        map.put("media_id", str4);
        A04(this, "suggestion_tile_impression");
    }

    public void A0C(String str, String str2, String str3, String str4) {
        csz.A0o(str2);
        csz.A0f(str3);
        this.A06 = str;
        A02(this);
        java.util.Map map = this.A08;
        AbstractC1601L6u.A1W("suggestion_type", "tile", str, map);
        map.put("prompt_id", str);
        A05("prompt", str2, str3, str4, map);
        A04(this, "suggestion_tile_tap");
    }

    public void A0D(String str, boolean z) {
        A03(this, str, z);
        A04(this, "regenerate_failure");
    }

    public void A0E(String str, boolean z) {
        csz.A0n(str);
        A03(this, str, z);
        A04(this, "restyle_edit_failure");
    }

    public void A0F(String str, boolean z, String str2) {
        csz.A0n(str);
        A02(this);
        java.util.Map map = this.A08;
        AbstractC1601L6u.A1W("current_screen", z ? "prompt" : "landing_page", str, map);
        if (str2 == null) {
            str2 = "";
        }
        map.put("request_id", str2);
        A04(this, "imagine_media_impression");
    }
}
