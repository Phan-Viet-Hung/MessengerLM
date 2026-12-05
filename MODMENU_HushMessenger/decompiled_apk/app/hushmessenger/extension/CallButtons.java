package app.hushmessenger.extension;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class CallButtons {
    static final String KEY = "hide_call_buttons";

    private CallButtons() {
    }

    static void blank(List<Object> list) {
        if (list != null) {
            try {
                if (!Settings.enabled(KEY)) {
                    return;
                }
                for (int i = 0; i < list.size(); i++) {
                    Object obj = list.get(i);
                    if (obj != null && MarkReadButton.isCall(obj)) {
                        list.set(i, null);
                    }
                }
            } catch (Throwable th) {
                Settings.hookFailed(KEY, "Can't hide the call buttons", th);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    public static List<Object> without(List<Object> list) {
        String size = KEY;
        if (list != null) {
            try {
                if (Settings.enabled(KEY)) {
                    ArrayList arrayList = new ArrayList(list.size());
                    for (Object obj : list) {
                        if (!MarkReadButton.isCall(obj)) {
                            arrayList.add(obj);
                        }
                    }
                    int size2 = arrayList.size();
                    size = list.size();
                    return size2 == size ? list : arrayList;
                }
            } catch (Throwable th) {
                Settings.hookFailed(size, "Can't hide the call buttons", th);
                return list;
            }
        }
        return list;
    }
}
