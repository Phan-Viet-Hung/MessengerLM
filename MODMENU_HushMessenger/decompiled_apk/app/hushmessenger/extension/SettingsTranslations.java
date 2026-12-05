package app.hushmessenger.extension;

import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class SettingsTranslations {
    static final Map<String, Map<String, String>> LOCALES = new HashMap();

    private SettingsTranslations() {
    }

    static {
        add("zh-TW", SettingsTextZhTw.TEXT);
        add("zh-Hant", SettingsTextZhTw.TEXT);
        add("vi", SettingsTextVi.TEXT);
        add("th", SettingsTextTh.TEXT);
        add("tr", SettingsTextTr.TEXT);
        add("es", SettingsTextEs.TEXT);
    }

    static void add(String str, String[][] strArr) {
        HashMap map = new HashMap();
        for (String[] strArr2 : strArr) {
            if (map.put(strArr2[0], strArr2[1]) != null) {
                throw new IllegalStateException(str + " translates " + strArr2[0] + " twice");
            }
        }
        LOCALES.put(str, Collections.unmodifiableMap(map));
    }

    static Map<String, String> forLocale(Locale locale) {
        String language = locale.getLanguage();
        String script = locale.getScript();
        String country = locale.getCountry();
        if (script.isEmpty() && language.equals("zh") && (country.equals("TW") || country.equals("HK") || country.equals("MO"))) {
            script = "Hant";
        }
        Map<String, String> map = LOCALES.get(locale.toLanguageTag());
        if (map == null && !script.isEmpty()) {
            map = LOCALES.get(language + "-" + script);
        }
        if (map == null) {
            map = LOCALES.get(language);
        }
        return map != null ? map : Collections.emptyMap();
    }
}
