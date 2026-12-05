package app.hushmessenger.extension;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class InstantGallery {
    static final String KEY = "instant_gallery";
    static final int MAX_EDGE = 2048;
    private static Thread armed;
    private static Thread cancelling;
    private static Press held;
    private static Bitmap pending;
    private static Thread replaying;
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    static Executor work = background();

    static final class Press {
        final Object callback;
        final Object frame;
        final String name;

        Press(Object obj, Object obj2, String str) {
            this.callback = obj;
            this.frame = obj2;
            this.name = str;
        }
    }

    private InstantGallery() {
    }

    private static Executor background() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: app.hushmessenger.extension.InstantGallery$$ExternalSyntheticLambda5
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return InstantGallery.lambda$0(runnable);
            }
        });
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static /* synthetic */ Thread lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMInstantGallery");
        thread.setDaemon(true);
        return thread;
    }

    static synchronized void resetForTests() {
        held = null;
        if (pending != null) {
            pending.recycle();
        }
        pending = null;
        cancelling = null;
        replaying = null;
        armed = null;
    }

    static synchronized boolean holding() {
        return held != null;
    }

    static synchronized boolean picked() {
        return pending != null;
    }

    public static int capture(Object obj, Object obj2, String str) throws PackageManager.NameNotFoundException {
        try {
            Thread threadCurrentThread = Thread.currentThread();
            synchronized (InstantGallery.class) {
                if (threadCurrentThread != replaying && threadCurrentThread != cancelling) {
                    if (!Settings.enabled(KEY)) {
                        drop();
                        return 0;
                    }
                    if (pending != null) {
                        armed = threadCurrentThread;
                        return 0;
                    }
                    final Press press = held;
                    held = null;
                    if (press != null) {
                        work.execute(new Runnable() { // from class: app.hushmessenger.extension.InstantGallery$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                InstantGallery.cancel(press);
                            }
                        });
                    }
                    Context context = Settings.appContext;
                    Intent intentScreenIntent = context == null ? null : screenIntent(context);
                    if (intentScreenIntent == null) {
                        say(context, "gallery_missing");
                        return 0;
                    }
                    synchronized (InstantGallery.class) {
                        held = new Press(obj, obj2, str);
                    }
                    try {
                        context.startActivity(intentScreenIntent.addFlags(268435456));
                        return 1;
                    } catch (ActivityNotFoundException | SecurityException e) {
                        synchronized (InstantGallery.class) {
                            held = null;
                        }
                        say(context, "gallery_missing");
                        return 0;
                    }
                }
                return 0;
            }
        } catch (RuntimeException e2) {
            synchronized (InstantGallery.class) {
                held = null;
                Settings.hookFailedPrivately(KEY, "Couldn't open the gallery for an Instant", e2);
                return 0;
            }
        }
    }

    public static Bitmap frame(Bitmap bitmap) throws PackageManager.NameNotFoundException {
        Thread threadCurrentThread = Thread.currentThread();
        synchronized (InstantGallery.class) {
            if (threadCurrentThread == cancelling) {
                throw new IllegalStateException("the gallery closed without a pick");
            }
            if (pending != null && (threadCurrentThread == replaying || threadCurrentThread == armed)) {
                Bitmap bitmap2 = pending;
                pending = null;
                armed = null;
                try {
                    return fitted(bitmap2, bitmap);
                } catch (RuntimeException e) {
                    Settings.hookFailedPrivately(KEY, "Couldn't fit the picked photo", e);
                    throw e;
                }
            }
            return bitmap;
        }
    }

    static Intent screenIntent(Context context) {
        String packageName;
        Intent className;
        ResolveInfo resolveInfoResolveActivity;
        if (pickIntent(context) == null || (resolveInfoResolveActivity = context.getPackageManager().resolveActivity((className = new Intent().setClassName((packageName = context.getPackageName()), InstantPickActivity.class.getName())), 0)) == null || resolveInfoResolveActivity.activityInfo == null || !packageName.equals(resolveInfoResolveActivity.activityInfo.packageName)) {
            return null;
        }
        return className;
    }

    static Intent pickIntent(Context context) {
        if (context == null) {
            return null;
        }
        PackageManager packageManager = context.getPackageManager();
        Intent type = new Intent("android.intent.action.PICK").setType("image/*");
        if (packageManager.resolveActivity(type, 65536) != null) {
            return type;
        }
        Intent intentAddCategory = new Intent("android.intent.action.GET_CONTENT").setType("image/*").addCategory("android.intent.category.OPENABLE");
        if (packageManager.resolveActivity(intentAddCategory, 65536) != null) {
            return intentAddCategory;
        }
        return null;
    }

    static void picked(final Context context, final Uri uri, final Runnable runnable) {
        work.execute(new Runnable() { // from class: app.hushmessenger.extension.InstantGallery$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                InstantGallery.lambda$2(runnable, context, uri);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:39:0x005c A[Catch: all -> 0x0051, TryCatch #1 {all -> 0x0051, blocks: (B:2:0x0000, B:3:0x0005, B:4:0x000e, B:17:0x002a, B:19:0x0033, B:22:0x0040, B:24:0x0045, B:29:0x0050, B:37:0x0058, B:39:0x005c, B:40:0x0064, B:42:0x0070, B:5:0x000f, B:8:0x0018, B:10:0x001c, B:11:0x0021, B:12:0x0023), top: B:47:0x0000, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0070 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #1 {all -> 0x0051, blocks: (B:2:0x0000, B:3:0x0005, B:4:0x000e, B:17:0x002a, B:19:0x0033, B:22:0x0040, B:24:0x0045, B:29:0x0050, B:37:0x0058, B:39:0x005c, B:40:0x0064, B:42:0x0070, B:5:0x000f, B:8:0x0018, B:10:0x001c, B:11:0x0021, B:12:0x0023), top: B:47:0x0000, inners: #3 }] */
    static /* synthetic */ void lambda$2(Runnable runnable, Context context, Uri uri) {
        Press pressTake;
        Press press;
        try {
            try {
                Bitmap bitmapDecode = decode(context, uri);
                boolean zWouldUse = Settings.wouldUse(KEY);
                synchronized (InstantGallery.class) {
                    press = held;
                    held = null;
                    if (press != null && zWouldUse) {
                        if (pending != null) {
                            pending.recycle();
                        }
                        pending = bitmapDecode;
                    }
                }
                if (press == null || !zWouldUse) {
                    bitmapDecode.recycle();
                    if (press != null) {
                        cancel(press);
                    }
                    MAIN.post(runnable);
                    return;
                }
                replay(press, false);
                if (picked()) {
                    say(context, "instant_gallery_shutter");
                }
                MAIN.post(runnable);
            } catch (Throwable th) {
                MAIN.post(runnable);
                throw th;
            }
        } catch (IOException e) {
            e = e;
            if (!(e instanceof IOException)) {
                Settings.hookFailedPrivately(KEY, "Couldn't read the picked photo", e);
            }
            say(context, "gallery_failed");
            pressTake = take();
            if (pressTake != null) {
                cancel(pressTake);
            }
            MAIN.post(runnable);
        } catch (OutOfMemoryError e2) {
            e = e2;
            if (!(e instanceof IOException)) {
                Settings.hookFailedPrivately(KEY, "Couldn't read the picked photo", e);
            }
            say(context, "gallery_failed");
            pressTake = take();
            if (pressTake != null) {
                cancel(pressTake);
            }
            MAIN.post(runnable);
        } catch (RuntimeException e3) {
            e = e3;
            if (!(e instanceof IOException)) {
                Settings.hookFailedPrivately(KEY, "Couldn't read the picked photo", e);
            }
            say(context, "gallery_failed");
            pressTake = take();
            if (pressTake != null) {
                cancel(pressTake);
            }
            MAIN.post(runnable);
        }
    }

    static void canceled() {
        final Press pressTake = take();
        if (pressTake != null) {
            work.execute(new Runnable() { // from class: app.hushmessenger.extension.InstantGallery$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    InstantGallery.cancel(pressTake);
                }
            });
        }
    }

    private static synchronized Press take() {
        Press press;
        press = held;
        held = null;
        return press;
    }

    private static void drop() {
        final Press press = held;
        held = null;
        if (pending != null) {
            pending.recycle();
        }
        pending = null;
        armed = null;
        if (press != null) {
            work.execute(new Runnable() { // from class: app.hushmessenger.extension.InstantGallery$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    InstantGallery.cancel(press);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cancel(Press press) {
        replay(press, true);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x005a A[Catch: all -> 0x0061, TRY_ENTER, TryCatch #0 {all -> 0x0061, blocks: (B:33:0x005a, B:35:0x005f, B:34:0x005d), top: B:68:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x005d A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:33:0x005a, B:35:0x005f, B:34:0x005d), top: B:68:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static void replay(Press press, boolean z) {
        Thread threadCurrentThread = Thread.currentThread();
        synchronized (InstantGallery.class) {
            try {
                if (z) {
                    cancelling = threadCurrentThread;
                } else {
                    replaying = threadCurrentThread;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            try {
                Method methodCallbackMethod = callbackMethod(press.callback.getClass(), press.name, press.frame);
                if (methodCallbackMethod == null) {
                    throw new IllegalStateException("the shutter's callback is gone");
                }
                methodCallbackMethod.setAccessible(true);
                methodCallbackMethod.invoke(press.callback, press.frame);
                synchronized (InstantGallery.class) {
                    try {
                        if (z) {
                            cancelling = null;
                        } else {
                            replaying = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                synchronized (InstantGallery.class) {
                    try {
                        if (z) {
                            cancelling = null;
                        } else {
                            replaying = null;
                        }
                        throw th3;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            InvocationTargetException cause2 = e;
            if (cause != null) {
                cause2 = e.getCause();
            }
            Settings.hookFailedPrivately(KEY, "The Instant didn't go out", cause2);
            synchronized (InstantGallery.class) {
                try {
                    if (z) {
                        cancelling = null;
                    } else {
                        replaying = null;
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        } catch (ReflectiveOperationException e2) {
            e = e2;
            Settings.hookFailedPrivately(KEY, "Couldn't run the shutter again", e);
            synchronized (InstantGallery.class) {
                try {
                    if (z) {
                        cancelling = null;
                    } else {
                        replaying = null;
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
        } catch (RuntimeException e3) {
            e = e3;
            Settings.hookFailedPrivately(KEY, "Couldn't run the shutter again", e);
            synchronized (InstantGallery.class) {
                if (z) {
                    cancelling = null;
                } else {
                    replaying = null;
                }
            }
        }
    }

    static Method callbackMethod(Class<?> cls, String str, Object obj) {
        while (cls != null) {
            for (Method method : cls.getDeclaredMethods()) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (method.getName().equals(str) && parameterTypes.length == 1 && method.getReturnType() == Void.TYPE && !Modifier.isStatic(method.getModifiers()) && (obj == null || parameterTypes[0].isInstance(obj))) {
                    return method;
                }
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    static Bitmap decode(Context context, Uri uri) throws Throwable {
        Throwable th;
        BitmapFactory.Options options = new BitmapFactory.Options();
        int attributeInt = 1;
        options.inJustDecodeBounds = true;
        Throwable th2 = null;
        try {
            InputStream inputStreamOpen = open(context, uri);
            try {
                BitmapFactory.decodeStream(inputStreamOpen, null, options);
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                if (options.outWidth <= 0 || options.outHeight <= 0) {
                    throw new IOException("not a picture");
                }
                if (((long) options.outWidth) * ((long) options.outHeight) > 64000000) {
                    throw new IOException("too many pixels");
                }
                try {
                    InputStream inputStreamOpen2 = open(context, uri);
                    try {
                        attributeInt = new ExifInterface(inputStreamOpen2).getAttributeInt("Orientation", 1);
                        if (inputStreamOpen2 != null) {
                            inputStreamOpen2.close();
                        }
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = AutoReplyPicture.sample(options.outWidth, options.outHeight, MAX_EDGE);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        try {
                            InputStream inputStreamOpen3 = open(context, uri);
                            try {
                                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen3, null, options2);
                                if (inputStreamOpen3 != null) {
                                    inputStreamOpen3.close();
                                }
                                if (bitmapDecodeStream == null) {
                                    throw new IOException("not a picture");
                                }
                                Bitmap bitmapUpright = AutoReplyPicture.upright(bitmapDecodeStream, attributeInt);
                                if (bitmapUpright != bitmapDecodeStream) {
                                    bitmapDecodeStream.recycle();
                                }
                                return bitmapUpright;
                            } catch (Throwable th3) {
                                if (inputStreamOpen3 != null) {
                                    inputStreamOpen3.close();
                                }
                                throw th3;
                            }
                        } catch (Throwable th4) {
                            if (0 == 0) {
                                throw th4;
                            }
                            if (null != th4) {
                                th2.addSuppressed(th4);
                            }
                            throw null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        if (inputStreamOpen2 != null) {
                            try {
                                inputStreamOpen2.close();
                            } catch (Throwable th6) {
                                th = th6;
                                if (th == null) {
                                    throw th;
                                }
                                if (th != th) {
                                    try {
                                        th.addSuppressed(th);
                                    } catch (IOException e) {
                                    } catch (RuntimeException e2) {
                                    }
                                }
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    th = null;
                }
            } catch (Throwable th8) {
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                throw th8;
            }
        } catch (Throwable th9) {
            if (0 == 0) {
                throw th9;
            }
            if (null != th9) {
                th2.addSuppressed(th9);
            }
            throw null;
        }
    }

    private static InputStream open(Context context, Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            throw new IOException("the photo can't be opened");
        }
        return inputStreamOpenInputStream;
    }

    static Bitmap fitted(Bitmap bitmap, Bitmap bitmap2) {
        Rect rect;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (bitmap2 != null && !bitmap2.isRecycled() && bitmap2.getWidth() > 0 && bitmap2.getHeight() > 0) {
            width = bitmap2.getWidth();
            height = bitmap2.getHeight();
        }
        int iMax = Math.max(width, height);
        if (iMax > MAX_EDGE) {
            float f = iMax;
            width = Math.max(1, Math.round((width * 2048.0f) / f));
            height = Math.max(1, Math.round((height * 2048.0f) / f));
        }
        long j = height;
        long j2 = width;
        if (((long) bitmap.getWidth()) * j > ((long) bitmap.getHeight()) * j2) {
            int height2 = (int) ((((long) bitmap.getHeight()) * j2) / j);
            rect = new Rect((bitmap.getWidth() - height2) / 2, 0, ((bitmap.getWidth() - height2) / 2) + height2, bitmap.getHeight());
        } else {
            int width2 = (int) ((((long) bitmap.getWidth()) * j) / j2);
            rect = new Rect(0, (bitmap.getHeight() - width2) / 2, bitmap.getWidth(), ((bitmap.getHeight() - width2) / 2) + width2);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, rect, new Rect(0, 0, width, height), new Paint(2));
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    private static void say(final Context context, final String str) {
        if (context == null) {
            return;
        }
        MAIN.post(new Runnable() { // from class: app.hushmessenger.extension.InstantGallery$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                Toast.makeText(context2, new SettingsText(context2).get(str, new Object[0]), 1).show();
            }
        });
    }
}
