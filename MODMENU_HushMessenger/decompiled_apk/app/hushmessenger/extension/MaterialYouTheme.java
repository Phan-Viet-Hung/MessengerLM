package app.hushmessenger.extension;

import android.R;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class MaterialYouTheme {
    static final String BLACK_KEY = "material_you_black";
    public static volatile int DARK_080809 = 0;
    public static volatile int DARK_1C1C1D = 0;
    public static volatile int DARK_252728 = 0;
    public static volatile int DARK_323339 = 0;
    public static volatile int DARK_333334 = 0;
    static final String KEY = "material_you";
    static final String LIGHT_GRAYS_KEY = "material_you_light_grays";
    static final String LIGHT_KEY = "material_you_light";
    static final String STYLE_KEY = "material_you_style";
    private static volatile boolean answered;
    private static volatile boolean bound;
    private static final AtomicBoolean DARK = new AtomicBoolean(true);
    static final String SURFACES = "080809 1C1C1D 252728 333334 323339";
    private static final int[] SURFACE_VALUES = parseSurfaces(SURFACES);
    private static final Object PUBLISHING = new Object();
    private static final SharedPreferences.OnSharedPreferenceChangeListener CHOICES = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: app.hushmessenger.extension.MaterialYouTheme$$ExternalSyntheticLambda0
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            MaterialYouTheme.lambda$0(sharedPreferences, str);
        }
    };
    private static volatile TonePalette palette = TonePalette.fallback();

    private MaterialYouTheme() {
    }

    static {
        publish();
    }

    public static boolean darkModeAnswer(boolean z) {
        boolean z2 = answered;
        answered = true;
        boolean andSet = DARK.getAndSet(z) ^ z;
        if (andSet) {
            publish();
        }
        if ((!z2 || andSet) && Build.VERSION.SDK_INT >= 33) {
            StudioTabs.hostThemeChanged();
        }
        return z;
    }

    static boolean hasDarkModeAnswer() {
        return answered;
    }

    public static boolean isDarkMode() {
        return DARK.get();
    }

    static void forgetDarkModeAnswer() {
        answered = false;
        DARK.set(true);
    }

    static boolean chatIsLight() {
        if (answered) {
            return !DARK.get();
        }
        return Settings.preferences.getBoolean("light", false);
    }

    static int chatDialogTheme() {
        return chatIsLight() ? R.style.Theme.Material.Light.Dialog.Alert : R.style.Theme.Material.Dialog.Alert;
    }

    static /* synthetic */ void lambda$0(SharedPreferences sharedPreferences, String str) {
        if (str == null || "material_you_theme".equals(str) || STYLE_KEY.equals(str)) {
            reload(Settings.appContext);
        } else if (KEY.equals(str) || BLACK_KEY.equals(str) || "paused".equals(str) || "safe_mode".equals(str)) {
            publish();
        }
    }

    public static int mig(int i) {
        return (Settings.enabled(KEY) && (i >>> 24) == 255 && isDarkMode()) ? dark(i) : i;
    }

    public static int migLight(int i) {
        return (Settings.enabled(KEY) && (i >>> 24) == 255) ? light(i) : i;
    }

    public static int fds(int i) {
        if (Settings.enabled(KEY) && (i >>> 24) == 255) {
            return isDarkMode() ? dark(i) : light(i);
        }
        return i;
    }

    public static int parseColor(String str) {
        return !Settings.enabled(KEY) ? Color.parseColor(str) : darkSurface(Color.parseColor(str));
    }

    public static int getColor(Context context, int i) {
        return !Settings.enabled(KEY) ? context.getColor(i) : darkSurface(context.getColor(i));
    }

    public static int getColorRes(Resources resources, int i) {
        return !Settings.enabled(KEY) ? resources.getColor(i) : darkSurface(resources.getColor(i));
    }

    public static int getColorResTheme(Resources resources, int i, Resources.Theme theme) {
        return !Settings.enabled(KEY) ? resources.getColor(i, theme) : darkSurface(resources.getColor(i, theme));
    }

    private static int darkSurface(int i) {
        if (!isSurface(i) || !isDarkMode()) {
            return i;
        }
        if (isBlackTarget(i) && blackOn()) {
            return -16777216;
        }
        return palette().sameLightness(1, i);
    }

    private static int dark(int i) {
        if (isBlackTarget(i) && blackOn()) {
            return -16777216;
        }
        return recolour(palette(), i);
    }

    private static boolean blackOn() {
        SharedPreferences sharedPreferences = Settings.preferences;
        return sharedPreferences != null && sharedPreferences.getBoolean(BLACK_KEY, false);
    }

    private static boolean switchOn(String str) {
        SharedPreferences sharedPreferences = Settings.preferences;
        return sharedPreferences != null && sharedPreferences.getBoolean(str, false);
    }

    static int light(int i) {
        if (isMessengerBlue(i)) {
            return switchOn(LIGHT_KEY) ? palette().sameLightness(0, i) : i;
        }
        return (isNeutral(i) && switchOn(LIGHT_GRAYS_KEY)) ? palette().sameLightness(1, i) : i;
    }

    static String style() {
        SharedPreferences sharedPreferences = Settings.preferences;
        String string = sharedPreferences != null ? sharedPreferences.getString(STYLE_KEY, null) : null;
        return string == null ? TonePalette.STYLES[0] : string;
    }

    static boolean isBlackTarget(int i) {
        return (i >>> 24) == 255 && isNeutral(i) && Math.max((i >> 16) & 255, Math.max((i >> 8) & 255, i & 255)) <= 15;
    }

    static boolean isNeutral(int i) {
        int i2 = (i >> 16) & 255;
        int i3 = (i >> 8) & 255;
        int i4 = i & 255;
        return Math.max(i2, Math.max(i3, i4)) - Math.min(i2, Math.min(i3, i4)) <= 10;
    }

    static boolean isMessengerBlue(int i) {
        int i2;
        int i3 = (i >> 16) & 255;
        int i4 = (i >> 8) & 255;
        int i5 = i & 255;
        int iMin = i5 - Math.min(i3, i4);
        return i5 >= i3 && i5 >= i4 && i5 >= 77 && iMin * 4 >= i5 && (i2 = (i3 - i4) * 60) >= iMin * (-40) && i2 <= iMin * (-15);
    }

    static int recolour(TonePalette tonePalette, int i) {
        if (isNeutral(i)) {
            return tonePalette.sameLightness(1, i);
        }
        return isMessengerBlue(i) ? tonePalette.sameLightness(0, i) : i;
    }

    static boolean isSurface(int i) {
        return Arrays.binarySearch(SURFACE_VALUES, i) >= 0;
    }

    static TonePalette palette() {
        if (!bound) {
            bind();
        }
        return palette;
    }

    public static void bind() {
        if (bound) {
            publish();
            return;
        }
        synchronized (MaterialYouTheme.class) {
            if (bound) {
                publish();
                return;
            }
            try {
                final Context context = Settings.appContext;
                if (context == null) {
                    return;
                }
                reload(context);
                context.registerComponentCallbacks(new ComponentCallbacks() { // from class: app.hushmessenger.extension.MaterialYouTheme.1
                    @Override // android.content.ComponentCallbacks
                    public void onConfigurationChanged(Configuration configuration) {
                        MaterialYouTheme.reload(context);
                    }

                    @Override // android.content.ComponentCallbacks
                    public void onLowMemory() {
                    }
                });
                Settings.preferences.registerOnSharedPreferenceChangeListener(CHOICES);
                bound = true;
            } catch (RuntimeException e) {
            }
        }
    }

    static void reload(Context context) {
        TonePalette tonePaletteOf;
        ThemeFile themeFileSaved = ThemeFile.saved();
        if (themeFileSaved != null) {
            tonePaletteOf = themeFileSaved.palette();
        } else {
            tonePaletteOf = context != null ? TonePalette.of(context) : TonePalette.fallback();
        }
        palette = tonePaletteOf.styled(style());
        publish();
    }

    static void use(TonePalette tonePalette) {
        palette = tonePalette;
        publish();
    }

    private static void publish() {
        synchronized (PUBLISHING) {
            TonePalette tonePalette = (isDarkMode() && Settings.wouldUse(KEY)) ? palette : null;
            DARK_080809 = (tonePalette == null || !blackOn()) ? surface(tonePalette, 526345) : -16777216;
            DARK_1C1C1D = surface(tonePalette, 1842205);
            DARK_252728 = surface(tonePalette, 2434856);
            DARK_333334 = surface(tonePalette, 3355444);
            DARK_323339 = surface(tonePalette, 3289913);
        }
    }

    private static int surface(TonePalette tonePalette, int i) {
        return tonePalette == null ? i | (-16777216) : tonePalette.sameLightness(1, i | (-16777216));
    }

    private static int[] parseSurfaces(String str) {
        String[] strArrSplit = str.split(" ");
        int[] iArr = new int[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            iArr[i] = Integer.parseInt(strArrSplit[i], 16) | (-16777216);
        }
        Arrays.sort(iArr);
        return iArr;
    }
}
