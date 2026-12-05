package app.hushmessenger.extension;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class OwnFont {
    static final String KEY = "custom_font";
    static final String NAME_KEY = "custom_font_name";
    static final String SCALE_KEY = "custom_font_scale";
    static final String SHIFT_KEY = "custom_font_shift";
    private static volatile Set<Typeface> phoneTypefaces;
    private static volatile Picked picked;
    private static final String[] PHONE_SANS = {"sans-serif", "sans-serif-thin", "sans-serif-light", "sans-serif-medium", "sans-serif-black"};
    private static final Set<String> SANS_WEIGHTS = new HashSet(Arrays.asList("thin", "light", "regular", "medium", "bold", "black"));
    private static final Picked NONE = new Picked(null, 0 == true ? 1 : 0);
    private static final AtomicBoolean WARMING = new AtomicBoolean();
    static volatile FontFile.Check fileCheck = new FontFile.Check() { // from class: app.hushmessenger.extension.OwnFont$$ExternalSyntheticLambda0
        @Override // app.hushmessenger.extension.FontFile.Check
        public final boolean loads(File file) {
            return OwnFont.loads(file);
        }
    };

    static int scale(SharedPreferences sharedPreferences) {
        int i = sharedPreferences.getInt(SCALE_KEY, 100);
        if (i < 70 || i > 160) {
            return 100;
        }
        return i;
    }

    static int shift(SharedPreferences sharedPreferences) {
        int i = sharedPreferences.getInt(SHIFT_KEY, 0);
        if (Math.abs(i) > 20) {
            return 0;
        }
        return i;
    }

    static boolean save(SharedPreferences sharedPreferences, String str, Object obj) {
        boolean zCommit;
        Object obj2 = sharedPreferences.getAll().get(str);
        try {
            zCommit = put(sharedPreferences.edit(), str, obj).commit();
        } catch (RuntimeException e) {
            zCommit = false;
        }
        if (!zCommit) {
            restore(sharedPreferences, str, obj2);
        }
        return zCommit;
    }

    static void restore(SharedPreferences sharedPreferences, String str, Object obj) {
        try {
            put(sharedPreferences.edit(), str, obj).commit();
        } catch (RuntimeException e) {
        }
    }

    private static SharedPreferences.Editor put(SharedPreferences.Editor editor, String str, Object obj) {
        if (obj == null) {
            return editor.remove(str);
        }
        if (obj instanceof Integer) {
            return editor.putInt(str, ((Integer) obj).intValue());
        }
        if (obj instanceof Boolean) {
            return editor.putBoolean(str, ((Boolean) obj).booleanValue());
        }
        if (obj instanceof Long) {
            return editor.putLong(str, ((Long) obj).longValue());
        }
        if (obj instanceof Float) {
            return editor.putFloat(str, ((Float) obj).floatValue());
        }
        return obj instanceof Set ? editor.putStringSet(str, (Set) obj) : editor.putString(str, String.valueOf(obj));
    }

    private OwnFont() {
    }

    static boolean isOptimistic(String str) {
        return str != null && str.startsWith("OPTIMISTIC");
    }

    static boolean isRobotoLight(String str) {
        return "ROBOTO_LIGHT".equals(str) || "ROBOTO_LIGHT_ITALIC".equals(str);
    }

    static Typeface replace(Typeface typeface, String str, int i) {
        if (typeface == null || str == null) {
            return typeface;
        }
        if (isOptimistic(str)) {
            return typeface(Math.max(i, typeface.getWeight()), typeface.isItalic());
        }
        return isRobotoLight(str) ? pickedInstead(typeface) : typeface;
    }

    static Typeface replacePhoneFont(Typeface typeface) {
        if (picked() == null || !isPhoneTypeface(typeface)) {
            return typeface;
        }
        Typeface typeface2 = typeface == null ? Typeface.DEFAULT : typeface;
        Typeface typefacePickedInstead = pickedInstead(typeface2);
        return typefacePickedInstead == typeface2 ? typeface : typefacePickedInstead;
    }

    static boolean isPhoneSans(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        String[] strArr = {"sans-serif", "roboto"};
        for (int i = 0; i < 2; i++) {
            String str2 = strArr[i];
            if (lowerCase.equals(str2)) {
                return true;
            }
            if (lowerCase.startsWith(str2 + "-")) {
                return SANS_WEIGHTS.contains(lowerCase.substring(str2.length() + 1));
            }
        }
        return false;
    }

    static boolean isPhoneTypeface(Typeface typeface) {
        if (typeface == null || typeface == Typeface.DEFAULT || typeface == Typeface.DEFAULT_BOLD || typeface == Typeface.SANS_SERIF) {
            return true;
        }
        return phoneTypefaces().contains(typeface);
    }

    private static Set<Typeface> phoneTypefaces() {
        int i;
        Set<Typeface> set = phoneTypefaces;
        if (set == null) {
            Set<Typeface> setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
            for (int i2 = 0; i2 <= 3; i2++) {
                setNewSetFromMap.add(Typeface.defaultFromStyle(i2));
            }
            String[] strArr = PHONE_SANS;
            int length = strArr.length;
            int i3 = 0;
            while (true) {
                i = 100;
                if (i3 >= length) {
                    break;
                }
                Typeface typefaceCreate = Typeface.create(strArr[i3], 0);
                for (int i4 = 0; i4 <= 3; i4++) {
                    setNewSetFromMap.add(Typeface.create(typefaceCreate, i4));
                }
                while (i <= 900) {
                    setNewSetFromMap.add(Typeface.create(typefaceCreate, i, false));
                    setNewSetFromMap.add(Typeface.create(typefaceCreate, i, true));
                    i += 100;
                }
                i3++;
            }
            while (i <= 900) {
                setNewSetFromMap.add(Typeface.create(Typeface.DEFAULT, i, false));
                setNewSetFromMap.add(Typeface.create(Typeface.DEFAULT, i, true));
                i += 100;
            }
            phoneTypefaces = setNewSetFromMap;
            return setNewSetFromMap;
        }
        return set;
    }

    static Typeface pickedInstead(Typeface typeface) {
        if (typeface == null) {
            return null;
        }
        Picked picked2 = picked();
        Typeface typefaceStyled = picked2 != null ? picked2.styled(clamped(typeface.getWeight()), typeface.isItalic()) : null;
        return typefaceStyled != null ? typefaceStyled : typeface;
    }

    static Typeface typeface(int i, boolean z) {
        int iClamped = clamped(i);
        Picked picked2 = picked();
        Typeface typefaceStyled = picked2 == null ? null : picked2.styled(iClamped, z);
        return typefaceStyled != null ? typefaceStyled : Typeface.create(Typeface.DEFAULT, iClamped, z);
    }

    private static int clamped(int i) {
        if (i < 1 || i > 1000) {
            return 400;
        }
        return i;
    }

    static boolean loads(File file) {
        try {
            return new Typeface.Builder(file).build() != null;
        } catch (RuntimeException e) {
            return false;
        }
    }

    static void warmUp() {
        if (picked != null || !WARMING.compareAndSet(false, true)) {
            return;
        }
        Thread thread = new Thread(new Runnable() { // from class: app.hushmessenger.extension.OwnFont$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                OwnFont.lambda$1();
            }
        }, "MessengerLMFont");
        thread.setDaemon(true);
        thread.start();
    }

    static /* synthetic */ void lambda$1() {
        try {
            warm();
        } catch (LinkageError | RuntimeException e) {
            Log.w("MessengerLM", "custom_font: couldn't read the font ahead of time", e);
        }
    }

    static void warm() {
        if (Settings.wouldUse(KEY)) {
            phoneTypefaces();
            picked();
        }
    }

    static void forget() {
        synchronized (OwnFont.class) {
            picked = null;
            phoneTypefaces = null;
            WARMING.set(false);
        }
    }

    static Picked picked() {
        Picked picked2 = picked;
        if (picked2 == null) {
            SharedPreferences sharedPreferences = Settings.preferences;
            Context context = Settings.appContext;
            if (sharedPreferences == null || context == null) {
                return null;
            }
            synchronized (OwnFont.class) {
                Picked picked3 = picked;
                if (picked3 == null) {
                    picked2 = Picked.read(sharedPreferences.getString(NAME_KEY, ""), context, scale(sharedPreferences), shift(sharedPreferences));
                    picked = picked2;
                } else {
                    picked2 = picked3;
                }
            }
        }
        if (picked2 == NONE) {
            return null;
        }
        return picked2;
    }

    static final class Picked {
        final Typeface base;
        final File file;
        private final long length;
        private final long modified;
        final ConcurrentHashMap<Integer, Typeface> styles;
        final float[] weights;

        private Picked(File file, Typeface typeface) {
            this.styles = new ConcurrentHashMap<>();
            this.file = file;
            this.base = typeface;
            this.weights = typeface == null ? null : FontFile.weightAxis(file);
            this.modified = file == null ? 0L : file.lastModified();
            this.length = file != null ? file.length() : 0L;
        }

        static Picked read(String str, Context context, int i, int i2) {
            if (str == null || str.isEmpty()) {
                return OwnFont.NONE;
            }
            File file = FontFile.file(context);
            if (file.isFile() && (i != 100 || i2 != 0)) {
                File fileAdjusted = FontFile.adjusted(file, i, i2);
                Typeface typefaceBuild = fileAdjusted == null ? null : build(fileAdjusted);
                if (typefaceBuild != null) {
                    return new Picked(fileAdjusted, typefaceBuild);
                }
                Log.w("MessengerLM", "custom_font: the sized copy " + (fileAdjusted == null ? "wasn't made" : "didn't load") + ", so the font is drawn at its own size");
            } else if (file.isFile()) {
                FontFile.dropAdjusted(file.getParentFile(), null);
            }
            Typeface typefaceBuild2 = file.isFile() ? build(file) : null;
            if (typefaceBuild2 == null) {
                Log.w("MessengerLM", "custom_font: the picked font file is missing or didn't load, so the phone's font is used");
            }
            return new Picked(file, typefaceBuild2);
        }

        private static Typeface build(File file) {
            try {
                return new Typeface.Builder(file).build();
            } catch (RuntimeException e) {
                return null;
            }
        }

        Typeface styled(int i, boolean z) {
            if (this.base == null) {
                return null;
            }
            int i2 = (i * 2) + (z ? 1 : 0);
            Typeface typeface = this.styles.get(Integer.valueOf(i2));
            if (typeface != null) {
                return typeface;
            }
            Typeface typefaceBuild = build(i, z);
            Typeface typefacePutIfAbsent = this.styles.putIfAbsent(Integer.valueOf(i2), typefaceBuild);
            return typefacePutIfAbsent != null ? typefacePutIfAbsent : typefaceBuild;
        }

        private Typeface build(int i, boolean z) {
            if (this.weights != null && this.file.lastModified() == this.modified && this.file.length() == this.length) {
                try {
                    Typeface typefaceBuild = new Typeface.Builder(this.file).setFontVariationSettings("'wght' " + Math.round(Math.max(this.weights[0], Math.min(this.weights[1], i)))).setWeight(i).setItalic(false).build();
                    if (typefaceBuild != null) {
                        return z ? Typeface.create(typefaceBuild, i, true) : typefaceBuild;
                    }
                } catch (RuntimeException e) {
                }
            }
            return Typeface.create(this.base, i, z);
        }
    }
}
