package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.arenamarket.logging.MsgrArenaLoggingContext;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMS {
    public 0Iz A00;
    public volatile String A01;

    public final void A00(MHF mhf, EnumC4226MHb enumC4226MHb, EnumC4239MHo enumC4239MHo, EnumC4227MHc enumC4227MHc, MHW mhw, EIq eIq, MsgrArenaLoggingContext msgrArenaLoggingContext, Integer num, Integer num2, String str, String str2, String str3, String str4) {
        String strA00;
        String str5;
        csz.A0n(msgrArenaLoggingContext);
        csz.A0o(mhw);
        0K2 r1 = this.A00.A5Z("msgr_arena_flow");
        if (r1.isSampled()) {
            r1.A7o(mhw, "page_type");
            r1.A7o(enumC4239MHo, "step");
            if (mhw != MHW.MSGR_THREAD && (str5 = this.A01) != null) {
                r1.A9w("flow_id", str5);
            }
            if (str4 != null) {
                r1.A9w("render_instance_id", str4);
            }
            MHG mhg = msgrArenaLoggingContext.A00;
            if (mhg != null) {
                Fv3.A1J(mhg, r1);
            }
            String str6 = msgrArenaLoggingContext.A01;
            if (str6 != null) {
                r1.A9w("market_id", str6);
            }
            if (str2 != null) {
                r1.A9w("outcome_id", str2);
            }
            if (str3 != null) {
                r1.A9w("trade_id", str3);
            }
            if (num2 != null) {
                r1.A8Y("points_wagered", 18m.A0d(num2));
            }
            if (mhf != null) {
                r1.A7o(mhf, "account_state");
            }
            if (enumC4226MHb != null) {
                r1.A7o(enumC4226MHb, "result");
            }
            if (enumC4227MHc != null) {
                r1.A7o(enumC4227MHc, "market_state");
            }
            if (eIq != null) {
                r1.A7o(eIq, "pick_eligibility");
            }
            if (str != null) {
                r1.A9w("take_id", str);
            }
            if (num != null) {
                switch (num.intValue()) {
                    case TonePalette.NEUTRAL /* 1 */:
                        strA00 = "back";
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        strA00 = "background";
                        break;
                    case 3:
                        strA00 = ANQ.A00(752);
                        break;
                    case 4:
                        strA00 = "countdown_error";
                        break;
                    case 5:
                        strA00 = "discarded";
                        break;
                    case 6:
                        strA00 = "dismissed";
                        break;
                    case 7:
                        strA00 = "dispatch_error";
                        break;
                    case 8:
                        strA00 = 4HV.A00(610);
                        break;
                    case 9:
                        strA00 = "empty";
                        break;
                    case 10:
                        strA00 = "malformed_response";
                        break;
                    case 11:
                        strA00 = Nc0.A00(230);
                        break;
                    case 12:
                        strA00 = "timeout";
                        break;
                    case 13:
                        strA00 = "unknown";
                        break;
                    case 14:
                        strA00 = "unsupported_thread_context";
                        break;
                    case 15:
                        strA00 = "user_cancel";
                        break;
                    case 16:
                        strA00 = css.A00(91);
                        break;
                    default:
                        strA00 = "after_save_error";
                        break;
                }
                r1.A9w("reason", strA00);
            }
            r1.EAs();
        }
    }

    public final void A01(MHF mhf, MHW mhw, MsgrArenaLoggingContext msgrArenaLoggingContext, EnumC4211MGe enumC4211MGe, Integer num, Integer num2, String str, String str2, String str3, java.util.Map map) {
        csz.A0n(msgrArenaLoggingContext);
        csz.A0g(map);
        0K2 r3 = this.A00.A5Z("msgr_arena_interactions");
        if (r3.isSampled()) {
            r3.A7o(mhw, "page_type");
            r3.A9w("component_id", enumC4211MGe.componentId);
            r3.A9w("interaction_type", enumC4211MGe.interactionType);
            r3.A9w(18j.A00(2174), num.intValue() != 0 ? "unknown" : "tap");
            String str4 = this.A01;
            if (str4 != null) {
                r3.A9w("flow_id", str4);
            }
            if (str3 != null) {
                r3.A9w("render_instance_id", str3);
            }
            MHG mhg = msgrArenaLoggingContext.A00;
            if (mhg != null) {
                Fv3.A1J(mhg, r3);
            }
            String str5 = msgrArenaLoggingContext.A01;
            if (str5 != null) {
                r3.A9w("market_id", str5);
            }
            if (str != null) {
                r3.A9w("outcome_id", str);
            }
            if (str2 != null) {
                r3.A9w("trade_id", str2);
            }
            if (num2 != null) {
                r3.A8Y("points_wagered", 18m.A0d(num2));
            }
            if (mhf != null) {
                r3.A7o(mhf, "account_state");
            }
            if (!map.isEmpty()) {
                LinkedHashMap linkedHashMapA14 = 7Bt.A14(map);
                Iterator itA17 = 001.A17(map);
                while (itA17.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(itA17);
                    linkedHashMapA14.put(((MDW) entryA1A.getKey()).wireValue, entryA1A.getValue());
                }
                r3.A8a("interaction_data", linkedHashMapA14);
            }
            r3.EAs();
        }
    }
}
