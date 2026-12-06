package X;

import app.hushmessenger.extension.TonePalette;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: X.N1l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6087N1l implements NTH {
    public 0Iz A00;
    public String A01;

    public static final LinkedHashMap A00(java.util.Map map) {
        LinkedHashMap linkedHashMapA14 = 7Bt.A14(map);
        Iterator itA17 = 001.A17(map);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            linkedHashMapA14.put(((EnumC4135MDe) entryA1A.getKey()).value, entryA1A.getValue());
        }
        return linkedHashMapA14;
    }

    private final void A01(MHP mhp, C1777LEp c1777LEp, C1778LEq c1778LEq, C1779LEr c1779LEr, String str, String str2, String str3) {
        0K2 r1 = this.A00.A5Z("meta_ai_imagine_video_gen_events");
        if (r1.isSampled()) {
            r1.A9w("event_name", mhp.mValue);
            r1.A9w("video_gen_client_session_id", this.A01);
            r1.A9z(c1778LEq, "navigation_payload");
            r1.A9z(c1777LEp, "button_click_payload");
            r1.A9z(c1779LEr, "server_response_payload");
            r1.A7o(mhp, "event_type");
            r1.A9w("entry_point", str);
            r1.A9w("external_conversation_id", str2);
            r1.A9w("preselected_prompt_id", str3);
            r1.EAs();
        }
    }

    @Override // X.NTH
    public void EBT(Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, java.util.Map map, boolean z, boolean z2) {
        String strA00;
        String str9;
        csz.A0o(str);
        C1777LEp c1777LEp = new C1777LEp();
        switch (num.intValue()) {
            case 0:
                strA00 = "back_button";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                strA00 = "done_button";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                strA00 = "download_button";
                break;
            case 3:
                strA00 = "edit_preset";
                break;
            case 4:
                strA00 = "generate";
                break;
            case 5:
                strA00 = 18j.A00(860);
                break;
            case 6:
                strA00 = "next_button";
                break;
            case 7:
            case 8:
            default:
                strA00 = "volume_button";
                break;
            case 9:
                strA00 = "redo_button";
                break;
            case 10:
                strA00 = "stay_button";
                break;
            case 11:
                strA00 = 18j.A00(1055);
                break;
        }
        c1777LEp.A07("button_name", strA00);
        c1777LEp.A03("button_is_enabled", Boolean.valueOf(z2));
        c1777LEp.A03("is_request_generation", Boolean.valueOf(z));
        c1777LEp.A07("unique_click_event_id", str);
        if (num2 != null) {
            switch (num2.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str9 = "done_creation";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str9 = "generate_mutation";
                    break;
                case 3:
                    str9 = "show_preset_details";
                    break;
                case 4:
                    str9 = "stay_in_creation";
                    break;
                case 5:
                    str9 = "trigger_trim";
                    break;
                default:
                    str9 = "close_creation";
                    break;
            }
        } else {
            str9 = null;
        }
        c1777LEp.A07("action_type", str9);
        c1777LEp.A07("prompt_piece_ent_id", str4);
        c1777LEp.A07("button_label", str2);
        c1777LEp.A07("project_title", str3);
        c1777LEp.A07("src_media_upload_id", str5);
        c1777LEp.A07("current_class_name", str6);
        c1777LEp.A09("extra_data", A00(map));
        A01(MHP.BUTTON_CLICK, c1777LEp, null, null, str7, str3, str8);
    }

    @Override // X.NTH
    public void ECx(String str, String str2, String str3, java.util.Map map, boolean z) {
        C1778LEq c1778LEq = new C1778LEq();
        c1778LEq.A03("is_video_gen_entry_point", Boolean.valueOf(z));
        c1778LEq.A03("is_video_gen_exit_point", false);
        c1778LEq.A07("current_class_name", "ImagineVideoViewModel");
        c1778LEq.A07("destination_class_name", (String) null);
        c1778LEq.A09("extra_data", A00(map));
        A01(MHP.NAVIGATION, null, c1778LEq, null, str, str3, str2);
    }

    @Override // X.NTH
    public void EEK(String str, String str2, String str3, String str4, String str5, java.util.Map map, boolean z) {
        csz.A0o(str);
        C1779LEr c1779LEr = new C1779LEr();
        c1779LEr.A03("success", Boolean.valueOf(z));
        c1779LEr.A07(000.A00(534), str);
        c1779LEr.A07(18j.A00(997), str3);
        c1779LEr.A07(Fv2.A00(23), str2);
        c1779LEr.A07(7Bq.A00(140), (String) null);
        c1779LEr.A07("current_class_name", "ImagineVideoViewModel");
        c1779LEr.A09("extra_data", A00(map));
        A01(MHP.SERVER_RESPONSE, null, null, c1779LEr, str4, str3, str5);
    }
}
