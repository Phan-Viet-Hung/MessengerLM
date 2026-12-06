package X;

import app.hushmessenger.extension.TonePalette;
import java.util.Locale;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDX implements NTJ {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:101:0x02da  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code duplicated, block: B:14:0x0062  */
    /* JADX WARN: Code duplicated, block: B:16:0x0069  */
    /* JADX WARN: Code duplicated, block: B:25:0x009e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:34:0x010b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0197  */
    /* JADX WARN: Code duplicated, block: B:42:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:43:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:44:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:50:0x0207  */
    /* JADX WARN: Code duplicated, block: B:51:0x020b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0219  */
    /* JADX WARN: Code duplicated, block: B:55:0x0220  */
    /* JADX WARN: Code duplicated, block: B:59:0x022b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0236  */
    /* JADX WARN: Code duplicated, block: B:65:0x0241  */
    /* JADX WARN: Code duplicated, block: B:69:0x024c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0257  */
    /* JADX WARN: Code duplicated, block: B:75:0x0262  */
    /* JADX WARN: Code duplicated, block: B:78:0x026d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0271  */
    /* JADX WARN: Code duplicated, block: B:80:0x0275  */
    /* JADX WARN: Code duplicated, block: B:81:0x0279  */
    /* JADX WARN: Code duplicated, block: B:83:0x0282  */
    /* JADX WARN: Code duplicated, block: B:84:0x0286  */
    /* JADX WARN: Code duplicated, block: B:86:0x0292  */
    /* JADX WARN: Code duplicated, block: B:87:0x0294  */
    /* JADX WARN: Code duplicated, block: B:89:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:91:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:95:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:96:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:99:0x02d2  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        String strA0E;
        Locale locale;
        String strReplace;
        String strReplace2;
        int iHashCode;
        String str;
        String strA00;
        Integer num;
        C1887LJo c1887LJo;
        String strA0E2;
        String strA0E3;
        L76 l76A05;
        MOR mor;
        L76 l76A06;
        C4433MPi c4433MPi;
        C4387MNo c4387MNo;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != 1348595218) {
            return null;
        }
        LJY ljy = new LJY(lm3.A00);
        MFI mfi = (MFI) ljy.A0D("state", MFI.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        if (mfi == null) {
            String strA0F = ljy.A0F("status");
            strA0E = ljy.A0E("terminal_reason");
            String strA12 = 4HW.A12(strA0F);
            locale = Locale.ROOT;
            csz.A0b(locale);
            strReplace = strA12.toLowerCase(locale).replace(' ', '_').replace('-', '_');
            if (strReplace.length() > 0) {
                return null;
            }
            switch (strReplace.hashCode()) {
                case -1884319283:
                    if (strReplace.equals("stopped")) {
                        num = 0Rv.A0u;
                    } else {
                        num = 0Rv.A0C;
                    }
                    break;
                case -1700134442:
                    if (strReplace.equals(18j.A00(135))) {
                        num = 0Rv.A0C;
                    } else {
                        if (strA0E != null) {
                            strReplace2 = 4HW.A12(strA0E).toLowerCase(locale).replace(' ', '_').replace('-', '_');
                            iHashCode = strReplace2.hashCode();
                            if (iHashCode == -1269707155) {
                                if (iHashCode == 339508214) {
                                    if (iHashCode != 1487165232) {
                                    }
                                    break;
                                } else if (!strReplace2.equals("user_stop")) {
                                    num = 0Rv.A0u;
                                    break;
                                }
                            } else {
                                if (strReplace2.equals("user_control_heartbeat_timed_out")) {
                                    num = 0Rv.A0Y;
                                }
                                break;
                            }
                        }
                        num = 0Rv.A1G;
                    }
                    break;
                case -1402931637:
                    if (strReplace.equals("completed")) {
                        num = 0Rv.A15;
                    } else {
                        num = 0Rv.A0C;
                    }
                    break;
                case -1281977283:
                    if (strReplace.equals("failed")) {
                        num = 0Rv.A1G;
                    } else {
                        num = 0Rv.A0C;
                    }
                    break;
                case -995321554:
                    str = "paused";
                    if (strReplace.equals(str)) {
                        num = 0Rv.A0j;
                    } else {
                        num = 0Rv.A0C;
                    }
                    break;
                case -948696717:
                    if (strReplace.equals("queued")) {
                        num = 0Rv.A00;
                    } else {
                        num = 0Rv.A0C;
                    }
                    break;
                case -435997651:
                    if (strReplace.equals("needs_user")) {
                        num = 0Rv.A0Y;
                    } else {
                        num = 0Rv.A0C;
                    }
                    break;
                case 106703273:
                    strA00 = "awaiting_user_input";
                    if (strReplace.equals(strA00)) {
                        num = 0Rv.A0N;
                    } else {
                        num = 0Rv.A0C;
                    }
                    break;
                case 1116313165:
                    strA00 = 7Bq.A00(608);
                    if (strReplace.equals(strA00)) {
                        num = 0Rv.A0N;
                    } else {
                        num = 0Rv.A0C;
                    }
                    break;
                case 1316806720:
                    if (strReplace.equals(000.A00(181))) {
                        num = 0Rv.A01;
                    } else {
                        num = 0Rv.A0C;
                    }
                    break;
                case 1972572290:
                    str = "user_controlled";
                    if (strReplace.equals(str)) {
                        num = 0Rv.A0j;
                    } else {
                        num = 0Rv.A0C;
                    }
                    break;
                default:
                    num = 0Rv.A0C;
                    break;
            }
        } else {
            switch (mfi.ordinal()) {
                case TonePalette.NEUTRAL /* 1 */:
                    num = 0Rv.A15;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    num = 0Rv.A1G;
                    break;
                case 3:
                    num = 0Rv.A0Y;
                    break;
                case 4:
                    num = 0Rv.A0j;
                    break;
                case 5:
                    num = 0Rv.A00;
                    break;
                case 6:
                    num = 0Rv.A01;
                    break;
                case 7:
                    num = 0Rv.A0u;
                    break;
                case 8:
                    num = 0Rv.A0N;
                    break;
                case 9:
                    num = 0Rv.A0C;
                    break;
                default:
                    String strA0F2 = ljy.A0F("status");
                    strA0E = ljy.A0E("terminal_reason");
                    String strA13 = 4HW.A12(strA0F2);
                    locale = Locale.ROOT;
                    csz.A0b(locale);
                    strReplace = strA13.toLowerCase(locale).replace(' ', '_').replace('-', '_');
                    if (strReplace.length() > 0) {
                        return null;
                    }
                    switch (strReplace.hashCode()) {
                        case -1884319283:
                            if (strReplace.equals("stopped")) {
                                num = 0Rv.A0C;
                            } else {
                                num = 0Rv.A0u;
                            }
                            break;
                        case -1700134442:
                            if (strReplace.equals(18j.A00(135))) {
                                num = 0Rv.A0C;
                            } else {
                                if (strA0E != null) {
                                    strReplace2 = 4HW.A12(strA0E).toLowerCase(locale).replace(' ', '_').replace('-', '_');
                                    iHashCode = strReplace2.hashCode();
                                    if (iHashCode == -1269707155) {
                                        if (strReplace2.equals("user_control_heartbeat_timed_out")) {
                                            num = 0Rv.A0Y;
                                        }
                                        break;
                                    } else if (iHashCode == 339508214) {
                                        if (!strReplace2.equals("user_stop")) {
                                            num = 0Rv.A0u;
                                            break;
                                        }
                                    } else if (iHashCode != 1487165232 && strReplace2.equals("awaiting_user_input_timed_out")) {
                                        num = 0Rv.A0Y;
                                        break;
                                    }
                                }
                                num = 0Rv.A1G;
                            }
                            break;
                        case -1402931637:
                            if (strReplace.equals("completed")) {
                                num = 0Rv.A0C;
                            } else {
                                num = 0Rv.A15;
                            }
                            break;
                        case -1281977283:
                            if (strReplace.equals("failed")) {
                                num = 0Rv.A0C;
                            } else {
                                num = 0Rv.A1G;
                            }
                            break;
                        case -995321554:
                            str = "paused";
                            if (strReplace.equals(str)) {
                                num = 0Rv.A0C;
                            } else {
                                num = 0Rv.A0j;
                            }
                            break;
                        case -948696717:
                            if (strReplace.equals("queued")) {
                                num = 0Rv.A0C;
                            } else {
                                num = 0Rv.A00;
                            }
                            break;
                        case -435997651:
                            if (strReplace.equals("needs_user")) {
                                num = 0Rv.A0C;
                            } else {
                                num = 0Rv.A0Y;
                            }
                            break;
                        case 106703273:
                            strA00 = "awaiting_user_input";
                            if (strReplace.equals(strA00)) {
                                num = 0Rv.A0C;
                            } else {
                                num = 0Rv.A0N;
                            }
                            break;
                        case 1116313165:
                            strA00 = 7Bq.A00(608);
                            if (strReplace.equals(strA00)) {
                                num = 0Rv.A0N;
                            } else {
                                num = 0Rv.A0C;
                            }
                            break;
                        case 1316806720:
                            if (strReplace.equals(000.A00(181))) {
                                num = 0Rv.A0C;
                            } else {
                                num = 0Rv.A01;
                            }
                            break;
                        case 1972572290:
                            str = "user_controlled";
                            if (strReplace.equals(str)) {
                                num = 0Rv.A0j;
                            } else {
                                num = 0Rv.A0C;
                            }
                            break;
                        default:
                            num = 0Rv.A0C;
                            break;
                    }
                    break;
            }
        }
        L76 l76A07 = ljy.A05(LJX.class, "open_link");
        if (l76A07 != null) {
            c1887LJo = new C1887LJo(l76A07.A00);
            strA0E2 = c1887LJo.A0E("android_deeplink_url");
            if (strA0E2 == null || QJX.A19(strA0E2)) {
                strA0E2 = c1887LJo.A0F("deeplink_url");
                if (QJX.A19(strA0E2)) {
                }
            }
            String strA0F3 = ljy.A0F("browser_task_id");
            strA0E3 = ljy.A0E("session_id");
            if (strA0E3 == null) {
                strA0E3 = "";
            }
            JSONObject jSONObject = ljy.A00;
            int iOptInt = jSONObject.optInt("version");
            long jA04 = ljy.A04("updated_at_ms");
            String strA0E4 = ljy.A0E("title");
            String str2 = strA0E4 != null ? strA0E4 : "";
            String strA0E5 = ljy.A0E("activity_title");
            String strA0E6 = ljy.A0E("status_label");
            l76A05 = ljy.A05(LJV.class, "current_site");
            if (l76A05 != null) {
                JSONObject jSONObject2 = l76A05.A00;
                String strA0n = 4HX.A0n(jSONObject2, "domain");
                String strA0n2 = 4HX.A0n(jSONObject2, "page_title");
                String strA0n3 = 4HX.A0n(jSONObject2, "url");
                mor = new MOR();
                mor.A00 = strA0n;
                mor.A01 = strA0n2;
                mor.A02 = strA0n3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                mor = null;
            }
            int iOptInt2 = jSONObject.optInt("step_count");
            l76A06 = ljy.A05(LJW.class, "encrypted_screenshot");
            if (l76A06 != null) {
                C1890LJr c1890LJr = new C1890LJr(l76A06.A00);
                String strA0F4 = c1890LJr.A0F("direct_path");
                String strA0F5 = c1890LJr.A0F("media_key");
                String strA0F6 = c1890LJr.A0F("file_sha256");
                String strA0F7 = c1890LJr.A0F("file_enc_sha256");
                String strA0F8 = c1890LJr.A0F("mime_type");
                long jA05 = c1890LJr.A04("file_length");
                c4433MPi = new C4433MPi();
                c4433MPi.A01 = strA0F4;
                c4433MPi.A04 = strA0F5;
                c4433MPi.A03 = strA0F6;
                c4433MPi.A02 = strA0F7;
                c4433MPi.A05 = strA0F8;
                c4433MPi.A00 = jA05;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c4433MPi = null;
            }
            Boolean boolValueOf = Boolean.valueOf(ljy.A0G("preview_available"));
            Integer numA0n = 4HW.A0n(Nc0.A00(567), jSONObject);
            Boolean boolValueOf2 = Boolean.valueOf(ljy.A0G("capacity_blocked"));
            String strA0E7 = ljy.A0E(Fv2.A00(269));
            Long lValueOf = Long.valueOf(ljy.A04("parked_expires_at_ms"));
            String strA0E8 = ljy.A0E("terminal_reason");
            String strA0E9 = ljy.A0E("successor_card_id");
            if (strA0E2 != null) {
                String strA0F9 = c1887LJo != null ? c1887LJo.A0F("text") : null;
                c4387MNo = new C4387MNo();
                c4387MNo.A01 = strA0E2;
                c4387MNo.A00 = strA0F9;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c4387MNo = null;
            }
            C6402NEa c6402NEa = new C6402NEa();
            c6402NEa.A0C = strA0F3;
            c6402NEa.A0E = strA0E3;
            c6402NEa.A01 = iOptInt;
            c6402NEa.A02 = jA04;
            c6402NEa.A0I = str2;
            c6402NEa.A0B = strA0E5;
            c6402NEa.A09 = num;
            c6402NEa.A0F = strA0E6;
            c6402NEa.A05 = mor;
            c6402NEa.A00 = iOptInt2;
            c6402NEa.A03 = c4433MPi;
            c6402NEa.A07 = boolValueOf;
            c6402NEa.A08 = numA0n;
            c6402NEa.A06 = boolValueOf2;
            c6402NEa.A0D = strA0E7;
            c6402NEa.A0A = lValueOf;
            c6402NEa.A0H = strA0E8;
            c6402NEa.A0G = strA0E9;
            c6402NEa.A04 = c4387MNo;
            c6402NEa.A0J = QJa.A00;
            return C5307Mm5.A03(c6402NEa);
        }
        c1887LJo = null;
        strA0E2 = null;
        String strA0F10 = ljy.A0F("browser_task_id");
        strA0E3 = ljy.A0E("session_id");
        if (strA0E3 == null) {
            strA0E3 = "";
        }
        JSONObject jSONObject3 = ljy.A00;
        int iOptInt3 = jSONObject3.optInt("version");
        long jA06 = ljy.A04("updated_at_ms");
        String strA0E10 = ljy.A0E("title");
        if (strA0E10 != null) {
        }
        String strA0E11 = ljy.A0E("activity_title");
        String strA0E12 = ljy.A0E("status_label");
        l76A05 = ljy.A05(LJV.class, "current_site");
        if (l76A05 != null) {
            JSONObject jSONObject4 = l76A05.A00;
            String strA0n4 = 4HX.A0n(jSONObject4, "domain");
            String strA0n5 = 4HX.A0n(jSONObject4, "page_title");
            String strA0n6 = 4HX.A0n(jSONObject4, "url");
            mor = new MOR();
            mor.A00 = strA0n4;
            mor.A01 = strA0n5;
            mor.A02 = strA0n6;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            mor = null;
        }
        int iOptInt4 = jSONObject3.optInt("step_count");
        l76A06 = ljy.A05(LJW.class, "encrypted_screenshot");
        if (l76A06 != null) {
            C1890LJr c1890LJr2 = new C1890LJr(l76A06.A00);
            String strA0F11 = c1890LJr2.A0F("direct_path");
            String strA0F12 = c1890LJr2.A0F("media_key");
            String strA0F13 = c1890LJr2.A0F("file_sha256");
            String strA0F14 = c1890LJr2.A0F("file_enc_sha256");
            String strA0F15 = c1890LJr2.A0F("mime_type");
            long jA07 = c1890LJr2.A04("file_length");
            c4433MPi = new C4433MPi();
            c4433MPi.A01 = strA0F11;
            c4433MPi.A04 = strA0F12;
            c4433MPi.A03 = strA0F13;
            c4433MPi.A02 = strA0F14;
            c4433MPi.A05 = strA0F15;
            c4433MPi.A00 = jA07;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c4433MPi = null;
        }
        Boolean boolValueOf3 = Boolean.valueOf(ljy.A0G("preview_available"));
        Integer numA0n2 = 4HW.A0n(Nc0.A00(567), jSONObject3);
        Boolean boolValueOf4 = Boolean.valueOf(ljy.A0G("capacity_blocked"));
        String strA0E13 = ljy.A0E(Fv2.A00(269));
        Long lValueOf2 = Long.valueOf(ljy.A04("parked_expires_at_ms"));
        String strA0E14 = ljy.A0E("terminal_reason");
        String strA0E15 = ljy.A0E("successor_card_id");
        if (strA0E2 != null) {
            if (c1887LJo != null) {
            }
            c4387MNo = new C4387MNo();
            c4387MNo.A01 = strA0E2;
            c4387MNo.A00 = strA0F9;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c4387MNo = null;
        }
        C6402NEa c6402NEa2 = new C6402NEa();
        c6402NEa2.A0C = strA0F10;
        c6402NEa2.A0E = strA0E3;
        c6402NEa2.A01 = iOptInt3;
        c6402NEa2.A02 = jA06;
        c6402NEa2.A0I = str2;
        c6402NEa2.A0B = strA0E11;
        c6402NEa2.A09 = num;
        c6402NEa2.A0F = strA0E12;
        c6402NEa2.A05 = mor;
        c6402NEa2.A00 = iOptInt4;
        c6402NEa2.A03 = c4433MPi;
        c6402NEa2.A07 = boolValueOf3;
        c6402NEa2.A08 = numA0n2;
        c6402NEa2.A06 = boolValueOf4;
        c6402NEa2.A0D = strA0E13;
        c6402NEa2.A0A = lValueOf2;
        c6402NEa2.A0H = strA0E14;
        c6402NEa2.A0G = strA0E15;
        c6402NEa2.A04 = c4387MNo;
        c6402NEa2.A0J = QJa.A00;
        return C5307Mm5.A03(c6402NEa2);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof C6402NEa) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof C6402NEa) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
