package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;

/* JADX INFO: renamed from: X.MiL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5178MiL {
    public 0Iz A00;
    public ImagineCreateParams A01;
    public InterfaceC6738NTg A02;
    public java.util.Map A03;
    public 1Vl A04;

    public static final void A00(MHO mho, C5178MiL c5178MiL, String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        String str4 = str3;
        ImagineCreateParams imagineCreateParams = c5178MiL.A01;
        ImagineSource imagineSource = imagineCreateParams.A07;
        String strA02 = AbstractC5295Mlp.A02(imagineSource);
        MetaAILoggingParams metaAILoggingParams = imagineCreateParams.A0B;
        02y r10 = 02y.A00("app_session_id", metaAILoggingParams.A04);
        String str5 = metaAILoggingParams.A0C;
        java.util.Map mapA0M = 4NS.A0M(new 02y[]{r10, 02y.A00("surface_session_id", str5), 02y.A00("entrypoint", metaAILoggingParams.A09), 02y.A00("camera_entry_point", metaAILoggingParams.A08), 02y.A00("camera_destination", metaAILoggingParams.A07), 02y.A00("unknown_source", strA02)});
        0K2 r4 = c5178MiL.A00.A5Z("meta_ai_intents_image_creation_events");
        if (r4.isSampled()) {
            AbstractC5295Mlp.A03(r4, imagineSource, str);
            String str6 = (String) c5178MiL.A04.A0U();
            if (str6 == null) {
                str6 = "";
            }
            r4.A9w("intent_session_id", str6);
            r4.A9w("bottom_sheet_session_id", metaAILoggingParams.A06);
            if (str5 == null) {
                str5 = "";
            }
            r4.A9w("surface_session_id", str5);
            r4.A9w("prompt_source", str2);
            if (str3 == null) {
                str4 = "";
            }
            r4.A9w("flash_session_id", str4);
            Fv6.A1A(r4, imagineCreateParams.A0T);
            r4.A7P("is_edited", Boolean.valueOf(z));
            r4.A7P("is_personalized", Boolean.valueOf(z2));
            r4.A8a("app_context_data", mapA0M);
            r4.A9w("surface_string_override", imagineCreateParams.A0L);
            r4.A7P("is_ig_interest_personalized", Boolean.valueOf(z3));
            r4.A8Y("image_index", Long.valueOf(i));
            r4.A7o(mho, "current_screen");
            r4.A7P("is_spotlight", Boolean.valueOf(z4));
            r4.A7o(imagineCreateParams.A01, "ls_thread_type");
            r4.A8a("variant_metadata", 4NS.A0I(c5178MiL.A03));
            r4.EAs();
        }
    }

    public static final void A01(C5178MiL c5178MiL, String str) {
        A00(null, c5178MiL, str, "suggested", null, -1, false, false, false, false);
    }

    public void A02() {
        EnumC4237MHm enumC4237MHm;
        ImagineCreateParams imagineCreateParams = this.A01;
        switch (imagineCreateParams.A06.ordinal()) {
            case 0:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                enumC4237MHm = EnumC4237MHm.CREATE;
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case 3:
            case 4:
            case 5:
                enumC4237MHm = EnumC4237MHm.EDIT;
                break;
            default:
                throw 18k.A1A();
        }
        this.A02.EBV(enumC4237MHm, AbstractC5295Mlp.A00(imagineCreateParams.A07), imagineCreateParams.A0L);
    }

    public void A03() {
        this.A04.add(18l.A0f());
        InterfaceC6738NTg interfaceC6738NTg = this.A02;
        ImagineCreateParams imagineCreateParams = this.A01;
        interfaceC6738NTg.EDB(EnumC4237MHm.EDIT, AbstractC5295Mlp.A00(imagineCreateParams.A07), imagineCreateParams.A0L);
    }

    public void A04(EnumC4237MHm enumC4237MHm) {
        InterfaceC6738NTg interfaceC6738NTg = this.A02;
        ImagineCreateParams imagineCreateParams = this.A01;
        interfaceC6738NTg.ECy(enumC4237MHm, AbstractC5295Mlp.A00(imagineCreateParams.A07), imagineCreateParams.A0L);
    }

    public void A05(EnumC4237MHm enumC4237MHm) {
        InterfaceC6738NTg interfaceC6738NTg = this.A02;
        ImagineCreateParams imagineCreateParams = this.A01;
        interfaceC6738NTg.EDQ(enumC4237MHm, AbstractC5295Mlp.A00(imagineCreateParams.A07), imagineCreateParams.A0L);
    }

    public void A06(MHO mho, String str, boolean z) {
        csz.A0q(str, 0);
        A00(mho, this, "model_request_sent", str, null, -1, false, z, false, false);
    }

    public void A07(MHO mho, boolean z) {
        A00(mho, this, "scroll_content", "suggested", null, -1, false, false, false, z);
    }

    public void A08(String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3) {
        csz.A0j(str3);
        java.util.Map map = this.A03;
        map.put("is_pregen", String.valueOf(z3));
        map.put("intent", str2);
        map.put("prompt_id", str3);
        A00(null, this, "suggestion_tile_impression", str, null, i, false, z, false, z2);
    }

    public void A09(String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3) {
        java.util.Map map = this.A03;
        map.put("is_pregen", String.valueOf(z3));
        map.put("intent", str2);
        map.put("prompt_id", str3);
        A00(null, this, "suggestion_tile_tap", str, null, i, false, z, false, z2);
    }

    public void A0A(String str, String str2, String str3, String str4, String str5, int i, boolean z) {
        csz.A0q(str, 0);
        java.util.Map map = this.A03;
        AbstractC1600L6t.A1Y(str3, Fv2.A00(28), map);
        AbstractC1600L6t.A1Y(str4, "request_id", map);
        AbstractC1600L6t.A1Y(str5, "prompt_id", map);
        A00(null, this, "imagine_media_impression", str, str2, i, false, z, false, false);
    }

    public void A0B(String str, String str2, String str3, String str4, String str5, boolean z) {
        csz.A0q(str, 0);
        java.util.Map map = this.A03;
        AbstractC1600L6t.A1Y(str2, "prompt_id", map);
        AbstractC1600L6t.A1Y(str3, "request_id", map);
        AbstractC1600L6t.A1Y(str4, "response_id", map);
        AbstractC1600L6t.A1Y(str5, "media_id", map);
        A00(null, this, "download_button_click", str, null, -1, false, z, false, false);
    }

    public void A0C(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2) {
        csz.A0q(str, 0);
        java.util.Map map = this.A03;
        AbstractC1600L6t.A1Y(str2, "prompt_id", map);
        AbstractC1600L6t.A1Y(str3, "request_id", map);
        AbstractC1600L6t.A1Y(str4, "response_id", map);
        AbstractC1600L6t.A1Y(str5, "media_id", map);
        A00(null, this, "media_creation_finish", str, null, -1, z2, z, false, false);
    }

    public void A0D(String str, boolean z) {
        csz.A0q(str, 0);
        A00(null, this, "model_response_received", str, null, -1, false, z, false, false);
    }

    public void A0E(boolean z, String str, int i, String str2, boolean z2) {
        csz.A0q(str, 0);
        AbstractC1600L6t.A1Y(str2, "request_id", this.A03);
        A00(null, this, "imagine_media_tap", str, null, i, false, z, z2, false);
    }
}
