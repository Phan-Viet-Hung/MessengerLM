package app.hushmessenger.extension;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.BooleanSupplier;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class AutoReplyPicture {
    static final long BITMAP_BUDGET = 67108864;
    static final long BUILD_SECONDS = 20;
    static final long DEADLINE_MS = 30000;
    static final String DIRECTORY = "hush-auto-reply";
    static final int MAX_EDGE = 2048;
    static final long MAX_SOURCE_BYTES = 33554432;
    static final long MAX_SOURCE_PIXELS = 64000000;
    private static final String PARTIAL = ".part";
    static final int PENDING = 2;
    static final int QUALITY = 90;
    static final long SEND_SECONDS = 10;
    static final long STALE_PARTIAL_MS = 600000;
    static final int WORKERS = 2;
    private static long nextPictureName;
    private static long reserved;
    private static final Pattern NAME = Pattern.compile("PIC_\\d{1,19}\\.jpg");
    static Executor copies = pool();
    private static final Object budget = new Object();
    static volatile Sender sender = new Sender() { // from class: app.hushmessenger.extension.AutoReplyPicture$$ExternalSyntheticLambda2
        @Override // app.hushmessenger.extension.AutoReplyPicture.Sender
        public final String send(Context context, String str, Uri uri, BooleanSupplier booleanSupplier) {
            return AutoReplyPicture.throughMessenger(context, str, uri, booleanSupplier);
        }
    };
    static volatile Messenger messenger = new Messenger() { // from class: app.hushmessenger.extension.AutoReplyPicture.1
        @Override // app.hushmessenger.extension.AutoReplyPicture.Messenger
        public Object build(Context context, String str, Uri uri) {
            return Settings.autoReplyPictureMessages(context, str, uri);
        }

        @Override // app.hushmessenger.extension.AutoReplyPicture.Messenger
        public Object send(Object obj) {
            return Settings.autoReplySendMessage(obj);
        }
    };
    static volatile BooleanSupplier bridge = new BooleanSupplier() { // from class: app.hushmessenger.extension.AutoReplyPicture$$ExternalSyntheticLambda3
        @Override // java.util.function.BooleanSupplier
        public final boolean getAsBoolean() {
            return Settings.autoReplyPictures();
        }
    };

    interface Messenger {
        Object build(Context context, String str, Uri uri);

        Object send(Object obj);
    }

    interface Sender {
        String send(Context context, String str, Uri uri, BooleanSupplier booleanSupplier);
    }

    private AutoReplyPicture() {
    }

    static boolean supported() {
        return Settings.preview || bridge.getAsBoolean();
    }

    static boolean validName(String str) {
        return str != null && NAME.matcher(str).matches();
    }

    static File directory(Context context) {
        return new File(context.getFilesDir(), DIRECTORY);
    }

    static File fileFor(Context context, String str) {
        if (validName(str)) {
            return new File(directory(context), str);
        }
        return null;
    }

    static String send(Context context, String str, String str2, BooleanSupplier booleanSupplier) {
        File fileFileFor = fileFor(context, str2);
        if (fileFileFor == null) {
            return "the picture's name isn't one this app wrote";
        }
        if (!fileFileFor.isFile()) {
            return "the picture file is gone";
        }
        if (!bridge.getAsBoolean()) {
            return "this Messenger's media send didn't match";
        }
        try {
            return sender.send(context, str, Uri.fromFile(fileFileFor), booleanSupplier);
        } catch (Throwable th) {
            return "sending failed with " + th.getClass().getName();
        }
    }

    static String throughMessenger(Context context, String str, Uri uri, BooleanSupplier booleanSupplier) {
        Object objBuild = messenger.build(context, str, uri);
        if (!(objBuild instanceof Future)) {
            return "Messenger didn't build the picture message";
        }
        try {
            Object obj = ((Future) objBuild).get(BUILD_SECONDS, TimeUnit.SECONDS);
            if (!(obj instanceof Iterable)) {
                return "Messenger built no picture message";
            }
            int i = 0;
            for (Object obj2 : (Iterable) obj) {
                if (obj2 != null) {
                    if (!booleanSupplier.getAsBoolean()) {
                        return "the auto reply changed or went off before the picture went";
                    }
                    Object objSend = messenger.send(obj2);
                    if (objSend == null) {
                        return "Messenger didn't take the picture message";
                    }
                    i++;
                    if (objSend instanceof Future) {
                        try {
                            ((Future) objSend).get(SEND_SECONDS, TimeUnit.SECONDS);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return "stopped while sending the picture";
                        } catch (ExecutionException e2) {
                            return "sending the picture failed with " + className(e2.getCause());
                        } catch (TimeoutException e3) {
                            Log.w("MessengerLM", "auto_reply: the picture is still sending");
                        }
                    }
                }
            }
            if (i == 0) {
                return "Messenger built no picture message";
            }
            return null;
        } catch (InterruptedException e4) {
            Thread.currentThread().interrupt();
            return "stopped while building the picture message";
        } catch (ExecutionException e5) {
            return "building the picture message failed with " + className(e5.getCause());
        } catch (TimeoutException e6) {
            return "building the picture message took too long";
        }
    }

    private static String className(Throwable th) {
        return th == null ? "nothing" : th.getClass().getName();
    }

    private static ThreadPoolExecutor pool() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(2), new ThreadFactory() { // from class: app.hushmessenger.extension.AutoReplyPicture$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return AutoReplyPicture.lambda$2(runnable);
            }
        }, new ThreadPoolExecutor.AbortPolicy());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static /* synthetic */ Thread lambda$2(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMAutoReplyPicture");
        thread.setDaemon(true);
        return thread;
    }

    static final class Failure extends IOException {
        final Kind kind;

        enum Kind {
            UNREADABLE,
            TOO_BIG,
            TOO_SLOW,
            CANCELLED;

            /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
            public static Kind[] valuesCustom() {
                Kind[] kindArrValuesCustom = values();
                int length = kindArrValuesCustom.length;
                Kind[] kindArr = new Kind[length];
                System.arraycopy(kindArrValuesCustom, 0, kindArr, 0, length);
                return kindArr;
            }
        }

        Failure(Kind kind, String str) {
            super(str);
            this.kind = kind;
        }
    }

    static final class Import {
        private volatile boolean cancelled;
        private final long deadline;
        private volatile InputStream reading;
        private volatile FutureTask<?> task;

        Import() {
            this(AutoReplyPicture.DEADLINE_MS);
        }

        Import(long j) {
            this.deadline = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(j);
        }

        boolean cancelled() {
            return this.cancelled;
        }

        void cancel() {
            this.cancelled = true;
            FutureTask<?> futureTask = this.task;
            if (futureTask != null) {
                futureTask.cancel(true);
                if (AutoReplyPicture.copies instanceof ThreadPoolExecutor) {
                    ((ThreadPoolExecutor) AutoReplyPicture.copies).remove(futureTask);
                }
            }
            final InputStream inputStream = this.reading;
            if (inputStream != null) {
                Thread thread = new Thread(new Runnable() { // from class: app.hushmessenger.extension.AutoReplyPicture$Import$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        inputStream.close();
                    }
                }, "MessengerLMAutoReplyPictureClose");
                thread.setDaemon(true);
                thread.start();
            }
        }

        void check() throws Failure {
            if (this.cancelled || Thread.currentThread().isInterrupted()) {
                throw new Failure(Failure.Kind.CANCELLED, "the pick changed");
            }
            if (System.nanoTime() - this.deadline > 0) {
                throw new Failure(Failure.Kind.TOO_SLOW, "the picture took too long");
            }
        }
    }

    static void submit(Import r2, Runnable runnable) {
        FutureTask futureTask = new FutureTask(runnable, null);
        r2.task = futureTask;
        copies.execute(futureTask);
    }

    static String copy(Context context, Uri uri) throws IOException {
        return copy(context, uri, new Import());
    }

    static String copy(Context context, Uri uri, Import r12) throws Throwable {
        int attributeInt;
        File fileDirectory = directory(context);
        if (!fileDirectory.mkdirs() && !fileDirectory.isDirectory()) {
            throw new IOException("can't make the picture folder");
        }
        File fileSnapshot = snapshot(context.getContentResolver(), uri, fileDirectory, r12);
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            decode(fileSnapshot, options);
            if (options.outWidth <= 0 || options.outHeight <= 0) {
                throw new Failure(Failure.Kind.UNREADABLE, "not a picture");
            }
            if (Math.multiplyExact(options.outWidth, (long) options.outHeight) <= MAX_SOURCE_PIXELS) {
                try {
                    attributeInt = new ExifInterface(fileSnapshot.getPath()).getAttributeInt("Orientation", 1);
                } catch (IOException | RuntimeException e) {
                    attributeInt = 1;
                }
                int i = 8;
                boolean z = attributeInt >= 2 && attributeInt <= 8;
                if (options.outConfig != Bitmap.Config.RGBA_F16) {
                    i = 4;
                }
                int iFittingSample = fittingSample(options.outWidth, options.outHeight, i, z);
                long jBitmapBytes = bitmapBytes(options.outWidth, options.outHeight, iFittingSample, i, z);
                r12.check();
                reserve(jBitmapBytes, r12);
                try {
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inSampleSize = iFittingSample;
                    options2.inMutable = true;
                    Bitmap bitmapDecode = decode(fileSnapshot, options2);
                    if (bitmapDecode == null) {
                        throw new Failure(Failure.Kind.UNREADABLE, "not a picture");
                    }
                    Bitmap bitmapUpright = null;
                    try {
                        r12.check();
                        bitmapUpright = upright(bitmapDecode, attributeInt);
                        r12.check();
                        String strWrite = write(fileDirectory, bitmapUpright);
                        if (bitmapUpright != null && bitmapUpright != bitmapDecode) {
                            bitmapUpright.recycle();
                        }
                        bitmapDecode.recycle();
                        release(jBitmapBytes);
                        if (fileSnapshot.exists() && !fileSnapshot.delete()) {
                            Log.w("MessengerLM", "auto_reply: a picked picture's snapshot stayed behind");
                        }
                        return strWrite;
                    } catch (Throwable th) {
                        if (bitmapUpright != null && bitmapUpright != bitmapDecode) {
                            bitmapUpright.recycle();
                        }
                        bitmapDecode.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    release(jBitmapBytes);
                    throw th2;
                }
            }
            throw new Failure(Failure.Kind.TOO_BIG, "the picture has too many pixels");
        } catch (Throwable th3) {
            if (fileSnapshot.exists() && !fileSnapshot.delete()) {
                Log.w("MessengerLM", "auto_reply: a picked picture's snapshot stayed behind");
            }
            throw th3;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x007f */
    /* JADX WARN: Code duplicated, block: B:43:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:66:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.io.File snapshot(android.content.ContentResolver r8, android.net.Uri r9, java.io.File r10, app.hushmessenger.extension.AutoReplyPicture.Import r11) throws java.lang.Throwable {
        /*
            r11.check()
            java.lang.String r0 = "PIC_"
            java.lang.String r1 = ".part"
            java.io.File r10 = java.io.File.createTempFile(r0, r1, r10)
            r0 = 0
            r1 = 0
            java.io.InputStream r8 = open(r8, r9)     // Catch: java.lang.Throwable -> L74
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L5d
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L5d
            app.hushmessenger.extension.AutoReplyPicture.Import.m0$$Nest$fputreading(r11, r8)     // Catch: java.lang.Throwable -> L56
            r11.check()     // Catch: java.lang.Throwable -> L56
            r2 = 65536(0x10000, float:9.1835E-41)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L56
            r3 = 0
        L24:
            int r5 = r8.read(r2)     // Catch: java.lang.Throwable -> L56
            r6 = -1
            if (r5 != r6) goto L3b
        L2d:
            r0 = 1
            r9.close()     // Catch: java.lang.Throwable -> L5d
            if (r8 == 0) goto L36
            r8.close()     // Catch: java.lang.Throwable -> L74
        L36:
            app.hushmessenger.extension.AutoReplyPicture.Import.m0$$Nest$fputreading(r11, r1)
            return r10
        L3b:
            r11.check()     // Catch: java.lang.Throwable -> L56
            long r6 = (long) r5     // Catch: java.lang.Throwable -> L56
            long r3 = r3 + r6
            r6 = 33554432(0x2000000, double:1.6578092E-316)
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 > 0) goto L4b
            r9.write(r2, r0, r5)     // Catch: java.lang.Throwable -> L56
            goto L24
        L4b:
            app.hushmessenger.extension.AutoReplyPicture$Failure r2 = new app.hushmessenger.extension.AutoReplyPicture$Failure     // Catch: java.lang.Throwable -> L56
            app.hushmessenger.extension.AutoReplyPicture$Failure$Kind r3 = app.hushmessenger.extension.AutoReplyPicture.Failure.Kind.TOO_BIG     // Catch: java.lang.Throwable -> L56
            java.lang.String r4 = "the picture is over the size limit"
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L56
            throw r2     // Catch: java.lang.Throwable -> L56
        L56:
            r2 = move-exception
            r9.close()     // Catch: java.lang.Throwable -> L5b
            throw r2     // Catch: java.lang.Throwable -> L5b
        L5b:
            r9 = move-exception
            goto L5f
        L5d:
            r9 = move-exception
            r2 = r1
        L5f:
            if (r2 != 0) goto L62
            goto L6b
        L62:
            if (r2 == r9) goto L6a
            r2.addSuppressed(r9)     // Catch: java.lang.Throwable -> L68
            goto L6a
        L68:
            r8 = move-exception
            goto L76
        L6a:
            r9 = r2
        L6b:
            if (r8 == 0) goto L70
            r8.close()     // Catch: java.lang.Throwable -> L71
        L70:
            throw r9     // Catch: java.lang.Throwable -> L71
        L71:
            r8 = move-exception
            r2 = r9
            goto L76
        L74:
            r8 = move-exception
            r2 = r1
        L76:
            if (r2 == 0) goto L7e
            if (r2 == r8) goto L7d
            r2.addSuppressed(r8)     // Catch: java.lang.Throwable -> L7f java.io.IOException -> L81
        L7d:
            r8 = r2
        L7e:
            throw r8     // Catch: java.lang.Throwable -> L7f java.io.IOException -> L81
        L7f:
            r8 = move-exception
            goto L86
        L81:
            r8 = move-exception
            r11.check()     // Catch: java.lang.Throwable -> L7f
            throw r8     // Catch: java.lang.Throwable -> L7f
        L86:
            app.hushmessenger.extension.AutoReplyPicture.Import.m0$$Nest$fputreading(r11, r1)
            if (r0 != 0) goto L9f
            boolean r9 = r10.exists()
            if (r9 == 0) goto L9f
            boolean r9 = r10.delete()
            if (r9 != 0) goto L9f
            java.lang.String r9 = "MessengerLM"
            java.lang.String r10 = "auto_reply: a picked picture's snapshot stayed behind"
            android.util.Log.w(r9, r10)
        L9f:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: app.hushmessenger.extension.AutoReplyPicture.snapshot(android.content.ContentResolver, android.net.Uri, java.io.File, app.hushmessenger.extension.AutoReplyPicture$Import):java.io.File");
    }

    private static String write(File file, Bitmap bitmap) throws IOException {
        onWhite(bitmap);
        File fileCreateTempFile = File.createTempFile("PIC_", PARTIAL, file);
        Throwable th = null;
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    if (!bitmap.compress(Bitmap.CompressFormat.JPEG, QUALITY, fileOutputStream)) {
                        throw new IOException("can't write the picture");
                    }
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    File fileFreshName = freshName(file);
                    if (!fileCreateTempFile.renameTo(fileFreshName)) {
                        throw new IOException("can't save the picture");
                    }
                    String name = fileFreshName.getName();
                    if (fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                        Log.w("MessengerLM", "auto_reply: a half-copied picture stayed behind");
                    }
                    return name;
                } catch (Throwable th2) {
                    fileOutputStream.close();
                    throw th2;
                }
            } catch (Throwable th3) {
                if (0 == 0) {
                    throw th3;
                }
                if (null != th3) {
                    th.addSuppressed(th3);
                }
                throw null;
            }
        } catch (Throwable th4) {
            if (fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                Log.w("MessengerLM", "auto_reply: a half-copied picture stayed behind");
            }
            throw th4;
        }
    }

    static long bitmapBytes(int i, int i2, int i3, int i4, boolean z) {
        long j = i3;
        long j2 = ((((long) i) + j) - 1) / j;
        long j3 = ((((long) i2) + j) - 1) / j;
        long jMultiplyExact = Math.multiplyExact(Math.multiplyExact(j2, j3), (long) i4);
        long jMax = Math.max(j2, j3);
        if (jMax <= 2048 && !z) {
            return jMultiplyExact;
        }
        double d = jMax > 2048 ? 2048.0d / jMax : 1.0d;
        return Math.addExact(jMultiplyExact, Math.multiplyExact(Math.multiplyExact(Math.max(1L, Math.min(j2, (long) Math.ceil(j2 * d))), Math.max(1L, Math.min(j3, (long) Math.ceil(j3 * d)))), (long) i4));
    }

    static int fittingSample(int i, int i2, int i3, boolean z) throws Failure {
        int iSample = sample(i, i2, MAX_EDGE);
        while (bitmapBytes(i, i2, iSample, i3, z) > BITMAP_BUDGET) {
            if (iSample >= 1048576) {
                throw new Failure(Failure.Kind.TOO_BIG, "the picture can't fit the memory budget");
            }
            iSample *= 2;
        }
        return iSample;
    }

    static void reserve(long j, Import r8) throws Failure {
        if (j > BITMAP_BUDGET) {
            throw new Failure(Failure.Kind.TOO_BIG, "the picture can't fit the memory budget");
        }
        synchronized (budget) {
            while (reserved + j > BITMAP_BUDGET) {
                r8.check();
                try {
                    budget.wait(250L);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new Failure(Failure.Kind.CANCELLED, "the pick changed");
                }
            }
            reserved += j;
        }
    }

    static void release(long j) {
        synchronized (budget) {
            reserved -= j;
            budget.notifyAll();
        }
    }

    static long reserved() {
        long j;
        synchronized (budget) {
            j = reserved;
        }
        return j;
    }

    private static InputStream open(ContentResolver contentResolver, Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            throw new IOException("the picture can't be opened");
        }
        return inputStreamOpenInputStream;
    }

    static int sample(int i, int i2, int i3) {
        int iMax = Math.max(i, i2);
        int i4 = 1;
        while (true) {
            int i5 = i4 * 2;
            if (iMax / i5 >= i3) {
                i4 = i5;
            } else {
                return i4;
            }
        }
    }

    static Bitmap upright(Bitmap bitmap, int i) {
        int iMax = Math.max(bitmap.getWidth(), bitmap.getHeight());
        float f = iMax > MAX_EDGE ? 2048.0f / iMax : 1.0f;
        Matrix matrix = new Matrix();
        matrix.setScale(f, f);
        switch (i) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.postRotate(180.0f);
                break;
            case 4:
                matrix.postScale(1.0f, -1.0f);
                break;
            case 5:
                matrix.postRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.postRotate(90.0f);
                break;
            case 7:
                matrix.postRotate(270.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.postRotate(270.0f);
                break;
            default:
                if (f == 1.0f) {
                    return bitmap;
                }
                break;
        }
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    static void onWhite(Bitmap bitmap) {
        if (!bitmap.hasAlpha() || !bitmap.isMutable()) {
            return;
        }
        new Canvas(bitmap).drawColor(-1, PorterDuff.Mode.DST_OVER);
    }

    private static synchronized File freshName(File file) {
        File file2;
        long jMax = Math.max(System.currentTimeMillis(), nextPictureName);
        while (true) {
            file2 = new File(file, "PIC_" + jMax + ".jpg");
            if (file2.exists()) {
                jMax++;
            } else {
                nextPictureName = jMax + 1;
            }
        }
        return file2;
    }

    static Bitmap thumbnail(Context context, String str, int i) throws Throwable {
        File fileFileFor = fileFor(context, str);
        if (fileFileFor == null || !fileFileFor.isFile()) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        decode(fileFileFor, options);
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            return null;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = sample(options.outWidth, options.outHeight, Math.max(1, i));
        return decode(fileFileFor, options2);
    }

    private static Bitmap decode(File file, BitmapFactory.Options options) throws Throwable {
        Throwable th;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream, null, options);
                fileInputStream.close();
                return bitmapDecodeStream;
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                    throw th2;
                } catch (Throwable th3) {
                    th = th2;
                    th = th3;
                    if (th == null) {
                        throw th;
                    }
                    if (th != th) {
                        try {
                            th.addSuppressed(th);
                        } catch (IOException e) {
                            return null;
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            th = null;
        }
    }

    static void prune(Context context, Collection<String> collection) {
        File[] fileArrListFiles = directory(context).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (File file : fileArrListFiles) {
            String name = file.getName();
            boolean z = validName(name) && !collection.contains(name);
            boolean z2 = name.startsWith("PIC_") && name.endsWith(PARTIAL) && jCurrentTimeMillis - file.lastModified() > STALE_PARTIAL_MS;
            if ((z || z2) && !file.delete()) {
                Log.w("MessengerLM", "auto_reply: an unused picture couldn't be deleted");
            }
        }
    }
}
