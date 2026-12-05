package app.hushmessenger.extension;

import android.content.SharedPreferences;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class RestartWaiting {
    private static SharedPreferences source;
    private static final Map<String, Object> started = new HashMap();

    private RestartWaiting() {
    }

    static synchronized void baseline(SharedPreferences sharedPreferences, Map<String, Object> map) {
        if (sharedPreferences != source) {
            started.clear();
            source = sharedPreferences;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            started.putIfAbsent(entry.getKey(), entry.getValue());
        }
    }

    static synchronized int count(SharedPreferences sharedPreferences, Collection<String> collection, Map<String, Object> map) {
        Iterator<String> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Settings.heldUntilRestart(it.next()) != null) {
                i++;
            }
        }
        if (sharedPreferences != source) {
            return i;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (started.containsKey(entry.getKey()) && !Objects.equals(started.get(entry.getKey()), entry.getValue())) {
                i++;
            }
        }
        return i;
    }
}
