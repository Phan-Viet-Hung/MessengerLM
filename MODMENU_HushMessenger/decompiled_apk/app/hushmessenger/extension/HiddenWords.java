package app.hushmessenger.extension;

import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class HiddenWords {
    static final String KEY = "hidden_words";
    private static final Map<String, Boolean> MARKED = Collections.synchronizedMap(new LinkedHashMap<String, Boolean>(64, 0.75f, false) { // from class: app.hushmessenger.extension.HiddenWords.1
        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<String, Boolean> entry) {
            return size() > HiddenWords.MAX_MARKED;
        }
    });
    static final String MASK = "[hidden]";
    static final int MAX_LENGTH = 200;
    private static final int MAX_MARKED = 256;
    static final String WORDS = "hidden_words_text";
    private static volatile Parsed parsed;

    private static final class Parsed {
        final String saved;
        final List<Pattern> terms;

        Parsed(String str, List<Pattern> list) {
            this.saved = str;
            this.terms = list;
        }
    }

    private HiddenWords() {
    }

    static List<Pattern> terms() {
        SharedPreferences sharedPreferences = Settings.preferences;
        String string = sharedPreferences == null ? "" : sharedPreferences.getString(WORDS, "");
        String str = string != null ? string : "";
        Parsed parsed2 = parsed;
        if (parsed2 != null && parsed2.saved.equals(str)) {
            return parsed2.terms;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.split(",")) {
            String strTrim = str2.trim();
            if (!strTrim.isEmpty()) {
                arrayList.add(Pattern.compile("(?<![\\p{L}\\p{N}])" + Pattern.quote(strTrim) + "(?![\\p{L}\\p{N}])", 66));
            }
        }
        List<Pattern> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        parsed = new Parsed(str, listUnmodifiableList);
        return listUnmodifiableList;
    }

    static boolean wanted() {
        return Settings.wouldUse(KEY) && !terms().isEmpty();
    }

    static boolean hits(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        Iterator<Pattern> it = terms().iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    static String mask(String str) throws PackageManager.NameNotFoundException {
        if (str != null) {
            try {
                if (!str.isEmpty() && wanted() && hits(str)) {
                    Settings.enabled(KEY);
                    return MASK;
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't hide a message's words", th);
                return str;
            }
        }
        return str;
    }

    static void received(String str, String str2) {
        if (str2 != null) {
            try {
                if (!str2.isEmpty() && wanted() && hits(str)) {
                    Settings.enabled(KEY);
                    MARKED.put(str2, Boolean.TRUE);
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't hide an incoming message", th);
            }
        }
    }

    static boolean marked(String str) {
        return (str == null || str.isEmpty() || !MARKED.containsKey(str)) ? false : true;
    }

    static void resetForTests() {
        parsed = null;
        MARKED.clear();
    }
}
