package app.hushmessenger.extension;

import android.content.SharedPreferences;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class ChoiceCodec {
    static final String HEADER = "hushmessenger:choices:v2";
    static final String LEGACY_HEADER = "hushmessenger:choices";
    static final int MAX_BYTES = 131072;
    private static final int MAX_KEY_CHARS = 256;
    static final String V1_HEADER = "hushmessenger:choices:v1";
    static final String MENU_ROW = "menu_row";
    static final List<Value> VALUES = Collections.unmodifiableList(Arrays.asList(text("auto_reply_rules", "auto_reply"), bool("auto_reply_groups", "auto_reply"), text("chat_menu_items_hidden", "chat_menu_items"), text("profile_menu_items_hidden", "profile_menu_items"), text("menu_rows_hidden", MENU_ROW), bool("menu_log_out", MENU_ROW), bool("hide_drawer_icon", MENU_ROW), text("invisible_buttons_hidden", "invisible_buttons"), text("invisible_buttons_levels", "invisible_buttons"), text("hidden_words_text", "hidden_words"), text("home_header_text", "home_header"), number("message_log_keep_days", "message_log"), number("quiet_mode_from", "quiet_mode"), number("quiet_mode_to", "quiet_mode"), text("call_recording_keep", "call_recording"), text("call_recording_scope", "call_recording"), text("call_recording_format", "call_recording"), text("call_recording_tracks", "call_recording"), bool("call_recording_notify", "call_recording"), bools("call_recording_chat_", "call_recording"), text("call_captions_heard_language", "call_captions"), text("call_captions_shown_language", "call_captions"), text("material_you_theme", "material_you"), text("material_you_style", "material_you"), bool("material_you_black", "material_you"), bool("material_you_light", "material_you"), bool("material_you_light_grays", "material_you"), number("custom_font_scale", "custom_font"), number("custom_font_shift", "custom_font"), texts("message_actions_order_", "message_actions"), texts("message_actions_hidden_", "message_actions"), texts("hidden_chat_keys_", "hidden_chats"), texts("local_pins_", "pinned_chats"), bools("quiet_call_chat_", "quiet_calls")));

    static final class Value {
        final String key;
        final String owner;
        final boolean prefix;
        final char type;

        private Value(String str, boolean z, char c, String str2) {
            this.key = str;
            this.prefix = z;
            this.type = c;
            this.owner = str2;
        }

        boolean matches(String str) {
            if (this.prefix) {
                return str.length() > this.key.length() && str.startsWith(this.key);
            }
            return str.equals(this.key);
        }

        boolean availableIn(Set<String> set) {
            return set.contains(this.owner);
        }
    }

    private static Value text(String str, String str2) {
        return new Value(str, false, 's', str2);
    }

    private static Value number(String str, String str2) {
        return new Value(str, false, 'i', str2);
    }

    private static Value bool(String str, String str2) {
        return new Value(str, false, 'b', str2);
    }

    private static Value texts(String str, String str2) {
        return new Value(str, true, 's', str2);
    }

    private static Value bools(String str, String str2) {
        return new Value(str, true, 'b', str2);
    }

    static Value value(String str) {
        if (str == null) {
            return null;
        }
        for (Value value : VALUES) {
            if (value.matches(str)) {
                return value;
            }
        }
        return null;
    }

    static String encode(SharedPreferences sharedPreferences, Set<String> set) {
        String strShown;
        StringBuilder sbAppend = new StringBuilder(HEADER).append('\n');
        sbAppend.append("paused=").append(sharedPreferences.getBoolean("paused", false)).append('\n');
        for (String[] strArr : SettingsActivity.CONTROLS) {
            String str = strArr[0];
            if (set.contains(str)) {
                sbAppend.append(str).append('=').append(sharedPreferences.getBoolean(str, false)).append('\n');
            }
        }
        for (Map.Entry<String, String> entry : Settings.SUB_SWITCHES.entrySet()) {
            if (set.contains(entry.getValue())) {
                sbAppend.append(entry.getKey()).append('=').append(sharedPreferences.getBoolean(entry.getKey(), false)).append('\n');
            }
        }
        TreeMap treeMap = new TreeMap();
        for (Map.Entry<String, ?> entry2 : sharedPreferences.getAll().entrySet()) {
            String key = entry2.getKey();
            Value value = value(key);
            if (value != null && value.availableIn(set) && key.length() <= MAX_KEY_CHARS && (strShown = shown(value, entry2.getValue())) != null) {
                treeMap.put(key, value.type + ":" + escape(key, true) + "=" + strShown);
            }
        }
        Iterator it = treeMap.values().iterator();
        while (it.hasNext()) {
            sbAppend.append((String) it.next()).append('\n');
        }
        return sbAppend.toString();
    }

    private static String shown(Value value, Object obj) {
        switch (value.type) {
            case 'i':
                if (obj instanceof Integer) {
                    return obj.toString();
                }
                return null;
            case 's':
                if (obj instanceof String) {
                    return escape((String) obj, false);
                }
                return null;
            default:
                if (obj instanceof Boolean) {
                    return obj.toString();
                }
                return null;
        }
    }

    static boolean tooLarge(String str) {
        if (str != null) {
            return str.length() > MAX_BYTES || str.getBytes(StandardCharsets.UTF_8).length > MAX_BYTES;
        }
        return false;
    }

    static String biggest(String str) {
        HashMap map = new HashMap();
        String str2 = null;
        for (String str3 : str.split("\n")) {
            int iIndexOf = str3.indexOf(58);
            int iIndexOf2 = str3.indexOf(61);
            if (iIndexOf == 1 && iIndexOf2 >= 2) {
                try {
                    Value value = value(unescape(str3.substring(2, iIndexOf2)));
                    if (value != null) {
                        int iIntValue = ((Integer) map.merge(value.owner, Integer.valueOf(str3.length()), new ChatJump$$ExternalSyntheticLambda4())).intValue();
                        if (str2 == null || iIntValue > ((Integer) map.get(str2)).intValue()) {
                            str2 = value.owner;
                        }
                    }
                } catch (IllegalArgumentException e) {
                }
            }
        }
        return str2;
    }

    static Map<String, Object> parse(String str) {
        String strSubstring;
        Object objBool;
        if (str == null || tooLarge(str)) {
            throw new IllegalArgumentException("Backup exceeds 128 KiB or is missing");
        }
        String[] strArrSplit = str.split("\r?\n", -1);
        boolean zEquals = HEADER.equals(strArrSplit[0]);
        if (!zEquals && !V1_HEADER.equals(strArrSplit[0]) && !LEGACY_HEADER.equals(strArrSplit[0])) {
            throw new IllegalArgumentException("Unsupported backup header");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 1; i < strArrSplit.length; i++) {
            String str2 = strArrSplit[i];
            if (i != strArrSplit.length - 1 || !str2.isEmpty()) {
                int iIndexOf = str2.indexOf(61);
                if (iIndexOf < 1) {
                    throw new IllegalArgumentException("Invalid backup line");
                }
                String strSubstring2 = str2.substring(iIndexOf + 1);
                if (zEquals && iIndexOf > 2 && str2.charAt(1) == ':' && "sib".indexOf(str2.charAt(0)) >= 0) {
                    strSubstring = unescape(str2.substring(2, iIndexOf));
                    if (strSubstring.isEmpty() || strSubstring.length() > MAX_KEY_CHARS || strSubstring.charAt(0) < 'a' || strSubstring.charAt(0) > 'z') {
                        throw new IllegalArgumentException("Invalid backup key");
                    }
                    switch (str2.charAt(0)) {
                        case 'i':
                            if (!strSubstring2.matches("-?[0-9]{1,10}")) {
                                throw new IllegalArgumentException("Invalid number");
                            }
                            objBool = Integer.valueOf(Integer.parseInt(strSubstring2));
                            break;
                            break;
                        case 's':
                            objBool = unescape(strSubstring2);
                            break;
                        default:
                            objBool = bool(strSubstring2);
                            break;
                    }
                } else {
                    strSubstring = str2.substring(0, iIndexOf);
                    if (!strSubstring.matches("[a-z][a-z0-9_]{0,63}")) {
                        throw new IllegalArgumentException("Invalid backup line");
                    }
                    objBool = bool(strSubstring2);
                }
                if (linkedHashMap.containsKey(strSubstring)) {
                    throw new IllegalArgumentException("Duplicate choice");
                }
                linkedHashMap.put(strSubstring, objBool);
            }
        }
        return linkedHashMap;
    }

    private static Boolean bool(String str) {
        if ("true".equals(str)) {
            return Boolean.TRUE;
        }
        if ("false".equals(str)) {
            return Boolean.FALSE;
        }
        throw new IllegalArgumentException("Invalid switch");
    }

    static Object clean(Value value, Object obj) {
        switch (value.type) {
            case 'b':
                if (obj instanceof Boolean) {
                    return obj;
                }
                return null;
            case 'i':
                if (!(obj instanceof Integer)) {
                    return null;
                }
                int iIntValue = ((Integer) obj).intValue();
                if ("message_log_keep_days".equals(value.key)) {
                    return Integer.valueOf(MessageLog.keepDays(iIntValue));
                }
                if ("quiet_mode_from".equals(value.key) || "quiet_mode_to".equals(value.key)) {
                    if (iIntValue < 0 || iIntValue >= 1440) {
                        return null;
                    }
                    return Integer.valueOf(iIntValue);
                }
                return Integer.valueOf(iIntValue);
            default:
                if (!(obj instanceof String)) {
                    return null;
                }
                String str = (String) obj;
                if ("auto_reply_rules".equals(value.key)) {
                    return AutoReply.clean(str);
                }
                if ("home_header_text".equals(value.key)) {
                    return HomeHeader.clean(str);
                }
                if ("hidden_words_text".equals(value.key)) {
                    return cut(str, 200);
                }
                if ("material_you_style".equals(value.key)) {
                    if (Arrays.asList(TonePalette.STYLES).contains(str)) {
                        return str;
                    }
                    return null;
                }
                if ("material_you_theme".equals(value.key)) {
                    try {
                        return ThemeFile.parse(str).encode();
                    } catch (IllegalArgumentException e) {
                        return null;
                    }
                }
                return str;
        }
    }

    private static String cut(String str, int i) {
        if (str.length() <= i) {
            return str;
        }
        int i2 = i - 1;
        if (Character.isHighSurrogate(str.charAt(i2))) {
            i = i2;
        }
        return str.substring(0, i);
    }

    private static String escape(String str, boolean z) {
        String str2;
        StringBuilder sbAppend = null;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '%') {
                str2 = "%25";
            } else if (cCharAt == '\n') {
                str2 = "%0A";
            } else if (cCharAt == '\r') {
                str2 = "%0D";
            } else {
                str2 = (z && cCharAt == '=') ? "%3D" : null;
            }
            if (str2 != null && sbAppend == null) {
                sbAppend = new StringBuilder(str.length() + 8).append((CharSequence) str, 0, i);
            }
            if (sbAppend != null) {
                if (str2 != null) {
                    sbAppend.append(str2);
                } else {
                    sbAppend.append(cCharAt);
                }
            }
        }
        return sbAppend == null ? str : sbAppend.toString();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static String unescape(String str) {
        if (str.indexOf(37) < 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '%') {
                sb.append(cCharAt);
            } else {
                int i2 = i + 2;
                if (i2 >= str.length()) {
                    throw new IllegalArgumentException("Cut-off escape");
                }
                String strSubstring = str.substring(i + 1, i + 3);
                switch (strSubstring.hashCode()) {
                    case 1553:
                        if (!strSubstring.equals("0A")) {
                            throw new IllegalArgumentException("Unknown escape");
                        }
                        sb.append('\n');
                        i = i2;
                        break;
                        break;
                    case 1556:
                        if (!strSubstring.equals("0D")) {
                            throw new IllegalArgumentException("Unknown escape");
                        }
                        sb.append('\r');
                        i = i2;
                        break;
                        break;
                    case 1603:
                        if (!strSubstring.equals("25")) {
                            throw new IllegalArgumentException("Unknown escape");
                        }
                        sb.append('%');
                        i = i2;
                        break;
                        break;
                    case 1649:
                        if (!strSubstring.equals("3D")) {
                            throw new IllegalArgumentException("Unknown escape");
                        }
                        sb.append('=');
                        i = i2;
                        break;
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown escape");
                }
            }
            i++;
        }
        return sb.toString();
    }

    static final class TooLarge extends IOException {
        TooLarge() {
            super("Backup exceeds 128 KiB");
        }
    }

    static String read(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            throw new IOException("No readable document");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                if (byteArrayOutputStream.size() + i > MAX_BYTES) {
                    throw new TooLarge();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
        }
    }

    private ChoiceCodec() {
    }
}
