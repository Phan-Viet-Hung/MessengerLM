package app.hushmessenger.extension;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class RefreshRate {
    static final String KEY = "refresh_rate";
    static final String RATE = "refresh_rate_hz";
    private static final Map<Window, Integer> asked = new WeakHashMap();

    private RefreshRate() {
    }

    public static void resumed(Activity activity) throws PackageManager.NameNotFoundException {
        if (activity == null) {
            return;
        }
        try {
            apply(activity.getWindow(), display(activity));
        } catch (LinkageError | RuntimeException e) {
            Settings.hookFailed(KEY, "Can't set the screen's refresh rate", e);
        }
    }

    static void apply(Window window, Display display) {
        Integer num;
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        synchronized (asked) {
            num = asked.get(window);
        }
        int modeId = 0;
        if (Settings.enabled(KEY) && display != null) {
            Display.Mode modeModeFor = modeFor(display.getMode(), display.getSupportedModes(), picked());
            if (modeModeFor != null) {
                modeId = modeModeFor.getModeId();
            }
        } else if (num == null) {
            return;
        }
        if (attributes.preferredDisplayModeId != modeId) {
            attributes.preferredDisplayModeId = modeId;
            window.setAttributes(attributes);
        }
        synchronized (asked) {
            try {
                if (modeId == 0) {
                    asked.remove(window);
                } else {
                    asked.put(window, Integer.valueOf(modeId));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static int picked() {
        if (Settings.preferences == null) {
            return 0;
        }
        return Math.max(0, Settings.preferences.getInt(RATE, 0));
    }

    static Display.Mode modeFor(Display.Mode mode, Display.Mode[] modeArr, int i) {
        Display.Mode mode2 = null;
        for (Display.Mode mode3 : sameSize(mode, modeArr)) {
            if (mode2 != null) {
                float refreshRate = mode3.getRefreshRate();
                float refreshRate2 = mode2.getRefreshRate();
                if (i > 0) {
                    float f = i;
                    float fAbs = Math.abs(refreshRate - f);
                    float fAbs2 = Math.abs(refreshRate2 - f);
                    if (fAbs < fAbs2 - 0.5f || (Math.abs(fAbs - fAbs2) <= 0.5f && refreshRate > refreshRate2)) {
                    }
                } else if (refreshRate > refreshRate2) {
                }
            }
            mode2 = mode3;
        }
        return mode2;
    }

    static List<Integer> rates(Display display) {
        if (display == null) {
            return Collections.emptyList();
        }
        TreeSet treeSet = new TreeSet();
        Iterator<Display.Mode> it = sameSize(display.getMode(), display.getSupportedModes()).iterator();
        while (it.hasNext()) {
            treeSet.add(Integer.valueOf(Math.round(it.next().getRefreshRate())));
        }
        return new ArrayList(treeSet);
    }

    private static List<Display.Mode> sameSize(Display.Mode mode, Display.Mode[] modeArr) {
        ArrayList arrayList = new ArrayList();
        if (modeArr == null) {
            return arrayList;
        }
        for (Display.Mode mode2 : modeArr) {
            if (mode2 != null && (mode == null || (mode2.getPhysicalWidth() == mode.getPhysicalWidth() && mode2.getPhysicalHeight() == mode.getPhysicalHeight()))) {
                arrayList.add(mode2);
            }
        }
        return arrayList;
    }

    static Display display(Activity activity) {
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                Display display = activity.getDisplay();
                if (display != null) {
                    return display;
                }
            } catch (UnsupportedOperationException e) {
            }
        }
        return activity.getWindowManager().getDefaultDisplay();
    }
}
