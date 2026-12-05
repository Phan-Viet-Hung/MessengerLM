package app.hushmessenger.extension;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class CallCaptions {
    private static final int ABOVE_BUTTONS_DP = 168;
    static final String DUCK = "call_captions_duck";
    static final float DUCKED = 0.25f;
    static final String HEARD_LANGUAGE = "call_captions_heard_language";
    static final long IDLE_MILLIS = 8000;
    static final String KEY = "call_captions";
    static final String SHOWN_LANGUAGE = "call_captions_shown_language";
    static final String SPEAK = "call_captions_speak";
    static final String UNTRANSLATED = "untranslated";
    private static TextView box;
    private static volatile boolean complained;
    private static volatile Feed feed;
    private static Lines lines;
    private static Listening listening;
    static volatile Parts parts;
    private static Activity top;
    private static boolean translated;
    private static Translating translating;
    private static volatile Speaking voice;
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static final Set<String> noted = new HashSet();
    private static final Runnable QUIET = new Runnable() { // from class: app.hushmessenger.extension.CallCaptions$$ExternalSyntheticLambda5
        @Override // java.lang.Runnable
        public final void run() {
            CallCaptions.quiet();
        }
    };

    interface Listening {
        void end();
    }

    interface Parts {
        void download(Context context, String str);

        void heardLanguages(Context context, BiConsumer<List<String>, List<String>> biConsumer);

        Listening listen(Context context, Feed feed, String str);

        void shownLanguages(Context context, String str, Consumer<List<String>> consumer);

        void translator(Context context, String str, String str2, Consumer<Translating> consumer);

        Speaking voice(Context context, String str, boolean z);
    }

    interface Sink extends Closeable {
        int offer(byte[] bArr, int i) throws IOException;
    }

    interface Speaking {
        void close();

        boolean ducking();

        void say(String str);
    }

    interface Translating {
        void close();

        void translate(String str, Consumer<String> consumer);
    }

    private CallCaptions() {
    }

    static void resetForTests() {
        end();
        parts = null;
        top = null;
        complained = false;
        noted.clear();
    }

    static Parts parts() {
        Parts parts2 = parts;
        if (parts2 == null) {
            PhoneCaptions phoneCaptions = new PhoneCaptions();
            parts = phoneCaptions;
            return phoneCaptions;
        }
        return parts2;
    }

    static String heardLanguage() {
        return language(HEARD_LANGUAGE);
    }

    static String shownLanguage() {
        return untranslated() ? heardLanguage() : language(SHOWN_LANGUAGE);
    }

    static boolean untranslated() {
        SharedPreferences sharedPreferences = Settings.preferences;
        return sharedPreferences != null && UNTRANSLATED.equals(sharedPreferences.getString(SHOWN_LANGUAGE, null));
    }

    private static String language(String str) {
        SharedPreferences sharedPreferences = Settings.preferences;
        String string = sharedPreferences != null ? sharedPreferences.getString(str, null) : null;
        return (string == null || string.isEmpty()) ? Locale.getDefault().toLanguageTag() : string;
    }

    static boolean sameLanguage(String str, String str2) {
        return Locale.forLanguageTag(str).getLanguage().equals(Locale.forLanguageTag(str2).getLanguage());
    }

    static List<String> others(Collection<String> collection) {
        HashSet hashSet = new HashSet();
        for (String str : collection) {
            if (str != null && !str.isEmpty()) {
                hashSet.add(Locale.forLanguageTag(str).getLanguage());
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Locale locale : Locale.getAvailableLocales()) {
            String language = locale.getLanguage();
            if (!language.isEmpty() && hashSet.add(language)) {
                arrayList.add(Locale.forLanguageTag(language).toLanguageTag());
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: app.hushmessenger.extension.CallCaptions$$ExternalSyntheticLambda2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return CallCaptions.name((String) obj).compareToIgnoreCase(CallCaptions.name((String) obj2));
            }
        });
        return arrayList;
    }

    static String name(String str) {
        String displayName = Locale.forLanguageTag(str).getDisplayName(Locale.getDefault());
        if (displayName.isEmpty()) {
            return str;
        }
        return Character.toUpperCase(displayName.charAt(0)) + displayName.substring(1);
    }

    static void call(boolean z) {
        try {
            if (z) {
                begin();
            } else {
                end();
            }
        } catch (LinkageError | RuntimeException e) {
            Settings.hookFailedPrivately(KEY, "Couldn't start captions", e);
            try {
                end();
            } catch (LinkageError | RuntimeException e2) {
                feed = null;
            }
        }
    }

    static boolean running() {
        return feed != null;
    }

    private static void begin() {
        Context context;
        if (feed == null && Build.VERSION.SDK_INT >= 33 && Settings.enabled(KEY) && Settings.available(KEY) && (context = Settings.appContext) != null) {
            Parts parts2 = parts();
            final Feed feed2 = new Feed();
            lines = new Lines();
            complained = false;
            noted.clear();
            feed = feed2;
            feed2.start();
            String strHeardLanguage = heardLanguage();
            String strShownLanguage = shownLanguage();
            translated = !sameLanguage(strHeardLanguage, strShownLanguage);
            SharedPreferences sharedPreferences = Settings.preferences;
            if (sharedPreferences != null && sharedPreferences.getBoolean(SPEAK, false)) {
                voice = parts2.voice(context, strShownLanguage, sharedPreferences.getBoolean(DUCK, false));
            }
            if (translated) {
                parts2.translator(context, strHeardLanguage, strShownLanguage, new Consumer() { // from class: app.hushmessenger.extension.CallCaptions$$ExternalSyntheticLambda0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        CallCaptions.lambda$2(feed2, (CallCaptions.Translating) obj);
                    }
                });
            }
            listening = parts2.listen(context, feed2, strHeardLanguage);
        }
    }

    static /* synthetic */ void lambda$2(Feed feed2, Translating translating2) {
        if (feed != feed2) {
            if (translating2 != null) {
                translating2.close();
            }
        } else {
            translating = translating2;
            if (translating2 == null) {
                note("call_captions_untranslated");
            }
        }
    }

    private static void end() {
        Feed feed2 = feed;
        feed = null;
        if (feed2 != null) {
            feed2.finishUp();
        }
        Listening listening2 = listening;
        listening = null;
        if (listening2 != null) {
            listening2.end();
        }
        Translating translating2 = translating;
        translating = null;
        translated = false;
        if (translating2 != null) {
            translating2.close();
        }
        Speaking speaking = voice;
        voice = null;
        if (speaking != null) {
            speaking.close();
        }
        lines = null;
        MAIN.removeCallbacks(QUIET);
        removeBox();
    }

    static void heard(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        Feed feed2 = feed;
        if (feed2 == null) {
            return;
        }
        try {
            feed2.side.offer(byteBuffer, i, audioTrack.getChannelCount(), audioTrack.getSampleRate(), feed2.elapsed());
            Speaking speaking = voice;
            if (speaking == null || !speaking.ducking()) {
                return;
            }
            duck(byteBuffer, i, DUCKED);
        } catch (Throwable th) {
            if (complained) {
                return;
            }
            complained = true;
            Settings.hookFailedPrivately(KEY, "Couldn't read a call's sound for captions", th);
        }
    }

    static void duck(ByteBuffer byteBuffer, int i, float f) {
        if (byteBuffer == null || i <= 0) {
            return;
        }
        ByteBuffer byteBufferOrder = byteBuffer.duplicate().order(ByteOrder.nativeOrder());
        int iMin = Math.min(i, byteBufferOrder.capacity()) / 2;
        for (int i2 = 0; i2 < iMin; i2++) {
            int i3 = i2 * 2;
            byteBufferOrder.putShort(i3, (short) (byteBufferOrder.getShort(i3) * f));
        }
    }

    static void partial(String str) {
        if (lines == null) {
            return;
        }
        lines.partial(str);
        show();
    }

    static void finished(String str) {
        final Lines lines2 = lines;
        if (lines2 == null) {
            return;
        }
        final Line lineFinish = lines2.finish(str);
        show();
        if (lineFinish == null) {
            return;
        }
        Translating translating2 = translating;
        if (translating2 == null) {
            if (!translated) {
                speak(lineFinish.text);
                return;
            }
            return;
        }
        translating2.translate(lineFinish.text, new Consumer() { // from class: app.hushmessenger.extension.CallCaptions$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) throws PackageManager.NameNotFoundException {
                CallCaptions.lambda$3(lines2, lineFinish, (String) obj);
            }
        });
    }

    static /* synthetic */ void lambda$3(Lines lines2, Line line, String str) throws PackageManager.NameNotFoundException {
        if (lines != lines2 || str == null || str.trim().isEmpty()) {
            return;
        }
        line.text = str.trim();
        show();
        speak(line.text);
    }

    private static void speak(String str) {
        Speaking speaking = voice;
        if (speaking != null) {
            speaking.say(str);
        }
    }

    static void note(String str) {
        if (lines == null || !noted.add(str)) {
            return;
        }
        Context context = top != null ? top : Settings.appContext;
        if (context == null) {
            return;
        }
        lines.note(new SettingsText(context).get(str, new Object[0]));
        show();
    }

    static void stopped(String str, Throwable th) {
        if (th != null) {
            Settings.hookFailedPrivately(KEY, "Captions stopped", th);
        }
        if (str != null) {
            note(str);
        }
        Listening listening2 = listening;
        listening = null;
        if (listening2 != null) {
            listening2.end();
        }
    }

    static void screen(Activity activity) {
        top = activity;
        place();
    }

    private static void show() throws PackageManager.NameNotFoundException {
        MAIN.removeCallbacks(QUIET);
        if (lines == null || lines.isEmpty()) {
            removeBox();
        } else {
            MAIN.postDelayed(QUIET, IDLE_MILLIS);
            place();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void quiet() {
        if (lines != null) {
            lines.clear();
        }
        removeBox();
    }

    static TextView box() {
        return box;
    }

    private static void place() throws PackageManager.NameNotFoundException {
        try {
            View viewFindViewById = top == null ? null : top.findViewById(R.id.content);
            if ((viewFindViewById instanceof FrameLayout) && lines != null && !lines.isEmpty()) {
                if (box == null || box.getParent() != viewFindViewById) {
                    removeBox();
                    box = makeBox(top);
                    float f = top.getResources().getDisplayMetrics().density;
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 81);
                    int i = (int) (16.0f * f);
                    layoutParams.rightMargin = i;
                    layoutParams.leftMargin = i;
                    layoutParams.bottomMargin = (int) (f * 168.0f);
                    ((ViewGroup) viewFindViewById).addView(box, layoutParams);
                }
                String strText = lines.text();
                if (!strText.contentEquals(box.getText())) {
                    box.setText(strText);
                    return;
                }
                return;
            }
            removeBox();
        } catch (RuntimeException e) {
            Settings.hookFailedPrivately(KEY, "Couldn't show the captions", e);
        }
    }

    private static void removeBox() {
        if (box != null && (box.getParent() instanceof ViewGroup)) {
            ((ViewGroup) box.getParent()).removeView(box);
        }
        box = null;
    }

    private static TextView makeBox(Activity activity) {
        float f = activity.getResources().getDisplayMetrics().density;
        TextView textView = new TextView(activity);
        textView.setTag("call_captions_box");
        textView.setTextColor(-1);
        textView.setTextSize(16.0f);
        textView.setLineSpacing(0.0f, 1.15f);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = (int) (14.0f * f);
        int i2 = (int) (10.0f * f);
        textView.setPadding(i, i2, i, i2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(12.0f * f);
        gradientDrawable.setColor(-434101980);
        textView.setBackground(gradientDrawable);
        textView.setElevation(f * 24.0f);
        textView.setClickable(false);
        textView.setFocusable(false);
        textView.setAccessibilityLiveRegion(1);
        textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: app.hushmessenger.extension.CallCaptions$$ExternalSyntheticLambda4
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                view.post(new Runnable() { // from class: app.hushmessenger.extension.CallCaptions$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        CallCaptions.lift(view);
                    }
                });
            }
        });
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lift(View view) {
        View view2 = (View) view.getParent();
        if (view2 == null) {
            return;
        }
        Rect rect = new Rect();
        int[] iArr = new int[2];
        view2.getWindowVisibleDisplayFrame(rect);
        view2.getLocationOnScreen(iArr);
        int iMax = Math.max(0, (iArr[1] + view2.getHeight()) - rect.bottom) + ((int) (view.getResources().getDisplayMetrics().density * 168.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams.bottomMargin == iMax) {
            return;
        }
        layoutParams.bottomMargin = iMax;
        view.setLayoutParams(layoutParams);
    }

    static final class Line {
        String text;

        Line(String str) {
            this.text = str;
        }
    }

    static final class Lines {
        static final int KEPT = 2;
        static final int MOST_CHARACTERS = 200;
        private final ArrayDeque<Line> finished = new ArrayDeque<>();
        private String partial = "";

        Lines() {
        }

        void partial(String str) {
            this.partial = str == null ? "" : str.trim();
        }

        Line finish(String str) {
            this.partial = "";
            return add(str);
        }

        void note(String str) {
            add(str);
        }

        private Line add(String str) {
            String strTrim = str == null ? "" : str.trim();
            if (strTrim.isEmpty()) {
                return null;
            }
            Line line = new Line(strTrim);
            this.finished.addLast(line);
            while (this.finished.size() > 2) {
                this.finished.removeFirst();
            }
            return line;
        }

        void clear() {
            this.finished.clear();
            this.partial = "";
        }

        boolean isEmpty() {
            return this.finished.isEmpty() && this.partial.isEmpty();
        }

        String text() {
            StringBuilder sb = new StringBuilder();
            for (Line line : this.finished) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(line.text);
            }
            if (!this.partial.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(this.partial);
            }
            if (sb.length() <= MOST_CHARACTERS) {
                return sb.toString();
            }
            int length = sb.length() - MOST_CHARACTERS;
            int i = length;
            while (i < sb.length() && !Character.isWhitespace(sb.charAt(i))) {
                i++;
            }
            if (i < sb.length()) {
                length = i + 1;
            }
            return sb.substring(length);
        }
    }

    static final class Feed extends Thread {
        private static final int CHUNK = 1600;
        static final long PUMP_MILLIS = 100;
        private final long began;
        private final byte[] bytes;
        private long fed;
        private final Object lock;
        private final short[] samples;
        final CallMix.Side side;
        private Sink sink;
        private volatile boolean stopped;

        Feed() {
            super("MessengerLMCallCaptions");
            this.side = new CallMix.Side();
            this.began = SystemClock.elapsedRealtime();
            this.samples = new short[CHUNK];
            this.bytes = new byte[3200];
            this.lock = new Object();
            setDaemon(true);
        }

        long elapsed() {
            return SystemClock.elapsedRealtime() - this.began;
        }

        void into(Sink sink) {
            synchronized (this.lock) {
                close(this.sink);
                this.sink = sink;
            }
        }

        void finishUp() {
            this.stopped = true;
            interrupt();
            into(null);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!this.stopped) {
                try {
                    Thread.sleep(PUMP_MILLIS);
                } catch (InterruptedException e) {
                    if (this.stopped) {
                        into(null);
                    }
                }
                pump(elapsed());
            }
            into(null);
        }

        void pump(long j) {
            long j2 = ((j - 300) * 16000) / 1000;
            while (this.fed < j2) {
                int iMin = (int) Math.min(j2 - this.fed, 1600L);
                this.side.read(this.fed, iMin, this.samples);
                this.fed += (long) iMin;
                for (int i = 0; i < iMin; i++) {
                    int i2 = i * 2;
                    this.bytes[i2] = (byte) this.samples[i];
                    this.bytes[i2 + 1] = (byte) (this.samples[i] >> 8);
                }
                synchronized (this.lock) {
                    if (this.sink != null) {
                        try {
                            this.sink.offer(this.bytes, iMin * 2);
                        } catch (IOException | RuntimeException e) {
                            close(this.sink);
                            this.sink = null;
                        }
                    }
                }
            }
        }

        private static void close(Closeable closeable) {
            if (closeable == null) {
                return;
            }
            try {
                closeable.close();
            } catch (IOException | RuntimeException e) {
            }
        }
    }
}
