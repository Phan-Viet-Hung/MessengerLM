package app.hushmessenger.extension;

import android.content.SharedPreferences;
import java.util.Locale;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.IntStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class ThemeFile {
    private static final Pattern HEX = Pattern.compile("#?([0-9a-fA-F]{3}|[0-9a-fA-F]{6})");
    static final String KEY = "material_you_theme";
    static final int MAX_NAME = 40;
    static final int MAX_TEXT = 4096;
    static final int MESSENGER_BLUE = -16226561;
    static final int VERSION = 1;
    static final String VERSION_KEY = "hushmessenger_theme";
    final Integer accent;
    final String name;
    final Integer neutral;
    final Boolean pureBlack;

    ThemeFile(String str, Integer num, Integer num2, Boolean bool) {
        this.name = str;
        this.accent = num;
        this.neutral = num2;
        this.pureBlack = bool;
    }

    static ThemeFile parse(String str) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("empty");
        }
        if (str.length() > MAX_TEXT) {
            throw new IllegalArgumentException("longer than 4096");
        }
        int iIndexOf = str.indexOf(123);
        int iLastIndexOf = str.lastIndexOf(125);
        if (iIndexOf < 0 || iLastIndexOf < iIndexOf) {
            throw new IllegalArgumentException("no JSON object");
        }
        try {
            JSONObject jSONObject = new JSONObject(str.substring(iIndexOf, iLastIndexOf + 1));
            Object objOpt = jSONObject.opt(VERSION_KEY);
            if (objOpt != null && objOpt != JSONObject.NULL && (!(objOpt instanceof Number) || ((Number) objOpt).doubleValue() != 1.0d)) {
                throw new IllegalArgumentException("version " + String.valueOf(objOpt));
            }
            Integer numColor = color(jSONObject, "accent");
            Integer numColor2 = color(jSONObject, "neutral");
            if (numColor == null && numColor2 == null) {
                throw new IllegalArgumentException("no accent or neutral");
            }
            Object objOpt2 = jSONObject.opt("pure_black");
            if (objOpt2 != null && objOpt2 != JSONObject.NULL && !(objOpt2 instanceof Boolean)) {
                throw new IllegalArgumentException("pure_black is " + String.valueOf(objOpt2));
            }
            Object objOpt3 = jSONObject.opt("name");
            return new ThemeFile(objOpt3 instanceof String ? clean((String) objOpt3) : "", numColor, numColor2, objOpt2 instanceof Boolean ? (Boolean) objOpt2 : null);
        } catch (JSONException e) {
            throw new IllegalArgumentException("not JSON", e);
        }
    }

    static ThemeFile saved() {
        SharedPreferences sharedPreferences = Settings.preferences;
        String string = sharedPreferences == null ? null : sharedPreferences.getString(KEY, null);
        if (string == null) {
            return null;
        }
        try {
            return parse(string);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    TonePalette palette() {
        int iIntValue = this.accent != null ? this.accent.intValue() : MESSENGER_BLUE;
        return this.neutral != null ? TonePalette.fromSeeds(iIntValue, this.neutral.intValue()) : TonePalette.fromAccent(iIntValue);
    }

    ThemeFile withPureBlack(Boolean bool) {
        return new ThemeFile(this.name, this.accent, this.neutral, bool);
    }

    String encode() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(VERSION_KEY, 1);
            if (!this.name.isEmpty()) {
                jSONObject.put("name", this.name);
            }
            if (this.accent != null) {
                jSONObject.put("accent", hex(this.accent.intValue()));
            }
            if (this.neutral != null) {
                jSONObject.put("neutral", hex(this.neutral.intValue()));
            }
            if (this.pureBlack != null) {
                jSONObject.put("pure_black", this.pureBlack.booleanValue());
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    static String hex(int i) {
        return String.format(Locale.ROOT, "#%06X", Integer.valueOf(i & 16777215));
    }

    private static Integer color(JSONObject jSONObject, String str) {
        Object objOpt = jSONObject.opt(str);
        if (objOpt == null || objOpt == JSONObject.NULL) {
            return null;
        }
        if (objOpt instanceof String) {
            String str2 = (String) objOpt;
            if (!str2.trim().isEmpty()) {
                return code(str2);
            }
        }
        throw new IllegalArgumentException(str + " is " + String.valueOf(objOpt));
    }

    static Integer code(String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        Matcher matcher = HEX.matcher(str.trim());
        if (!matcher.matches()) {
            throw new IllegalArgumentException("not a color code: " + str);
        }
        String strGroup = matcher.group(1);
        if (strGroup.length() == 3) {
            StringBuilder sb = new StringBuilder(6);
            char[] charArray = strGroup.toCharArray();
            for (char c : charArray) {
                sb.append(c).append(c);
            }
            strGroup = sb.toString();
        }
        return Integer.valueOf(Integer.parseInt(strGroup, 16) | (-16777216));
    }

    private static String clean(String str) {
        final StringBuilder sb = new StringBuilder();
        IntStream intStreamFilter = str.codePoints().filter(new IntPredicate() { // from class: app.hushmessenger.extension.ThemeFile$$ExternalSyntheticLambda0
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                return ThemeFile.lambda$0(i);
            }
        });
        sb.getClass();
        intStreamFilter.forEach(new IntConsumer() { // from class: app.hushmessenger.extension.ThemeFile$$ExternalSyntheticLambda1
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                sb.appendCodePoint(i);
            }
        });
        String strTrim = sb.toString().trim();
        if (strTrim.codePointCount(0, strTrim.length()) > MAX_NAME) {
            return strTrim.substring(0, strTrim.offsetByCodePoints(0, MAX_NAME)).trim();
        }
        return strTrim;
    }

    static /* synthetic */ boolean lambda$0(int i) {
        return !hidden(i);
    }

    private static boolean hidden(int i) {
        int type = Character.getType(i);
        if (Character.isISOControl(i) || type == 13 || type == 14) {
            return true;
        }
        if (i < 8234 || i > 8238) {
            return i >= 8294 && i <= 8297;
        }
        return true;
    }
}
