package X;

import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N50 implements InterfaceC6738NTg {
    public 0Iz A00;
    public MetaAILoggingParams A01;

    public static final void A00(7HZ r4, 4So r5, C1776LEo c1776LEo, N50 n50, String str, String str2, int i, int i2, int i3) {
        if (c1776LEo != null) {
            java.util.Map map = ((0dC) c1776LEo).A00;
            map.get(4HV.A00(1383));
            map.get("selected_voice");
            map.get(4HV.A00(1504));
            map.get(4HV.A00(1548));
            map.get("local_call_id");
        }
        0K2 r1 = n50.A00.A5Z(18j.A00(2480));
        if (r1.isSampled()) {
            4HW.A1L(r1, "action_type", i);
            4HW.A1L(r1, "view_name", i2);
            r1.A9w("selected_item", str);
            r1.A9w("agent_id", (String) null);
            r1.A9w("agent_personality", (String) null);
            r1.A9w("open_thread_id", (String) null);
            r1.A7o(r5, "thread_type");
            r1.A9w("thread_session_id", str2);
            r1.A7P("is_e2ee", (Boolean) null);
            Fv3.A1J(r4, r1);
            if (i3 != Integer.MIN_VALUE) {
                4HW.A1L(r1, "screen_type", i3);
            } else {
                r1.A9w("screen_type", (String) null);
            }
            r1.A9w("bot_response_id", (String) null);
            r1.A7o((07b) null, 4HV.A00(364));
            ANR.A1B(r1, (String) null);
            r1.A9z((0dC) null, "tab_card_info");
            r1.A9z((0dC) null, "entity_info");
            r1.A9z(c1776LEo, "ai_voice");
            r1.EAs();
        }
    }

    public static final void A01(EnumC4237MHm enumC4237MHm, EnumC4245MHu enumC4245MHu, N50 n50, String str, String str2, String str3, java.util.Map map) {
        MetaAILoggingParams metaAILoggingParams = n50.A01;
        LinkedHashMap linkedHashMapA0D = 4NS.A0D(new 02y[]{02y.A00("app_session_id", metaAILoggingParams != null ? metaAILoggingParams.A04 : null), 02y.A00("surface_session_id", metaAILoggingParams != null ? metaAILoggingParams.A0C : null), 02y.A00("entrypoint", metaAILoggingParams != null ? metaAILoggingParams.A09 : null), 02y.A00("camera_entry_point", metaAILoggingParams != null ? metaAILoggingParams.A08 : null), 02y.A00("camera_destination", metaAILoggingParams != null ? metaAILoggingParams.A07 : null)});
        if (metaAILoggingParams != null) {
            Integer num = metaAILoggingParams.A02;
            if (num != null) {
                linkedHashMapA0D.put("turn_index", String.valueOf(num.intValue()));
            }
            String str4 = metaAILoggingParams.A03;
            if (str4 != null) {
                linkedHashMapA0D.put(7Bq.A00(91), str4);
            }
            String str5 = metaAILoggingParams.A0A;
            if (str5 != null) {
                linkedHashMapA0D.put("ig_nux_entry_surface", str5);
            }
        }
        if (!map.isEmpty()) {
            linkedHashMapA0D.putAll(map);
        }
        0K2 r3 = n50.A00.A5Z(18j.A00(2713));
        if (r3.isSampled()) {
            r3.A9w("event_name", str);
            r3.A7o(enumC4245MHu, "surface");
            r3.A7o(enumC4237MHm, "intent_name");
            if (metaAILoggingParams == null) {
                throw 001.A0P();
            }
            r3.A9w("bottom_sheet_session_id", metaAILoggingParams.A06);
            String str6 = metaAILoggingParams.A0C;
            if (str6 == null) {
                str6 = "";
            }
            r3.A9w("surface_session_id", str6);
            r3.A9w(4HV.A00(29), str3);
            r3.A7o(metaAILoggingParams.A01, "ls_thread_type");
            r3.A8a("app_context_data", linkedHashMapA0D);
            r3.A9w("surface_string_override", str2);
            r3.A7o("fb_reshare".equals(metaAILoggingParams.A0B) ? MH0.RESHARE : null, "entrypoint");
            r3.EAs();
        }
    }

    @Override // X.InterfaceC6738NTg
    public void EBE(7HZ r10, boolean z) {
        A00(r10, null, null, this, z ? "continue" : "cancel", null, 0, 38, Integer.MIN_VALUE);
    }

    @Override // X.InterfaceC6738NTg
    public void EBF(7HZ r10, boolean z) {
        A00(r10, 4So.A02, null, this, z ? "allow" : "deny", null, 0, 63, Integer.MIN_VALUE);
    }

    @Override // X.InterfaceC6738NTg
    public void EBV(EnumC4237MHm enumC4237MHm, EnumC4245MHu enumC4245MHu, String str) {
        A01(enumC4237MHm, enumC4245MHu, this, "close_bottom_sheet", str, null, 4NS.A0N());
    }

    @Override // X.InterfaceC6738NTg
    public void EBy(EnumC4237MHm enumC4237MHm, EnumC4245MHu enumC4245MHu, String str) {
        A01(enumC4237MHm, enumC4245MHu, this, "feedback_menu_click", str, null, 4NS.A0N());
    }

    @Override // X.InterfaceC6738NTg
    public void ECy(EnumC4237MHm enumC4237MHm, EnumC4245MHu enumC4245MHu, String str) {
        A01(enumC4237MHm, enumC4245MHu, this, "negative_feedback_click", str, null, 4NS.A0N());
    }

    @Override // X.InterfaceC6738NTg
    public void EDA(EnumC4237MHm enumC4237MHm, EnumC4245MHu enumC4245MHu, String str) {
        A01(enumC4237MHm, enumC4245MHu, this, "bottom_sheet_open", str, null, 4NS.A0N());
    }

    @Override // X.InterfaceC6738NTg
    public void EDB(EnumC4237MHm enumC4237MHm, EnumC4245MHu enumC4245MHu, String str) {
        A01(enumC4237MHm, enumC4245MHu, this, "open_intent", str, null, 4NS.A0N());
    }

    @Override // X.InterfaceC6738NTg
    public void EDQ(EnumC4237MHm enumC4237MHm, EnumC4245MHu enumC4245MHu, String str) {
        A01(enumC4237MHm, enumC4245MHu, this, "feedback_submitted", str, "thumbs_up", 4NS.A0N());
    }
}
