package X;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Mm8 {
    public final 0Iz A00;
    public final EnumC4242MHr A01;
    public final EnumC4245MHu A02;
    public final InterfaceC6707NSb A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final java.util.Map A0A;

    public Mm8(EnumC4242MHr enumC4242MHr, EnumC4245MHu enumC4245MHu, InterfaceC6707NSb interfaceC6707NSb, String str, String str2, String str3, String str4, String str5, String str6, java.util.Map map) {
        csz.A0n(interfaceC6707NSb);
        csz.A0o(str);
        this.A03 = interfaceC6707NSb;
        this.A08 = str;
        this.A04 = str2;
        this.A06 = str3;
        this.A0A = map;
        this.A01 = enumC4242MHr;
        this.A05 = str4;
        this.A09 = str5;
        this.A02 = enumC4245MHu;
        this.A07 = str6;
        this.A00 = 4ac.A00(interfaceC6707NSb);
    }

    public static final void A00(EnumC4244MHt enumC4244MHt, EnumC4221MGw enumC4221MGw, EnumC4222MGx enumC4222MGx, EnumC4235MHk enumC4235MHk, MHD mhd, EnumC4223MGy enumC4223MGy, MHL mhl, Mm8 mm8, Integer num, Integer num2, Integer num3, String str, JSONArray jSONArray, boolean z) {
        MHM mhm;
        0K2 r1 = mm8.A00.A5Z("meta_ai_memu_onboarding");
        if (r1.isSampled()) {
            JSONObject jSONObjectA1B = 001.A1B();
            if (z) {
                jSONObjectA1B.put("has_extended_capture_photos", z);
            }
            if (num2 != null) {
                jSONObjectA1B.put("success_count", num2.intValue());
            }
            if (num3 != null) {
                jSONObjectA1B.put(Nc0.A00(101), num3.intValue());
            }
            if (jSONArray != null) {
                jSONObjectA1B.put("verification_results", jSONArray);
            }
            r1.A7o(enumC4244MHt, "event_type");
            r1.A9w("surface_session_id", mm8.A08);
            r1.A9w("bottom_sheet_session_id", mm8.A04);
            r1.A9w("intent_session_id", mm8.A06);
            java.util.Map map = mm8.A0A;
            r1.A8a("app_context_data", map);
            r1.A9w("thread_type", map != null ? 001.A0h("thread_type", map) : null);
            String str2 = mm8.A09;
            if (str2 == null) {
                mhm = null;
            } else if ("AI_BOT".equals(str2)) {
                mhm = MHM.AI_BOT;
            } else {
                mhm = "GROUP".equals(str2) ? MHM.GROUP : MHM.ONE_TO_ONE;
            }
            r1.A7o(mhm, "thread_type_enum");
            Fv3.A1J(mm8.A01, r1);
            r1.A9w("entry_point_string_override", mm8.A05);
            r1.A7o(enumC4235MHk, "exit_reason");
            r1.A7o(mhd, "onboarding_result");
            r1.A7o(enumC4222MGx, "capture_type");
            r1.A8Y("num_images_selected", num != null ? 18m.A0d(num) : null);
            r1.A7o(enumC4221MGw, "action_result");
            r1.A9w("extended_capture_extras", jSONObjectA1B.length() > 0 ? jSONObjectA1B.toString() : null);
            r1.A7o(mm8.A02, "surface");
            r1.A9w("surface_string_override", mm8.A07);
            r1.A9w("error_extras", str);
            r1.A7o(enumC4223MGy, "error_code");
            r1.A7o(mhl, "restart_reason");
            r1.EAs();
        }
    }

    public static final void A01(EnumC4244MHt enumC4244MHt, EnumC4221MGw enumC4221MGw, EnumC4222MGx enumC4222MGx, EnumC4223MGy enumC4223MGy, Mm8 mm8, String str) {
        A00(enumC4244MHt, enumC4221MGw, enumC4222MGx, null, null, enumC4223MGy, null, mm8, null, null, null, str, null, false);
    }

    public static final void A02(EnumC4244MHt enumC4244MHt, Mm8 mm8) {
        A00(enumC4244MHt, null, null, null, null, null, null, mm8, null, null, null, null, null, false);
    }

    public static final void A03(EnumC4244MHt enumC4244MHt, Mm8 mm8, Integer num) {
        A00(enumC4244MHt, null, null, null, null, null, null, mm8, num, null, null, null, null, false);
    }

    public final void A04() {
        A02(EnumC4244MHt.A0S, this);
    }

    public final void A05() {
        A02(EnumC4244MHt.A0T, this);
    }

    public final void A06(EnumC4235MHk enumC4235MHk, boolean z) {
        A00(EnumC4244MHt.A0M, null, null, enumC4235MHk, null, null, null, this, null, null, null, null, null, z);
    }

    public final void A07(MHD mhd, boolean z) {
        A00(EnumC4244MHt.A0Q, null, null, null, mhd, null, null, this, null, null, null, null, null, z);
    }
}
