package app.hushmessenger.extension;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.Icon;
import android.graphics.drawable.RippleDrawable;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.provider.DocumentsContract;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class CallRecording {
    static final int ABOVE_CALL_BUTTONS_DP = 112;
    private static final String CHANNEL = "hush_call_recording";
    static final String FOLDER = "Messenger Calls";
    static final String KEY = "call_recording";
    private static final int LONGEST_NAME = 48;
    private static final int NOTIFICATION = 105;
    private static final long NO_SOUND_MILLIS = 3000;
    private static final long PUMP_MILLIS = 200;
    private static final String STOP_ACTION = "app.hushmessenger.CALL_RECORDING_STOP.";
    private static Context application;
    private static LinearLayout bar;
    private static volatile boolean callActive;
    private static volatile boolean complained;
    private static volatile boolean heldForCaptions;
    private static volatile boolean heldForRecording;
    private static volatile Session listening;
    private static TextView pausePill;
    private static TextView pill;
    private static volatile Boolean playoutHeld;
    private static Session session;
    private static boolean startedThisCall;
    private static BroadcastReceiver stopReceiver;
    private static Activity top;
    static volatile Store store = new Saving();
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static final Runnable TICKING = new Runnable() { // from class: app.hushmessenger.extension.CallRecording$$ExternalSyntheticLambda3
        @Override // java.lang.Runnable
        public final void run() throws PackageManager.NameNotFoundException {
            CallRecording.refreshPill();
        }
    };

    interface Store {
        Target open(Context context, String str) throws IOException;
    }

    interface Target {
        FileChannel channel();

        void close(boolean z) throws IOException;

        default Uri uri() {
            return null;
        }

        default FileDescriptor descriptor() {
            return null;
        }
    }

    private CallRecording() {
    }

    static void resetForTests() {
        callActive = false;
        listening = null;
        playoutHeld = null;
        heldForCaptions = false;
        heldForRecording = false;
        complained = false;
        top = null;
        bar = null;
        pill = null;
        pausePill = null;
        session = null;
        stopReceiver = null;
        application = null;
        startedThisCall = false;
        MAIN.removeCallbacks(TICKING);
        store = new Saving();
        CallCaptions.resetForTests();
    }

    public static void addLayer(ArrayList<Object> arrayList) throws PackageManager.NameNotFoundException {
        try {
            Boolean boolValueOf = playoutHeld;
            if (boolValueOf == null) {
                boolean z = true;
                heldForRecording = Settings.enabled(KEY) && Settings.available(KEY);
                heldForCaptions = Settings.enabled("call_captions") && Settings.available("call_captions");
                if (!heldForRecording && !heldForCaptions) {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
                playoutHeld = boolValueOf;
            }
            if (boolValueOf.booleanValue() && arrayList != null) {
                for (Object obj : arrayList) {
                    if (obj instanceof OverlayConfigLayerInterface) {
                        arrayList.add(new JavaAudioLayer((OverlayConfigLayerInterface) obj));
                        return;
                    }
                }
                Settings.hookFailedPrivately(audioOwner(), "Couldn't choose the call's audio", new IllegalStateException("no config layer of Messenger's own"));
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(audioOwner(), "Couldn't choose the call's audio", th);
        }
    }

    private static String audioOwner() {
        return (Settings.wouldUse(KEY) || !Settings.wouldUse("call_captions")) ? KEY : "call_captions";
    }

    static final class JavaAudioLayer implements OverlayConfigLayerInterface {
        static final int MODULE = 6;
        static final int MODULE_JAVA = 1;
        static final int OBOE_ON = 2845;
        static final int OBOE_RECORD = 2844;
        private static final int SOURCE = 23;
        static final int UNSET = -1;
        private final OverlayConfigLayerInterface own;
        private int[] values;

        JavaAudioLayer(OverlayConfigLayerInterface overlayConfigLayerInterface) {
            this.own = overlayConfigLayerInterface;
        }

        public int getLayerSource() {
            return SOURCE;
        }

        public int[] getUpdatedValues() {
            return getValues();
        }

        public synchronized int[] getValues() {
            if (this.values == null) {
                this.values = build(this.own.getValues().length);
            }
            return (int[]) this.values.clone();
        }

        static int[] build(int i) {
            int[] iArr = new int[i];
            Arrays.fill(iArr, UNSET);
            if (i <= Math.max(OBOE_ON, Math.max(OBOE_RECORD, MODULE))) {
                return iArr;
            }
            iArr[OBOE_ON] = 0;
            iArr[OBOE_RECORD] = 0;
            iArr[MODULE] = 1;
            return iArr;
        }

        public void logExposure(int i) {
        }
    }

    static Boolean heldPlayout(String str) {
        Boolean bool = playoutHeld;
        if (bool == null || !Settings.available(str)) {
            return null;
        }
        boolean z = KEY.equals(str) ? heldForRecording : heldForCaptions;
        boolean zWouldUse = Settings.wouldUse(str);
        if (z == zWouldUse) {
            return null;
        }
        if (zWouldUse) {
            if (bool.booleanValue()) {
                return null;
            }
            return Boolean.FALSE;
        }
        if (wantsJavaAudio(KEY) || wantsJavaAudio("call_captions")) {
            return null;
        }
        return Boolean.TRUE;
    }

    private static boolean wantsJavaAudio(String str) {
        return Settings.wouldUse(str) && Settings.available(str);
    }

    public static void playoutStarted() throws PackageManager.NameNotFoundException {
        active(true);
    }

    public static void playoutStopped() throws PackageManager.NameNotFoundException {
        active(false);
    }

    public static void heard(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) throws PackageManager.NameNotFoundException {
        ByteBuffer byteBuffer2;
        int i2;
        Session session2 = listening;
        if (session2 == null || session2.paused()) {
            byteBuffer2 = byteBuffer;
            i2 = i;
        } else {
            try {
                byteBuffer2 = byteBuffer;
                i2 = i;
                try {
                    session2.mix.theirs.offer(byteBuffer2, i2, audioTrack.getChannelCount(), audioTrack.getSampleRate(), session2.elapsed());
                } catch (Throwable th) {
                    th = th;
                    lostSound(th);
                }
            } catch (Throwable th2) {
                th = th2;
                byteBuffer2 = byteBuffer;
                i2 = i;
            }
        }
        CallCaptions.heard(audioTrack, byteBuffer2, i2);
    }

    public static void spoke(AudioRecord audioRecord, ByteBuffer byteBuffer, int i) throws PackageManager.NameNotFoundException {
        Session session2 = listening;
        if (session2 == null || session2.paused()) {
            return;
        }
        try {
            session2.mix.mine.offer(byteBuffer, i, audioRecord.getChannelCount(), audioRecord.getSampleRate(), session2.elapsed());
        } catch (Throwable th) {
            lostSound(th);
        }
    }

    private static void lostSound(Throwable th) throws PackageManager.NameNotFoundException {
        if (complained) {
            return;
        }
        complained = true;
        Settings.hookFailedPrivately(KEY, "Couldn't read a call's sound", th);
    }

    static boolean listening() {
        return listening != null;
    }

    private static void active(boolean z) throws PackageManager.NameNotFoundException {
        try {
            callActive = z;
            MAIN.post(new Runnable() { // from class: app.hushmessenger.extension.CallRecording$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    CallRecording.lambda$1();
                }
            });
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Couldn't note the call's state", th);
        }
    }

    static /* synthetic */ void lambda$1() throws PackageManager.NameNotFoundException {
        if (!callActive) {
            if (session != null) {
                session.finishUp();
            }
            startedThisCall = false;
        }
        CallCaptions.call(callActive);
        refresh();
    }

    static void register(Application application2) {
        application = application2;
        application2.registerActivityLifecycleCallbacks(new Screens());
    }

    static final class Screens implements Application.ActivityLifecycleCallbacks {
        Screens() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) throws PackageManager.NameNotFoundException {
            CallRecording.top = activity;
            CallRecording.refresh();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) throws PackageManager.NameNotFoundException {
            if (CallRecording.top != activity) {
                return;
            }
            CallRecording.top = null;
            CallRecording.refresh();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }
    }

    private static boolean offered() {
        if (session == null) {
            return callActive && Settings.enabled(KEY) && Settings.available(KEY);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void refresh() throws PackageManager.NameNotFoundException {
        autoStart();
        refreshPill();
        CallCaptions.screen(top);
    }

    private static void autoStart() throws PackageManager.NameNotFoundException {
        try {
            if (callActive && session == null && !startedThisCall && Settings.wouldUse(KEY) && Settings.available(KEY)) {
                Context applicationContext = top != null ? top.getApplicationContext() : application;
                if (applicationContext == null) {
                    return;
                }
                String strOf = CallName.of(top == null ? null : top.findViewById(R.id.content));
                if (CallRecordings.wants(strOf)) {
                    startedThisCall = true;
                    session = new Session(applicationContext, strOf);
                    session.start();
                    showNotification(applicationContext);
                }
            }
        } catch (RuntimeException e) {
            Settings.hookFailedPrivately(KEY, "Couldn't start the recording on its own", e);
            session = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void refreshPill() throws PackageManager.NameNotFoundException {
        String str;
        try {
            View viewFindViewById = top == null ? null : top.findViewById(R.id.content);
            if ((viewFindViewById instanceof FrameLayout) && offered()) {
                if (bar == null || bar.getParent() != viewFindViewById) {
                    removePill();
                    bar = makeBar(top);
                    ((ViewGroup) viewFindViewById).addView(bar, new FrameLayout.LayoutParams(-2, -2, 81));
                }
                Session session2 = session;
                boolean z = session2 != null && session2.paused();
                SettingsText settingsText = new SettingsText(top);
                TextView textView = pill;
                if (session2 == null) {
                    str = settingsText.get("call_recording_start", new Object[0]);
                } else {
                    str = settingsText.get(z ? "call_recording_paused_time" : "call_recording_stop_time", clock(session2.elapsed()));
                }
                textView.setText(str);
                pill.setContentDescription(session2 != null ? settingsText.get("call_recording_stop_pill", new Object[0]) : null);
                paint(pill, session2 != null ? -2937041 : -434101980);
                pausePill.setVisibility(session2 == null ? 8 : 0);
                pausePill.setText(settingsText.get(z ? "call_recording_resume" : "call_recording_pause", new Object[0]));
                paint(pausePill, -434101980);
                MAIN.removeCallbacks(TICKING);
                if (session2 == null || z) {
                    return;
                }
                MAIN.postDelayed(TICKING, 1000L);
                return;
            }
            removePill();
        } catch (RuntimeException e) {
            Settings.hookFailedPrivately(KEY, "Couldn't show the Record button", e);
        }
    }

    static String clock(long j) {
        long jMax = Math.max(0L, j) / 1000;
        if (jMax >= 3600) {
            return String.format(Locale.ROOT, "%d:%02d:%02d", Long.valueOf(jMax / 3600), Long.valueOf((jMax / 60) % 60), Long.valueOf(jMax % 60));
        }
        return String.format(Locale.ROOT, "%d:%02d", Long.valueOf(jMax / 60), Long.valueOf(jMax % 60));
    }

    private static void paint(TextView textView, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(textView.getResources().getDisplayMetrics().density * 12.0f);
        gradientDrawable.setColor(i);
        textView.setBackground(new RippleDrawable(ColorStateList.valueOf(1090519039), gradientDrawable, null));
    }

    private static void removePill() {
        if (bar != null && (bar.getParent() instanceof ViewGroup)) {
            ((ViewGroup) bar.getParent()).removeView(bar);
        }
        bar = null;
        pill = null;
        pausePill = null;
        MAIN.removeCallbacks(TICKING);
    }

    private static LinearLayout makeBar(final Activity activity) {
        float f = activity.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setTag("call_recording_bar");
        pausePill = makePill(activity, "call_recording_pause", new View.OnClickListener() { // from class: app.hushmessenger.extension.CallRecording$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException {
                CallRecording.pauseTapped();
            }
        });
        pill = makePill(activity, "call_recording_pill", new View.OnClickListener() { // from class: app.hushmessenger.extension.CallRecording$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException {
                CallRecording.tapped(activity);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd((int) (f * 8.0f));
        linearLayout.addView(pausePill, layoutParams);
        linearLayout.addView(pill, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: app.hushmessenger.extension.CallRecording$$ExternalSyntheticLambda2
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                view.post(new Runnable() { // from class: app.hushmessenger.extension.CallRecording$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        CallRecording.place(view);
                    }
                });
            }
        });
        return linearLayout;
    }

    private static TextView makePill(Activity activity, String str, View.OnClickListener onClickListener) {
        float f = activity.getResources().getDisplayMetrics().density;
        TextView textView = new TextView(activity);
        textView.setTag(str);
        textView.setTextColor(-1);
        textView.setTextSize(13.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(17);
        textView.setMinHeight((int) (40.0f * f));
        int i = (int) (16.0f * f);
        textView.setPadding(i, 0, i, 0);
        textView.setElevation(f * 24.0f);
        textView.setOnClickListener(onClickListener);
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void place(View view) {
        View view2 = (View) view.getParent();
        if (view2 == null) {
            return;
        }
        Rect rect = new Rect();
        int[] iArr = new int[2];
        view2.getWindowVisibleDisplayFrame(rect);
        view2.getLocationOnScreen(iArr);
        int iMax = Math.max(0, (iArr[1] + view2.getHeight()) - rect.bottom) + ((int) (view.getResources().getDisplayMetrics().density * 112.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams.bottomMargin == iMax) {
            return;
        }
        layoutParams.bottomMargin = iMax;
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pauseTapped() throws PackageManager.NameNotFoundException {
        try {
            Session session2 = session;
            if (session2 == null) {
                return;
            }
            session2.pause(!session2.paused());
            refresh();
        } catch (RuntimeException e) {
            Settings.hookFailedPrivately(KEY, "Couldn't hold the recording", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tapped(Context context) throws PackageManager.NameNotFoundException {
        try {
            startedThisCall = true;
            if (session != null) {
                session.finishUp();
                return;
            }
            Context applicationContext = context.getApplicationContext();
            session = new Session(applicationContext, CallName.of(top == null ? null : top.findViewById(R.id.content)));
            session.start();
            showNotification(applicationContext);
            refresh();
        } catch (RuntimeException e) {
            Settings.hookFailedPrivately(KEY, "Couldn't start recording", e);
            session = null;
        }
    }

    private static void showNotification(Context context) throws PackageManager.NameNotFoundException {
        NotificationManager notificationManager;
        try {
            if ((Build.VERSION.SDK_INT < 33 || context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) && (notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class)) != null) {
                SettingsText settingsText = new SettingsText(context);
                notificationManager.createNotificationChannel(new NotificationChannel(CHANNEL, settingsText.get("call_recording_channel", new Object[0]), 2));
                String str = STOP_ACTION + String.valueOf(UUID.randomUUID());
                stopReceiver = new BroadcastReceiver() { // from class: app.hushmessenger.extension.CallRecording.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context2, Intent intent) {
                        if (CallRecording.session != null) {
                            CallRecording.session.finishUp();
                        }
                    }
                };
                IntentFilter intentFilter = new IntentFilter(str);
                if (Build.VERSION.SDK_INT >= 33) {
                    context.registerReceiver(stopReceiver, intentFilter, 4);
                } else {
                    context.registerReceiver(stopReceiver, intentFilter);
                }
                PendingIntent broadcast = PendingIntent.getBroadcast(context, NOTIFICATION, new Intent(str).setPackage(context.getPackageName()), 201326592);
                Icon iconDot = dot();
                notificationManager.notify(NOTIFICATION, new Notification.Builder(context, CHANNEL).setSmallIcon(iconDot).setContentTitle(settingsText.get("call_recording_on", new Object[0])).setOngoing(true).setUsesChronometer(true).setWhen(System.currentTimeMillis()).setShowWhen(true).addAction(new Notification.Action.Builder(iconDot, settingsText.get("call_recording_stop", new Object[0]), broadcast).build()).build());
            }
        } catch (RuntimeException e) {
            Settings.hookFailedPrivately(KEY, "Couldn't show the recording notification", e);
        }
    }

    private static Icon dot() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(LONGEST_NAME, LONGEST_NAME, Bitmap.Config.ARGB_8888);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        new Canvas(bitmapCreateBitmap).drawCircle(24.0f, 24.0f, 18.0f, paint);
        return Icon.createWithBitmap(bitmapCreateBitmap);
    }

    private static void hideNotification(Context context) {
        try {
            try {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                if (notificationManager != null) {
                    notificationManager.cancel(NOTIFICATION);
                }
                if (stopReceiver != null) {
                    context.unregisterReceiver(stopReceiver);
                }
            } catch (RuntimeException e) {
                Settings.hookFailedPrivately(KEY, "Couldn't take the recording notification down", e);
            }
        } finally {
            stopReceiver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void finished(Session session2, Context context, boolean z, boolean z2) throws PackageManager.NameNotFoundException {
        if (session == session2) {
            session = null;
        }
        hideNotification(context);
        refresh();
        if (z || z2) {
            SettingsText settingsText = new SettingsText(context);
            Toast.makeText(context, z2 ? settingsText.get("call_recording_failed", new Object[0]) : settingsText.get("call_recording_saved", SharedAudio.folder()), 1).show();
        }
    }

    static String name(Date date) {
        return name(date, null);
    }

    static String name(Date date, String str) {
        String strFileSafe = fileSafe(str);
        return "Call " + (strFileSafe.isEmpty() ? "" : "with " + strFileSafe + " ") + new SimpleDateFormat("yyyy-MM-dd HH.mm.ss", Locale.ROOT).format(date) + "." + CallRecordings.format().extension;
    }

    static String fileSafe(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int iCharCount = 0;
        while (true) {
            boolean z = true;
            if (iCharCount >= str.length()) {
                break;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            if (!Character.isISOControl(iCodePointAt) && Character.getType(iCodePointAt) != 16 && "/\\:*?\"<>|".indexOf(iCodePointAt) < 0) {
                z = false;
            }
            if (z || Character.isWhitespace(iCodePointAt)) {
                iCodePointAt = 32;
            }
            sb.appendCodePoint(iCodePointAt);
        }
        String string = sb.toString();
        while (string.contains("  ")) {
            string = string.replace("  ", " ");
        }
        String strTrim = string.trim();
        while (strTrim.startsWith(".")) {
            strTrim = strTrim.substring(1).trim();
        }
        if (strTrim.codePointCount(0, strTrim.length()) > LONGEST_NAME) {
            return strTrim.substring(0, strTrim.offsetByCodePoints(0, LONGEST_NAME)).trim();
        }
        return strTrim;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CallMix.Sink sink(Target target, String str, int i) throws PackageManager.NameNotFoundException, IOException {
        if (str.endsWith("." + VoiceMessages.Format.OGG.extension) && target.descriptor() != null) {
            try {
                return new CallOpus(target.descriptor(), i);
            } catch (IOException | RuntimeException e) {
                Settings.hookFailedPrivately(KEY, "Couldn't record this call as Opus", e);
            }
        }
        return new CallMix.Wav(target.channel(), i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class Session extends Thread {
        private final long began;
        private final Context context;
        private volatile long heldAt;
        private volatile long heldFor;
        CallMix mix;
        private final CountDownLatch stop;
        private final String with;

        Session(Context context, String str) {
            super("MessengerLMCallRecording");
            this.began = SystemClock.elapsedRealtime();
            this.stop = new CountDownLatch(1);
            setDaemon(true);
            this.context = context;
            this.with = str;
        }

        boolean paused() {
            return this.heldAt != 0;
        }

        void pause(boolean z) {
            if (z == paused()) {
                return;
            }
            if (z) {
                this.heldAt = SystemClock.elapsedRealtime();
            } else {
                this.heldFor += SystemClock.elapsedRealtime() - this.heldAt;
                this.heldAt = 0L;
            }
        }

        void finishUp() {
            this.stop.countDown();
        }

        private boolean stopped() {
            try {
                return this.stop.await(CallRecording.PUMP_MILLIS, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                return true;
            }
        }

        long elapsed() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            return ((jElapsedRealtime - this.began) - this.heldFor) - (this.heldAt != 0 ? jElapsedRealtime - this.heldAt : 0L);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x006b  */
        /* JADX WARN: Code duplicated, block: B:28:0x0078 A[Catch: RuntimeException -> 0x007c, IOException | RuntimeException -> 0x007e, PHI: r3 r5 r7
          0x0078: PHI (r3v7 boolean) = (r3v1 boolean), (r3v8 boolean) binds: [B:54:0x00a8, B:27:0x0076] A[DONT_GENERATE, DONT_INLINE]
          0x0078: PHI (r5v7 boolean) = (r5v6 boolean), (r5v14 boolean) binds: [B:54:0x00a8, B:27:0x0076] A[DONT_GENERATE, DONT_INLINE]
          0x0078: PHI (r7v5 app.hushmessenger.extension.CallRecording$Target) = (r7v4 app.hushmessenger.extension.CallRecording$Target), (r7v7 app.hushmessenger.extension.CallRecording$Target) binds: [B:54:0x00a8, B:27:0x0076] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #8 {IOException | RuntimeException -> 0x007e, blocks: (B:24:0x006d, B:26:0x0071, B:28:0x0078, B:51:0x009f, B:53:0x00a3), top: B:84:0x0015 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x00a3 A[Catch: RuntimeException -> 0x007c, IOException | RuntimeException -> 0x007e, TRY_LEAVE, TryCatch #8 {IOException | RuntimeException -> 0x007e, blocks: (B:24:0x006d, B:26:0x0071, B:28:0x0078, B:51:0x009f, B:53:0x00a3), top: B:84:0x0015 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x00ad A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:66:0x00d7 A[Catch: IOException | RuntimeException -> 0x00e2, IOException -> 0x00e4, TryCatch #9 {IOException | RuntimeException -> 0x00e2, blocks: (B:64:0x00d3, B:66:0x00d7, B:68:0x00de), top: B:82:0x00d3 }] */
        /* JADX WARN: Code duplicated, block: B:68:0x00de A[Catch: IOException | RuntimeException -> 0x00e2, IOException -> 0x00e4, TRY_LEAVE, TryCatch #9 {IOException | RuntimeException -> 0x00e2, blocks: (B:64:0x00d3, B:66:0x00d7, B:68:0x00de), top: B:82:0x00d3 }] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            Target targetOpen;
            Throwable e;
            String strName = CallRecording.name(new Date(), this.with);
            final boolean z = true;
            boolean z2 = false;
            final boolean zHeard = false;
            Target target = null;
            try {
                try {
                    try {
                        int iChannels = CallRecordings.channels();
                        targetOpen = CallRecording.store.open(this.context, strName);
                        try {
                            this.mix = new CallMix(CallRecording.sink(targetOpen, strName, iChannels), iChannels);
                            CallRecording.listening = this;
                            while (!this.mix.full() && !stopped()) {
                                try {
                                    this.mix.pump(elapsed());
                                } catch (Throwable th) {
                                    CallRecording.listening = null;
                                    throw th;
                                }
                            }
                            CallRecording.listening = null;
                            this.mix.finish(elapsed());
                            zHeard = this.mix.heard();
                            if (!zHeard) {
                                try {
                                    z = elapsed() >= CallRecording.NO_SOUND_MILLIS;
                                } catch (IOException e2) {
                                    e = e2;
                                    Settings.hookFailedPrivately(CallRecording.KEY, "Couldn't record a call", e);
                                    if (this.mix != null) {
                                        this.mix.release();
                                    }
                                    if (targetOpen != null) {
                                    }
                                    if (zHeard) {
                                        CallRecordings.saved(this.context, targetOpen.uri(), strName);
                                        CallRecordings.clean(this.context, System.currentTimeMillis());
                                    }
                                    CallRecording.MAIN.post(new Runnable() { // from class: app.hushmessenger.extension.CallRecording$Session$$ExternalSyntheticLambda0
                                        @Override // java.lang.Runnable
                                        public final void run() throws PackageManager.NameNotFoundException {
                                            this.f$0.m39lambda$0$apphushmessengerextensionCallRecording$Session(zHeard, z);
                                        }
                                    });
                                } catch (RuntimeException e3) {
                                    e = e3;
                                    Settings.hookFailedPrivately(CallRecording.KEY, "Couldn't record a call", e);
                                    if (this.mix != null) {
                                        this.mix.release();
                                    }
                                    if (targetOpen != null) {
                                    }
                                    if (zHeard) {
                                        CallRecordings.saved(this.context, targetOpen.uri(), strName);
                                        CallRecordings.clean(this.context, System.currentTimeMillis());
                                    }
                                    CallRecording.MAIN.post(new Runnable() { // from class: app.hushmessenger.extension.CallRecording$Session$$ExternalSyntheticLambda0
                                        @Override // java.lang.Runnable
                                        public final void run() throws PackageManager.NameNotFoundException {
                                            this.f$0.m39lambda$0$apphushmessengerextensionCallRecording$Session(zHeard, z);
                                        }
                                    });
                                }
                            }
                            if (this.mix != null) {
                                this.mix.release();
                            }
                            if (targetOpen != null) {
                                targetOpen.close(zHeard);
                            }
                        } catch (IOException e4) {
                            e = e4;
                            Throwable th2 = e;
                            zHeard = false;
                            e = th2;
                            Settings.hookFailedPrivately(CallRecording.KEY, "Couldn't record a call", e);
                            if (this.mix != null) {
                                this.mix.release();
                            }
                            if (targetOpen != null) {
                                targetOpen.close(zHeard);
                            }
                            if (zHeard) {
                                CallRecordings.saved(this.context, targetOpen.uri(), strName);
                                CallRecordings.clean(this.context, System.currentTimeMillis());
                            }
                            CallRecording.MAIN.post(new Runnable() { // from class: app.hushmessenger.extension.CallRecording$Session$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() throws PackageManager.NameNotFoundException {
                                    this.f$0.m39lambda$0$apphushmessengerextensionCallRecording$Session(zHeard, z);
                                }
                            });
                        } catch (RuntimeException e5) {
                            e = e5;
                            Throwable th3 = e;
                            zHeard = false;
                            e = th3;
                            Settings.hookFailedPrivately(CallRecording.KEY, "Couldn't record a call", e);
                            if (this.mix != null) {
                                this.mix.release();
                            }
                            if (targetOpen != null) {
                                targetOpen.close(zHeard);
                            }
                            if (zHeard) {
                                CallRecordings.saved(this.context, targetOpen.uri(), strName);
                                CallRecordings.clean(this.context, System.currentTimeMillis());
                            }
                            CallRecording.MAIN.post(new Runnable() { // from class: app.hushmessenger.extension.CallRecording$Session$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() throws PackageManager.NameNotFoundException {
                                    this.f$0.m39lambda$0$apphushmessengerextensionCallRecording$Session(zHeard, z);
                                }
                            });
                        } catch (Throwable th4) {
                            th = th4;
                            target = targetOpen;
                            try {
                                if (this.mix != null) {
                                    this.mix.release();
                                }
                                if (target != null) {
                                    target.close(z2);
                                }
                            } catch (IOException | RuntimeException e6) {
                                Settings.hookFailedPrivately(CallRecording.KEY, "Couldn't finish a call recording", e6);
                            }
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        z2 = false;
                    }
                } catch (IOException e7) {
                    e = e7;
                    targetOpen = null;
                    zHeard = false;
                    e = e;
                    Settings.hookFailedPrivately(CallRecording.KEY, "Couldn't record a call", e);
                    if (this.mix != null) {
                        this.mix.release();
                    }
                    if (targetOpen != null) {
                        targetOpen.close(zHeard);
                    }
                    if (zHeard) {
                        CallRecordings.saved(this.context, targetOpen.uri(), strName);
                        CallRecordings.clean(this.context, System.currentTimeMillis());
                    }
                    CallRecording.MAIN.post(new Runnable() { // from class: app.hushmessenger.extension.CallRecording$Session$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() throws PackageManager.NameNotFoundException {
                            this.f$0.m39lambda$0$apphushmessengerextensionCallRecording$Session(zHeard, z);
                        }
                    });
                } catch (RuntimeException e8) {
                    e = e8;
                    targetOpen = null;
                    zHeard = false;
                    e = e;
                    Settings.hookFailedPrivately(CallRecording.KEY, "Couldn't record a call", e);
                    if (this.mix != null) {
                        this.mix.release();
                    }
                    if (targetOpen != null) {
                        targetOpen.close(zHeard);
                    }
                    if (zHeard) {
                        CallRecordings.saved(this.context, targetOpen.uri(), strName);
                        CallRecordings.clean(this.context, System.currentTimeMillis());
                    }
                    CallRecording.MAIN.post(new Runnable() { // from class: app.hushmessenger.extension.CallRecording$Session$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() throws PackageManager.NameNotFoundException {
                            this.f$0.m39lambda$0$apphushmessengerextensionCallRecording$Session(zHeard, z);
                        }
                    });
                } catch (Throwable th6) {
                    th = th6;
                    if (this.mix != null) {
                        this.mix.release();
                    }
                    if (target != null) {
                        target.close(z2);
                    }
                    throw th;
                }
            } catch (IOException | RuntimeException e9) {
                Settings.hookFailedPrivately(CallRecording.KEY, "Couldn't finish a call recording", e9);
            }
            if (zHeard && targetOpen != null) {
                CallRecordings.saved(this.context, targetOpen.uri(), strName);
                CallRecordings.clean(this.context, System.currentTimeMillis());
            }
            CallRecording.MAIN.post(new Runnable() { // from class: app.hushmessenger.extension.CallRecording$Session$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    this.f$0.m39lambda$0$apphushmessengerextensionCallRecording$Session(zHeard, z);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-CallRecording$Session, reason: not valid java name */
        /* synthetic */ void m39lambda$0$apphushmessengerextensionCallRecording$Session(boolean z, boolean z2) throws PackageManager.NameNotFoundException {
            CallRecording.finished(this, this.context, z, z2);
        }
    }

    static final class Saving implements Store {
        Saving() {
        }

        @Override // app.hushmessenger.extension.CallRecording.Store
        public Target open(Context context, String str) throws PackageManager.NameNotFoundException, IOException {
            Uri uriFolder = CallRecordings.folder();
            if (uriFolder != null) {
                try {
                    return new PickedFolder(uriFolder).open(context, str);
                } catch (IOException | RuntimeException e) {
                    Settings.hookFailedPrivately(CallRecording.KEY, "Couldn't write to the folder picked", e);
                }
            }
            return new SharedAudio().open(context, str);
        }
    }

    static final class PickedFolder implements Store {
        private final Uri tree;

        PickedFolder(Uri uri) {
            this.tree = uri;
        }

        @Override // app.hushmessenger.extension.CallRecording.Store
        public Target open(Context context, String str) throws IOException {
            final ContentResolver contentResolver = context.getContentResolver();
            final Uri uriCreateDocument = DocumentsContract.createDocument(contentResolver, DocumentsContract.buildDocumentUriUsingTree(this.tree, DocumentsContract.getTreeDocumentId(this.tree)), CallRecordings.format().mime, str);
            if (uriCreateDocument == null) {
                throw new IOException("The folder picked made no file");
            }
            try {
                final ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uriCreateDocument, "rw");
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    throw new IOException("The folder picked gave no file");
                }
                final FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                return new Target() { // from class: app.hushmessenger.extension.CallRecording.PickedFolder.1
                    @Override // app.hushmessenger.extension.CallRecording.Target
                    public FileChannel channel() {
                        return fileOutputStream.getChannel();
                    }

                    @Override // app.hushmessenger.extension.CallRecording.Target
                    public void close(boolean z) throws IOException {
                        try {
                            fileOutputStream.close();
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } finally {
                            if (!z) {
                                PickedFolder.remove(contentResolver, uriCreateDocument);
                            }
                        }
                    }

                    @Override // app.hushmessenger.extension.CallRecording.Target
                    public Uri uri() {
                        return uriCreateDocument;
                    }

                    @Override // app.hushmessenger.extension.CallRecording.Target
                    public FileDescriptor descriptor() {
                        return parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                    }
                };
            } catch (IOException | RuntimeException e) {
                remove(contentResolver, uriCreateDocument);
                throw e;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void remove(ContentResolver contentResolver, Uri uri) {
            try {
                DocumentsContract.deleteDocument(contentResolver, uri);
            } catch (IOException | RuntimeException e) {
            }
        }
    }

    static final class SharedAudio implements Store {
        SharedAudio() {
        }

        static String folder() {
            return (Build.VERSION.SDK_INT >= 31 ? "Recordings/" : "Music/") + CallRecording.FOLDER;
        }

        @Override // app.hushmessenger.extension.CallRecording.Store
        public Target open(Context context, String str) throws IOException {
            final ContentResolver contentResolver = context.getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", CallRecordings.format().mime);
            contentValues.put("relative_path", folder());
            final Uri uriInsert = contentResolver.insert(VoiceMessages.SharedAudio.collection(), contentValues);
            if (uriInsert == null) {
                throw new IOException("MediaStore made no item");
            }
            try {
                final ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uriInsert, "rw");
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    throw new IOException("MediaStore gave no file");
                }
                final FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                return new Target() { // from class: app.hushmessenger.extension.CallRecording.SharedAudio.1
                    @Override // app.hushmessenger.extension.CallRecording.Target
                    public FileChannel channel() {
                        return fileOutputStream.getChannel();
                    }

                    @Override // app.hushmessenger.extension.CallRecording.Target
                    public void close(boolean z) throws IOException {
                        try {
                            fileOutputStream.close();
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } finally {
                            if (!z) {
                                contentResolver.delete(uriInsert, null, null);
                            }
                        }
                    }

                    @Override // app.hushmessenger.extension.CallRecording.Target
                    public Uri uri() {
                        return uriInsert;
                    }

                    @Override // app.hushmessenger.extension.CallRecording.Target
                    public FileDescriptor descriptor() {
                        return parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                    }
                };
            } catch (IOException | RuntimeException e) {
                contentResolver.delete(uriInsert, null, null);
                throw e;
            }
        }
    }
}
