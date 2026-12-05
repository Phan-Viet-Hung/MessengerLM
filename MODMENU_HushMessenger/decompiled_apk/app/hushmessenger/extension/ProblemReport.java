package app.hushmessenger.extension;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class ProblemReport {
    static final String CHANNEL_PREFIX = "messenger_orca_";
    static final int MAX_FACT = 120;
    static final int MAX_LENGTH = 6000;
    static final int MAX_LOWERED = 12;
    static final int MAX_NOTIFICATIONS = 400;
    static final String NEW_ISSUE = "https://github.com/SysAdminDoc/HushMessenger/issues/new";
    static final String OFFICIAL_KEY = "pILfM6XBAkLIsBqcZOcJwc8X0aSiyEn02TkUWKrbs8w=";
    static final String WHAT_EXPECTED = "What I expected:";
    static final String WHAT_HAPPENED = "What happened:";
    private static final Pattern CHANNEL_ID = Pattern.compile("[A-Za-z0-9_.-]{1,48}");
    private static final Pattern CHANNEL_UUID = Pattern.compile("@[0-9A-Fa-f]{8}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{12}$");
    static final Pattern ORIGINAL = Pattern.compile("([0-9][0-9A-Za-z.]{0,31})\\|([1-9][0-9]{0,9})\\|([0-9A-Za-z]{1,16})");

    private ProblemReport() {
    }

    static String patchedFrom(String str, boolean z) {
        if (z) {
            return "none, UI preview";
        }
        Pattern pattern = ORIGINAL;
        if (str == null) {
            str = "";
        }
        Matcher matcher = pattern.matcher(str);
        if (!matcher.matches()) {
            return "unknown";
        }
        return matcher.group(1) + " (" + matcher.group(2) + ", " + matcher.group(3) + " mapping)";
    }

    static String bundle(String str) {
        if (str == null || str.isEmpty()) {
            return "unsigned, not an official release";
        }
        if (OFFICIAL_KEY.equals(str)) {
            return "official, signed";
        }
        String strReplaceAll = str.replaceAll("[^A-Za-z0-9+/=]", "");
        return "signed with another key (" + strReplaceAll.substring(0, Math.min(8, strReplaceAll.length())) + ")";
    }

    static final class Facts {
        final String androidRelease;
        final String bundle;
        final List<String> controlsOn;
        final String galleryOutcome;
        final String hushVersion;
        final String lastCrash;
        final String manufacturer;
        final long messengerCode;
        final String messengerVersion;
        final String model;
        final String notifications;
        final String patchedFrom;
        final boolean paused;
        final boolean safeMode;
        final int sdk;

        Facts(String str, String str2, long j, String str3, String str4, String str5, String str6, int i, boolean z, boolean z2, List<String> list) {
            this(str, str2, j, str3, str4, str5, str6, i, z, z2, list, "NOT_USED");
        }

        Facts(String str, String str2, long j, String str3, String str4, String str5, String str6, int i, boolean z, boolean z2, List<String> list, String str7) {
            this(str, str2, j, str3, str4, str5, str6, i, z, z2, list, str7, "");
        }

        Facts(String str, String str2, long j, String str3, String str4, String str5, String str6, int i, boolean z, boolean z2, List<String> list, String str7, String str8) {
            this(str, str2, j, str3, str4, str5, str6, i, z, z2, list, str7, str8, "");
        }

        Facts(String str, String str2, long j, String str3, String str4, String str5, String str6, int i, boolean z, boolean z2, List<String> list, String str7, String str8, String str9) {
            this(str, str2, j, str3, ProblemReport.bundle(""), str4, str5, str6, i, z, z2, list, str7, str8, str9);
        }

        Facts(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, int i, boolean z, boolean z2, List<String> list, String str8, String str9, String str10) {
            this.hushVersion = ProblemReport.clean(str);
            this.messengerVersion = ProblemReport.clean(str2);
            this.messengerCode = j;
            this.patchedFrom = ProblemReport.clean(str3);
            this.bundle = ProblemReport.clean(str4);
            this.manufacturer = ProblemReport.clean(str5);
            this.model = ProblemReport.clean(str6);
            this.androidRelease = ProblemReport.clean(str7);
            this.sdk = i;
            this.paused = z;
            this.safeMode = z2;
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                for (String str11 : list) {
                    if (!ProblemReport.clean(str11).isEmpty()) {
                        arrayList.add(ProblemReport.clean(str11));
                    }
                }
            }
            this.controlsOn = Collections.unmodifiableList(arrayList);
            this.galleryOutcome = ProblemReport.galleryCategory(str8);
            this.lastCrash = LastCrash.clean(str9);
            this.notifications = ProblemReport.clean(str10, ProblemReport.MAX_NOTIFICATIONS);
        }
    }

    static String notificationsLine(boolean z, String str, Boolean bool, Boolean bool2, List<String[]> list) {
        int i;
        StringBuilder sbAppend = new StringBuilder("Notifications: ").append(z ? "on" : "off").append(", chat bubbles ");
        if (str == null) {
            str = "unknown";
        }
        StringBuilder sbAppend2 = sbAppend.append(str);
        if (bool != null) {
            sbAppend2.append(", draw over apps ").append(bool.booleanValue() ? "yes" : "no");
        }
        if (bool2 != null) {
            sbAppend2.append(", full-screen ").append(bool2.booleanValue() ? "yes" : "no");
        }
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            list = Collections.emptyList();
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (String[] strArr : list) {
            String strSubstring = strArr[0] == null ? "" : strArr[0];
            if (strSubstring.startsWith(CHANNEL_PREFIX)) {
                strSubstring = strSubstring.substring(CHANNEL_PREFIX.length());
            }
            String strReplaceFirst = CHANNEL_UUID.matcher(strSubstring).replaceFirst("");
            try {
                i = Integer.parseInt(strArr[1]);
            } catch (NumberFormatException e) {
                i = -1;
            }
            if (!CHANNEL_ID.matcher(strReplaceFirst).matches() || i < 0) {
                i4++;
            } else if (i >= 4) {
                i3++;
            } else {
                arrayList.add(strReplaceFirst + " " + i);
            }
        }
        Collections.sort(arrayList);
        sbAppend2.append(", ").append(i3).append(i3 == 1 ? " channel" : " channels").append(" can pop up");
        if (arrayList.isEmpty()) {
            sbAppend2.append(", none under high");
        } else {
            sbAppend2.append(", under high: ");
            int iMin = Math.min(arrayList.size(), MAX_LOWERED);
            while (i2 < iMin) {
                sbAppend2.append(i2 > 0 ? ", " : "").append((String) arrayList.get(i2));
                i2++;
            }
            if (arrayList.size() > iMin) {
                sbAppend2.append(", and ").append(arrayList.size() - iMin).append(" more");
            }
        }
        if (i4 > 0) {
            sbAppend2.append(", ").append(i4).append(" not listed");
        }
        return sbAppend2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x005f A[RETURN] */
    public static String galleryCategory(String str) {
        if (str == null) {
            return "NOT_USED";
        }
        switch (str) {
            case "PICKER_MISSING":
            case "RESULT_REVOKED":
            case "LAUNCH_FAILED":
            case "RESULT_INVALID":
            case "RESULT_TIMEOUT":
            case "CANCELED":
            case "RESULT_BUSY":
            case "COMPONENT_MISSING":
            case "SELECTED":
                return str;
            default:
                return "NOT_USED";
        }
    }

    static String versionsLine(Facts facts) {
        String str;
        if (facts.messengerCode > 0) {
            str = " (" + facts.messengerCode + ")";
        } else {
            str = "";
        }
        return "MessengerLM " + orUnknown(facts.hushVersion) + " on Messenger " + orUnknown(facts.messengerVersion) + str;
    }

    static String phoneLine(Facts facts) {
        String str = facts.manufacturer;
        String str2 = facts.model;
        if (!str.isEmpty() && !str2.toLowerCase(Locale.ROOT).startsWith(str.toLowerCase(Locale.ROOT))) {
            str2 = str + " " + str2;
        }
        if (str2.trim().isEmpty()) {
            str2 = "unknown phone";
        }
        return str2.trim() + ", Android " + orUnknown(facts.androidRelease) + " (SDK " + facts.sdk + ")";
    }

    static String controlsLine(List<String> list, int i) {
        if (list.isEmpty()) {
            return "Controls on: none";
        }
        int i2 = 0;
        int iMax = Math.max(0, Math.min(i, list.size()));
        StringBuilder sb = new StringBuilder("Controls on: ");
        while (true) {
            String str = "";
            if (i2 >= iMax) {
                break;
            }
            if (i2 > 0) {
                str = ", ";
            }
            sb.append(str).append(list.get(i2));
            i2++;
        }
        int size = list.size() - iMax;
        if (size > 0) {
            sb.append(iMax > 0 ? ", and " : "").append(size).append(" more");
        }
        return sb.toString();
    }

    static String body(Facts facts) {
        return body(facts, facts.controlsOn.size());
    }

    static String body(Facts facts, int i) {
        StringBuilder sbAppend = new StringBuilder().append("Versions: ").append(versionsLine(facts)).append('\n').append("Patched from: ").append(orUnknown(facts.patchedFrom)).append('\n').append("Bundle: ").append(orUnknown(facts.bundle)).append('\n').append("Phone: ").append(phoneLine(facts)).append('\n');
        if (facts.notifications.startsWith("Notifications: ")) {
            sbAppend.append(facts.notifications).append('\n');
        }
        if (facts.safeMode) {
            sbAppend.append("Safe mode: on\n");
        }
        if (facts.paused) {
            sbAppend.append("Pause all changes: on\n");
        }
        if (!"NOT_USED".equals(facts.galleryOutcome)) {
            sbAppend.append("Gallery result: ").append(facts.galleryOutcome).append('\n');
        }
        if (!facts.lastCrash.isEmpty()) {
            sbAppend.append("Last crash: ").append(facts.lastCrash).append('\n');
        }
        return sbAppend.append(controlsLine(facts.controlsOn, i)).append("\n\n").append(WHAT_HAPPENED).append("\n\n\n").append(WHAT_EXPECTED).append("\n\n").toString();
    }

    static String issueUrl(Facts facts) {
        for (int size = facts.controlsOn.size(); size >= 0; size--) {
            String strUrl = url(body(facts, size));
            if (strUrl.length() <= MAX_LENGTH) {
                return strUrl;
            }
        }
        return url("What happened:\n\n\nWhat I expected:\n\n");
    }

    private static String url(String str) {
        return "https://github.com/SysAdminDoc/HushMessenger/issues/new?title=&body=" + encode(str);
    }

    static String encode(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8").replace("+", "%20");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e);
        }
    }

    private static String orUnknown(String str) {
        return str.isEmpty() ? "unknown" : str;
    }

    static String clean(String str) {
        return clean(str, MAX_FACT);
    }

    static String clean(String str, int i) {
        if (str == null) {
            return "";
        }
        String strTrim = str.replaceAll("[\\p{Cc}\\p{Cf}]+", " ").replaceAll("\\s+", " ").trim();
        if (strTrim.length() <= i) {
            return strTrim;
        }
        int i2 = i - 1;
        if (Character.isHighSurrogate(strTrim.charAt(i2))) {
            i = i2;
        }
        return strTrim.substring(0, i);
    }
}
