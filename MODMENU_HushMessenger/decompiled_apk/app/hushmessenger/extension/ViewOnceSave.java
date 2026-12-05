package app.hushmessenger.extension;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class ViewOnceSave {
    static final String FOLDER = "Messenger";
    static final int HASH_CHARS = 12;
    static final String KEY = "save_view_once";
    static final int MARGIN_DP = 24;
    static final int PILL_CORNER_DP = 20;
    static final int PILL_SIDE_DP = 18;
    static final int PILL_TOP_DP = 10;
    static final String TAG = "hush_view_once_save";
    static volatile Shot shot = new Shot() { // from class: app.hushmessenger.extension.ViewOnceSave$$ExternalSyntheticLambda8
        @Override // app.hushmessenger.extension.ViewOnceSave.Shot
        public final void of(Window window, ViewOnceSave.Taken taken) {
            ViewOnceSave.capture(window, taken);
        }
    };
    static volatile Gallery gallery = new SharedPictures();
    static Executor writes = worker();

    interface Gallery {
        void add(Context context, String str, Bitmap bitmap) throws IOException;
    }

    interface Shot {
        void of(Window window, Taken taken);
    }

    interface Taken {
        void shot(Bitmap bitmap);
    }

    private ViewOnceSave() {
    }

    static boolean wanted() {
        SharedPreferences sharedPreferences = Settings.preferences;
        return sharedPreferences != null && Build.VERSION.SDK_INT >= 29 && Settings.running() && Settings.allowScreenshot() && sharedPreferences.getBoolean(KEY, false);
    }

    static void offer(final Window window) {
        if (window == null) {
            return;
        }
        try {
            if (!wanted()) {
                return;
            }
            View viewPeekDecorView = window.peekDecorView();
            if (viewPeekDecorView instanceof ViewGroup) {
                final ViewGroup viewGroup = (ViewGroup) viewPeekDecorView;
                if (viewGroup.findViewWithTag(TAG) != null) {
                    return;
                }
                viewGroup.post(new Runnable() { // from class: app.hushmessenger.extension.ViewOnceSave$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() throws PackageManager.NameNotFoundException {
                        ViewOnceSave.add(window, viewGroup);
                    }
                });
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't offer a Save button on view-once media", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void add(final Window window, ViewGroup viewGroup) throws PackageManager.NameNotFoundException {
        try {
            if (viewGroup.findViewWithTag(TAG) == null && wanted()) {
                Context context = viewGroup.getContext();
                float fDensity = density(context);
                final TextView textView = new TextView(context);
                textView.setTag(TAG);
                textView.setText(new SettingsText(context).get("save_view_once_button", new Object[0]));
                textView.setTextSize(15.0f);
                textView.setTextColor(-1);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(20.0f * fDensity);
                gradientDrawable.setColor(MaterialYouTheme.fds(-16089857));
                gradientDrawable.setStroke(Math.max(1, (int) fDensity), 1442840575);
                textView.setBackground(gradientDrawable);
                int i = (int) (18.0f * fDensity);
                int i2 = (int) (10.0f * fDensity);
                textView.setPadding(i, i2, i, i2);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388693);
                int i3 = (int) (fDensity * 24.0f);
                layoutParams.setMargins(i3, i3, i3, i3);
                textView.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ViewOnceSave$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws PackageManager.NameNotFoundException {
                        ViewOnceSave.save(window, textView);
                    }
                });
                viewGroup.addView(textView, layoutParams);
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't add a Save button on view-once media", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void save(final Window window, final View view) throws PackageManager.NameNotFoundException {
        try {
            view.setEnabled(false);
            view.setVisibility(4);
            view.post(new Runnable() { // from class: app.hushmessenger.extension.ViewOnceSave$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    ViewOnceSave.lambda$3(window, view);
                }
            });
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't save a view-once picture", th);
        }
    }

    static /* synthetic */ void lambda$3(Window window, final View view) throws PackageManager.NameNotFoundException {
        try {
            shot.of(window, new Taken() { // from class: app.hushmessenger.extension.ViewOnceSave$$ExternalSyntheticLambda3
                @Override // app.hushmessenger.extension.ViewOnceSave.Taken
                public final void shot(Bitmap bitmap) {
                    ViewOnceSave.back(view, bitmap);
                }
            });
        } catch (Throwable th) {
            back(view, null);
            Settings.hookFailedPrivately(KEY, "Can't copy a view-once picture", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void back(View view, final Bitmap bitmap) {
        view.setVisibility(0);
        view.setEnabled(true);
        final Context context = view.getContext();
        if (bitmap == null) {
            said(context, "save_view_once_failed", null);
        } else {
            writes.execute(new Runnable() { // from class: app.hushmessenger.extension.ViewOnceSave$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    ViewOnceSave.keep(context, bitmap);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void keep(Context context, Bitmap bitmap) throws PackageManager.NameNotFoundException {
        boolean z;
        String strFolder = SharedPictures.folder();
        try {
            gallery.add(context, name(hash(bitmap), new Date()), bitmap);
            z = true;
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't write a view-once picture", th);
            z = false;
        }
        String str = z ? "save_view_once_saved" : "save_view_once_failed";
        if (!z) {
            strFolder = null;
        }
        said(context, str, strFolder);
    }

    private static void said(final Context context, final String str, final String str2) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: app.hushmessenger.extension.ViewOnceSave$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ViewOnceSave.lambda$6(context, str2, str);
            }
        });
    }

    static /* synthetic */ void lambda$6(Context context, String str, String str2) {
        try {
            SettingsText settingsText = new SettingsText(context);
            Toast.makeText(context, str == null ? settingsText.get(str2, new Object[0]) : settingsText.get(str2, str), 1).show();
        } catch (Throwable th) {
        }
    }

    static String name(String str, Date date) {
        return "View once " + new SimpleDateFormat("yyyy-MM-dd HH.mm.ss", Locale.ROOT).format(date) + " " + str + ".png";
    }

    static String hash(Bitmap bitmap) throws Exception {
        int width = bitmap.getWidth() * bitmap.getHeight();
        int[] iArr = new int[width];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        for (int i = 0; i < width; i++) {
            int i2 = iArr[i];
            messageDigest.update(new byte[]{(byte) (i2 >> MARGIN_DP), (byte) (i2 >> 16), (byte) (i2 >> 8), (byte) i2});
        }
        StringBuilder sb = new StringBuilder();
        byte[] bArrDigest = messageDigest.digest();
        for (byte b : bArrDigest) {
            sb.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b & 255)));
        }
        return sb.substring(0, HASH_CHARS);
    }

    static void capture(Window window, final Taken taken) {
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null || viewPeekDecorView.getWidth() <= 0 || viewPeekDecorView.getHeight() <= 0) {
            taken.shot(null);
        } else {
            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(viewPeekDecorView.getWidth(), viewPeekDecorView.getHeight(), Bitmap.Config.ARGB_8888);
            PixelCopy.request(window, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: app.hushmessenger.extension.ViewOnceSave$$ExternalSyntheticLambda7
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i) {
                    ViewOnceSave.lambda$7(taken, bitmapCreateBitmap, i);
                }
            }, new Handler(Looper.getMainLooper()));
        }
    }

    static /* synthetic */ void lambda$7(Taken taken, Bitmap bitmap, int i) {
        if (i != 0) {
            bitmap = null;
        }
        taken.shot(bitmap);
    }

    static float density(Context context) {
        if (context == null) {
            return 1.0f;
        }
        float f = context.getResources().getDisplayMetrics().density;
        if (f <= 0.0f) {
            return 1.0f;
        }
        return f;
    }

    static final class SharedPictures implements Gallery {
        SharedPictures() {
        }

        static String folder() {
            return "Pictures/Messenger";
        }

        @Override // app.hushmessenger.extension.ViewOnceSave.Gallery
        public void add(Context context, String str, Bitmap bitmap) throws Throwable {
            Throwable th;
            ContentResolver contentResolver = context.getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", "image/png");
            contentValues.put("relative_path", folder());
            contentValues.put("is_pending", (Integer) 1);
            Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.getContentUri("external_primary"), contentValues);
            if (uriInsert == null) {
                throw new IOException("MediaStore made no item");
            }
            try {
                try {
                    OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                    try {
                        if (outputStreamOpenOutputStream == null) {
                            throw new IOException("MediaStore gave no stream");
                        }
                        if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamOpenOutputStream)) {
                            throw new IOException("The picture wouldn't compress");
                        }
                        if (outputStreamOpenOutputStream != null) {
                            outputStreamOpenOutputStream.close();
                        }
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("is_pending", (Integer) 0);
                        contentResolver.update(uriInsert, contentValues2, null, null);
                        return;
                    } catch (Throwable th2) {
                        if (outputStreamOpenOutputStream != null) {
                            try {
                                outputStreamOpenOutputStream.close();
                            } catch (Throwable th3) {
                                th = th2;
                                th = th3;
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th = null;
                }
                if (th == null) {
                    throw th;
                }
                if (th != th) {
                    th.addSuppressed(th);
                }
                throw th;
            } catch (Throwable th5) {
                contentResolver.delete(uriInsert, null, null);
                throw th5;
            }
        }
    }

    private static Executor worker() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new ArrayBlockingQueue(4), new ThreadFactory() { // from class: app.hushmessenger.extension.ViewOnceSave$$ExternalSyntheticLambda5
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ViewOnceSave.lambda$8(runnable);
            }
        });
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static /* synthetic */ Thread lambda$8(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMViewOnceSave");
        thread.setDaemon(true);
        return thread;
    }
}
