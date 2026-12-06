package X;

import app.hushmessenger.extension.TonePalette;
import java.util.Locale;

/* JADX INFO: renamed from: X.MmE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5311MmE {
    public static final 19A A00 = new 19A("^health-provider:", 197.A03);

    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    public static final Integer A00(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String strA03 = A03(str);
        if (strA03 == null) {
            return null;
        }
        switch (strA03.hashCode()) {
            case -1849484746:
                if (strA03.equals("applehealth")) {
                    return 0Rv.A00;
                }
                return null;
            case -1542647339:
                str2 = "googlehealth";
                if (strA03.equals(str2)) {
                    return 0Rv.A01;
                }
                return null;
            case -1409610251:
                str4 = "arccos";
                if (strA03.equals(str4)) {
                    return 0Rv.A0u;
                }
                return null;
            case -1253078918:
                str5 = "garmin";
                if (strA03.equals(str5)) {
                    return 0Rv.A0C;
                }
                return null;
            case -1101226635:
                str2 = "googlehealthconnect";
                if (strA03.equals(str2)) {
                    return 0Rv.A01;
                }
                return null;
            case -891993349:
                if (strA03.equals("strava")) {
                    return 0Rv.A0N;
                }
                return null;
            case -575974608:
                str5 = "garminconnect";
                if (strA03.equals(str5)) {
                    return 0Rv.A0C;
                }
                return null;
            case -78017577:
                str4 = "arccosgolf";
                if (strA03.equals(str4)) {
                    return 0Rv.A0u;
                }
                return null;
            case -1027515:
                str3 = "ouraring";
                if (strA03.equals(str3)) {
                    return 0Rv.A0Y;
                }
                return null;
            case 3422869:
                str3 = "oura";
                if (strA03.equals(str3)) {
                    return 0Rv.A0Y;
                }
                return null;
            case 52778766:
                str2 = "healthconnect";
                if (strA03.equals(str2)) {
                    return 0Rv.A01;
                }
                return null;
            case 337648503:
                if (strA03.equals("18birdies")) {
                    return 0Rv.A0j;
                }
                return null;
            default:
                return null;
        }
    }

    public static final Integer A01(String str, String str2) {
        Integer numA00 = A00(str != null ? A00.A03(str, "") : null);
        if (numA00 != null) {
            return numA00;
        }
        Integer numA01 = A00(str2);
        return numA01 == null ? 0Rv.A15 : numA01;
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "Health Connect";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "Garmin";
            case 3:
                return "Strava";
            case 4:
                return "Oura";
            case 5:
                return "18Birdies";
            case 6:
                return "Arccos";
            case 7:
                return null;
            default:
                return "Health";
        }
    }

    public static final String A03(String str) {
        if (str != null) {
            Locale locale = Locale.ROOT;
            csz.A0b(locale);
            String lowerCase = str.toLowerCase(locale);
            StringBuilder sbA0q = 001.A0q();
            int length = lowerCase.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = lowerCase.charAt(i);
                if (Character.isLetterOrDigit(cCharAt)) {
                    sbA0q.append(cCharAt);
                }
            }
            String string = sbA0q.toString();
            if (string.length() > 0) {
                return string;
            }
        }
        return null;
    }

    public static final String A04(String str, String str2) {
        Integer numA01 = A01(str, str2);
        if (numA01 == 0Rv.A15) {
            String strA03 = A03(str);
            if (strA03 != null) {
                return strA03;
            }
            String strA04 = A03(str2);
            return strA04 == null ? "" : strA04;
        }
        switch (numA01.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "google-health-connect";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "garmin";
            case 3:
                return "strava";
            case 4:
                return "oura";
            case 5:
                return "18birdies";
            case 6:
                return "arccos";
            case 7:
                return "unknown";
            default:
                return "apple-health";
        }
    }
}
