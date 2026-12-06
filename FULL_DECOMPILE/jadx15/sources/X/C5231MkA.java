package X;

import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: renamed from: X.MkA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5231MkA {
    public MHV A00;
    public final 0Iz A01;
    public final InterfaceC6707NSb A02;
    public final InterfaceC6738NTg A03;
    public final C4756Mb8 A04;
    public final C4846Mcd A05;
    public final Set A06;
    public final Set A07;

    public /* synthetic */ C5231MkA(InterfaceC6707NSb interfaceC6707NSb, C4846Mcd c4846Mcd) {
        N50 n50A00 = AbstractC4531MTi.A00(interfaceC6707NSb, c4846Mcd.A01);
        C4756Mb8 c4756Mb8A00 = AbstractC4530MTh.A00(interfaceC6707NSb, c4846Mcd.A01);
        0Iz r0 = 4ac.A00(interfaceC6707NSb);
        this.A02 = interfaceC6707NSb;
        this.A05 = c4846Mcd;
        this.A03 = n50A00;
        this.A04 = c4756Mb8A00;
        this.A01 = r0;
        this.A07 = 4HW.A18();
        this.A06 = 4HW.A18();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:8:0x007e  */
    public static final void A00(MHV mhv, EnumC4225MHa enumC4225MHa, C5231MkA c5231MkA, Long l, String str, String str2, String str3, String str4) {
        String str5;
        boolean z;
        String str6 = str2;
        C4846Mcd c4846Mcd = c5231MkA.A05;
        MetaAILoggingParams metaAILoggingParams = c4846Mcd.A01;
        02y r11 = 02y.A00("app_session_id", metaAILoggingParams.A04);
        String str7 = c4846Mcd.A0A;
        java.util.Map mapA0M = 4NS.A0M(new 02y[]{r11, 02y.A00("surface_session_id", str7), 02y.A00("camera_entry_point", metaAILoggingParams.A08), 02y.A00("camera_destination", metaAILoggingParams.A07), 02y.A00("entrypoint", metaAILoggingParams.A09)});
        0K2 r2 = c5231MkA.A01.A5Z("meta_ai_write_with_ai_events");
        if (r2.isSampled()) {
            r2.A9w("event_name", str);
            r2.A9w("intent_session_id", "");
            r2.A9w("bottom_sheet_session_id", metaAILoggingParams.A06);
            Integer num = c4846Mcd.A05;
            r2.A7o(AbstractC4963MeX.A00(num), "surface");
            r2.A7o(enumC4225MHa, "trigger_action");
            if (0Rv.A0Y != num) {
                str5 = str6;
                if (str2 == null) {
                    str5 = "";
                }
            } else {
                str5 = "";
            }
            r2.A9w("write_suggestion_content", str5);
            r2.A9w("write_suggestion_id", "");
            r2.A7o(mhv, "prompt_source");
            C4437MPm c4437MPm = c4846Mcd.A02;
            String str8 = c4437MPm.A02;
            r2.A9w("initial_content", str8);
            r2.A9w("prompt_text", str3);
            r2.A9w("prompt_request_id", str4);
            r2.A8Y("suggested_prompt_index", l);
            MO2 mo2 = c4437MPm.A01;
            LinkedHashMap linkedHashMapA13 = 18k.A13();
            if (mo2 != null) {
                String str9 = mo2.A01;
                if (str9 != null) {
                    linkedHashMapA13.put("prompt_id", str9);
                }
                linkedHashMapA13.put(Yor.A00(4), mo2.A00);
            }
            if (linkedHashMapA13.isEmpty()) {
                linkedHashMapA13 = null;
            }
            r2.A8a("write_context", linkedHashMapA13);
            if (str8 == null) {
                str8 = "";
            }
            if (!Dhg.A0x("@\\[\\d+:(.+?)]").A09(str8)) {
                if (str2 == null) {
                    str6 = "";
                }
                z = Dhg.A0x("@\\[\\d+:(.+?)]").A09(str6);
            }
            r2.A7P("has_mentions", Boolean.valueOf(z));
            r2.A8a("app_context_data", mapA0M);
            r2.A9w("surface_session_id", str7);
            r2.A9w("surface_string_override", c4846Mcd.A0B);
            r2.A9w("entrypoint", c4846Mcd.A08);
            r2.A7o(MH2.LLM, "suggestion_source");
            r2.EAs();
        }
    }

    public static final void A01(MHV mhv, EnumC4225MHa enumC4225MHa, C5231MkA c5231MkA, String str, String str2) {
        c5231MkA.A07.clear();
        A00(mhv, enumC4225MHa, c5231MkA, null, "generate_write_suggestions", null, str, str2);
        c5231MkA.A00 = mhv;
    }

    public final void A02() {
        InterfaceC6738NTg interfaceC6738NTg = this.A03;
        C4846Mcd c4846Mcd = this.A05;
        Integer num = c4846Mcd.A05;
        EnumC4245MHu enumC4245MHuA00 = AbstractC4963MeX.A00(num);
        String str = c4846Mcd.A0B;
        EnumC4237MHm enumC4237MHm = EnumC4237MHm.WRITE;
        interfaceC6738NTg.EDA(enumC4237MHm, enumC4245MHuA00, str);
        interfaceC6738NTg.EDB(enumC4237MHm, AbstractC4963MeX.A00(num), str);
    }
}
