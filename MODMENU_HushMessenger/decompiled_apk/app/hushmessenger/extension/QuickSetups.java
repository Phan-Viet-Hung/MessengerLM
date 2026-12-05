package app.hushmessenger.extension;

import android.content.SharedPreferences;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class QuickSetups {
    static final List<String> QUIET = Collections.unmodifiableList(Arrays.asList("people", "growth", "inbox_promotions", "chat_promotions", "ad_context_banner", "suggested_replies", "business_suggestions", "event_prompts", "reels_badge"));
    static final List<String> PRIVACY = Collections.unmodifiableList(Arrays.asList("analytics_uploads", "attribution_uploads", "ad_events", "dwell_tracking", "mqtt_telemetry"));
    static final List<String> IPHONE = Collections.unmodifiableList(Arrays.asList("home_header", "inbox_search_bar", "menu_blur"));
    static final List<String> CHOICES = Collections.unmodifiableList(Arrays.asList("quiet", "privacy", "iphone", "defaults"));

    private QuickSetups() {
    }

    static Map<String, Boolean> values(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if ("quiet".equals(str)) {
            Iterator<String> it = QUIET.iterator();
            while (it.hasNext()) {
                linkedHashMap.put(it.next(), true);
            }
        } else if ("privacy".equals(str)) {
            Iterator<String> it2 = PRIVACY.iterator();
            while (it2.hasNext()) {
                linkedHashMap.put(it2.next(), true);
            }
        } else if ("iphone".equals(str)) {
            Iterator<String> it3 = IPHONE.iterator();
            while (it3.hasNext()) {
                linkedHashMap.put(it3.next(), true);
            }
        } else {
            if (!"defaults".equals(str)) {
                throw new IllegalArgumentException("Unknown quick setup: " + str);
            }
            for (String[] strArr : SettingsActivity.CONTROLS) {
                linkedHashMap.put(strArr[0], false);
            }
        }
        return linkedHashMap;
    }

    static boolean anySettable(Map<String, Boolean> map, Predicate<String> predicate) {
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (predicate.test(it.next())) {
                return true;
            }
        }
        return false;
    }

    static Map<String, Boolean> changes(Map<String, Boolean> map, SharedPreferences sharedPreferences, Predicate<String> predicate) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Boolean> entry : map.entrySet()) {
            String key = entry.getKey();
            if (predicate.test(key) && sharedPreferences.getBoolean(key, false) != entry.getValue().booleanValue()) {
                linkedHashMap.put(key, entry.getValue());
            }
        }
        return linkedHashMap;
    }
}
