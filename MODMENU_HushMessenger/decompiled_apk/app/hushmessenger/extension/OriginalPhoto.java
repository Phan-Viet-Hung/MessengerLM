package app.hushmessenger.extension;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class OriginalPhoto {
    static final double HD_TARGET = 4096.0d;
    static final long KEEP_COPIES_MS = 604800000;
    static final String KEY = "original_photo";
    static final long MAX_BYTES = 20000000;
    static final long MAX_DECODE_BYTES = 419430400;
    static final int MAX_SAMPLE = 64;
    static final double MIN_TARGET = 1024.0d;
    static final String NATIVE_TRANSCODER = "ENABLE_UIT_TRANSCODING";
    static File tempDir;
    static LongSupplier freeMemory = new LongSupplier() { // from class: app.hushmessenger.extension.OriginalPhoto$$ExternalSyntheticLambda2
        @Override // java.util.function.LongSupplier
        public final long getAsLong() {
            return OriginalPhoto.freeMemory();
        }
    };
    static Decoder decoder = new Decoder() { // from class: app.hushmessenger.extension.OriginalPhoto$$ExternalSyntheticLambda3
        @Override // app.hushmessenger.extension.OriginalPhoto.Decoder
        public final Bitmap decode(String str, BitmapFactory.Options options) {
            return BitmapFactory.decodeFile(str, options);
        }
    };
    private static final ThreadLocal<Decode> DECODE = new ThreadLocal<>();
    static Executor completion = Executors.newSingleThreadExecutor();
    private static final AtomicBoolean SWEPT = new AtomicBoolean();
    static InputOpener inputOpener = new InputOpener() { // from class: app.hushmessenger.extension.OriginalPhoto$$ExternalSyntheticLambda4
        @Override // app.hushmessenger.extension.OriginalPhoto.InputOpener
        public final FileInputStream open(File file) {
            return new FileInputStream(file);
        }
    };

    interface Decoder {
        Bitmap decode(String str, BitmapFactory.Options options);
    }

    interface InputOpener {
        FileInputStream open(File file) throws IOException;
    }

    private OriginalPhoto() {
    }

    static /* synthetic */ boolean lambda$3(File file, String str) {
        return str.startsWith("hush-photo") && str.endsWith(".jpg");
    }

    static void sweepOldCopies(File file, long j) {
        File[] fileArrListFiles = file == null ? null : file.listFiles(new FilenameFilter() { // from class: app.hushmessenger.extension.OriginalPhoto$$ExternalSyntheticLambda1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                return OriginalPhoto.lambda$3(file2, str);
            }
        });
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (j - file2.lastModified() > KEEP_COPIES_MS && !file2.delete() && file2.exists()) {
                Log.w("MessengerLM", "Can't remove an old photo copy");
            }
        }
    }

    static final class LimitedInput extends InputStream {
        private long consumed;
        private boolean exceeded;
        private final FileInputStream input;

        LimitedInput(File file) throws IOException {
            this.input = OriginalPhoto.inputOpener.open(file);
            try {
                check();
            } catch (IOException | RuntimeException e) {
                this.input.close();
                throw e;
            }
        }

        void check() throws IOException {
            if (this.exceeded || this.input.getChannel().size() > OriginalPhoto.MAX_BYTES) {
                throw new NotPassable("over 20 MB");
            }
        }

        private void count(long j) throws IOException {
            if (j > 0) {
                this.consumed += j;
            }
            if (this.consumed > OriginalPhoto.MAX_BYTES) {
                this.exceeded = true;
                throw new NotPassable("over 20 MB");
            }
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            count(0L);
            int i = this.input.read();
            count(i < 0 ? 0 : 1);
            return i;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            count(0L);
            int i3 = this.input.read(bArr, i, (int) Math.min(i2, (OriginalPhoto.MAX_BYTES - this.consumed) + 1));
            count(i3);
            return i3;
        }

        @Override // java.io.InputStream
        public long skip(long j) throws IOException {
            count(0L);
            long jSkip = this.input.skip(Math.max(0L, Math.min(j, (OriginalPhoto.MAX_BYTES - this.consumed) + 1)));
            count(jSkip);
            return jSkip;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            count(0L);
            return (int) Math.min(this.input.available(), OriginalPhoto.MAX_BYTES - this.consumed);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.input.close();
        }
    }

    static final class Prepared {
        final File copy;
        final int height;
        final int orientation;
        final int width;

        Prepared(File file, int i, int i2, int i3) {
            this.copy = file;
            this.width = i;
            this.height = i2;
            this.orientation = i3;
        }

        boolean quarterTurn() {
            return this.orientation >= 5;
        }

        String describe() {
            String str;
            long length = this.copy.length();
            int i = this.width;
            int i2 = this.height;
            if (this.orientation == 0) {
                str = "";
            } else {
                str = ", rotation tag " + this.orientation;
            }
            return length + " bytes, " + i + "x" + i2 + str;
        }
    }

    static final class NotPassable extends IOException {
        NotPassable(String str) {
            super(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0097 A[Catch: all -> 0x009c, TRY_ENTER, TryCatch #9 {all -> 0x009c, blocks: (B:6:0x000c, B:46:0x0097, B:48:0x009b), top: B:71:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    public static byte[] sync(String str, double d, double d2, String str2, Map<?, ?> map) throws Throwable {
        Throwable th;
        Throwable th2;
        Throwable th3;
        try {
            Prepared preparedPrepare = prepare(str, d, d2, map);
            if (preparedPrepare == null) {
                return null;
            }
            try {
                Log.i("MessengerLM", "Original photo: " + preparedPrepare.describe());
                try {
                    LimitedInput limitedInput = new LimitedInput(preparedPrepare.copy);
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) Math.min(preparedPrepare.copy.length(), MAX_BYTES));
                        try {
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i = limitedInput.read(bArr);
                                if (i != -1) {
                                    if (i == 0) {
                                        throw new IOException("No image data");
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i);
                                } else {
                                    limitedInput.check();
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    limitedInput.close();
                                    preparedPrepare.copy.delete();
                                    return byteArray;
                                }
                                if (th2 != null) {
                                    if (th2 != th3) {
                                        try {
                                            th2.addSuppressed(th3);
                                        } catch (Throwable th4) {
                                            th = th4;
                                            if (th2 != null) {
                                                throw th;
                                            }
                                            if (th2 != th) {
                                                th2.addSuppressed(th);
                                            }
                                            throw th2;
                                        }
                                    }
                                    th3 = th2;
                                }
                                try {
                                    limitedInput.close();
                                    throw th3;
                                } catch (Throwable th5) {
                                    th = th5;
                                    th2 = th3;
                                    if (th2 != null) {
                                        throw th;
                                    }
                                    if (th2 != th) {
                                        th2.addSuppressed(th);
                                    }
                                    throw th2;
                                }
                            }
                        } catch (Throwable th6) {
                            th2 = th6;
                            try {
                                byteArrayOutputStream.close();
                                throw th2;
                            } catch (Throwable th7) {
                                th3 = th7;
                            }
                        }
                    } catch (Throwable th8) {
                        th3 = th8;
                        th2 = null;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    th2 = null;
                }
            } catch (Throwable th10) {
                preparedPrepare.copy.delete();
                throw th10;
            }
        } catch (IOException | OutOfMemoryError | RuntimeException e) {
            Settings.hookFailedPrivately(KEY, "Original photo failed, Messenger's copy is sent instead", e);
            return null;
        }
    }

    public static boolean async(String str, double d, double d2, String str2, Map<?, ?> map, final Object obj) throws PackageManager.NameNotFoundException {
        if (obj == null) {
            return false;
        }
        final Prepared preparedPrepare = null;
        try {
            final Method methodSuccessMethod = successMethod(obj.getClass());
            final Method methodFailureMethod = failureMethod(obj.getClass());
            preparedPrepare = prepare(str, d, d2, map);
            if (preparedPrepare == null) {
                return false;
            }
            Log.i("MessengerLM", "Original photo: " + preparedPrepare.describe());
            completion.execute(new Runnable() { // from class: app.hushmessenger.extension.OriginalPhoto$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    OriginalPhoto.report(obj, methodSuccessMethod, methodFailureMethod, preparedPrepare);
                }
            });
            return true;
        } catch (IOException | OutOfMemoryError | ReflectiveOperationException | RuntimeException e) {
            if (preparedPrepare != null) {
                preparedPrepare.copy.delete();
            }
            Settings.hookFailedPrivately(KEY, "Original photo failed, Messenger's copy is sent instead", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void report(Object obj, Method method, Method method2, Prepared prepared) throws PackageManager.NameNotFoundException {
        double d = prepared.width;
        double d2 = prepared.height;
        Throwable th = null;
        try {
            try {
                LimitedInput limitedInput = new LimitedInput(prepared.copy);
                try {
                    limitedInput.check();
                    limitedInput.close();
                    method.invoke(obj, Uri.fromFile(prepared.copy).toString(), Double.valueOf(d), Double.valueOf(d2), Double.valueOf(prepared.quarterTurn() ? d2 : d), Double.valueOf(prepared.quarterTurn() ? d : d2), Double.valueOf(100.0d), Double.valueOf(-1.0d), Boolean.valueOf(prepared.orientation >= 3), 0, false, Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d));
                } catch (Throwable th2) {
                    limitedInput.close();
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
        } catch (IOException e) {
            e = e;
            prepared.copy.delete();
            Settings.hookFailedPrivately(KEY, "Original photo couldn't hand over its copy", e);
            try {
                method2.invoke(obj, Double.valueOf(d), Double.valueOf(d2), new IOException("MessengerLM couldn't hand over the original photo"));
            } catch (ReflectiveOperationException | RuntimeException e2) {
            }
        } catch (InvocationTargetException e3) {
            Settings.hookFailedPrivately(KEY, "Original photo success callback failed", e3);
        } catch (ReflectiveOperationException e4) {
            e = e4;
            prepared.copy.delete();
            Settings.hookFailedPrivately(KEY, "Original photo couldn't hand over its copy", e);
            method2.invoke(obj, Double.valueOf(d), Double.valueOf(d2), new IOException("MessengerLM couldn't hand over the original photo"));
        } catch (RuntimeException e5) {
            e = e5;
            prepared.copy.delete();
            Settings.hookFailedPrivately(KEY, "Original photo couldn't hand over its copy", e);
            method2.invoke(obj, Double.valueOf(d), Double.valueOf(d2), new IOException("MessengerLM couldn't hand over the original photo"));
        }
    }

    static Method successMethod(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("success", String.class, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Boolean.TYPE, Integer.TYPE, Boolean.TYPE, Double.TYPE, Double.TYPE, Double.TYPE);
    }

    static Method failureMethod(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("failure", Double.TYPE, Double.TYPE, Throwable.class);
    }

    static final class Decode {
        final double height;
        final int sample;
        final double width;

        Decode(double d, double d2, int i) {
            this.width = d;
            this.height = d2;
            this.sample = i;
        }
    }

    public static void transcodeConfig(Map<?, ?> map) throws PackageManager.NameNotFoundException {
        if (map != null) {
            try {
                if ((map.get(NATIVE_TRANSCODER) instanceof Boolean) && Settings.wouldUse(KEY)) {
                    map.put(NATIVE_TRANSCODER, Boolean.FALSE);
                }
            } catch (RuntimeException e) {
                Settings.hookFailedPrivately(KEY, "Original photo couldn't pick Messenger's Java transcoder", e);
            }
        }
    }

    public static double decodeWidth(String str, double d, double d2) throws PackageManager.NameNotFoundException {
        double d3;
        Throwable th;
        Decode decode;
        DECODE.remove();
        if (d > 0.0d && d2 > 0.0d) {
            try {
                if (!Settings.wouldUse(KEY)) {
                    return d;
                }
                try {
                    decode = lift(str, d, d2);
                } catch (NotPassable e) {
                    decode = (Decode) skip(e.getMessage());
                } catch (IOException e2) {
                    e = e2;
                    th = e;
                    d3 = d;
                    DECODE.remove();
                    Settings.hookFailedPrivately(KEY, "Original photo couldn't size a photo, Messenger's copy is sent instead", th);
                    return d3;
                } catch (OutOfMemoryError e3) {
                    e = e3;
                    th = e;
                    d3 = d;
                    DECODE.remove();
                    Settings.hookFailedPrivately(KEY, "Original photo couldn't size a photo, Messenger's copy is sent instead", th);
                    return d3;
                } catch (RuntimeException e4) {
                    e = e4;
                    th = e;
                    d3 = d;
                    DECODE.remove();
                    Settings.hookFailedPrivately(KEY, "Original photo couldn't size a photo, Messenger's copy is sent instead", th);
                    return d3;
                }
                if (decode != null) {
                    d3 = d;
                } else {
                    d3 = d;
                    try {
                        decode = new Decode(d3, d2, 0);
                    } catch (IOException e5) {
                        e = e5;
                    } catch (OutOfMemoryError e6) {
                        e = e6;
                    } catch (RuntimeException e7) {
                        e = e7;
                    }
                }
                DECODE.set(decode);
                return decode.width;
            } catch (IOException | OutOfMemoryError | RuntimeException e8) {
                e = e8;
                d3 = d;
            }
            th = e;
            DECODE.remove();
            Settings.hookFailedPrivately(KEY, "Original photo couldn't size a photo, Messenger's copy is sent instead", th);
            return d3;
        }
        return d;
    }

    public static double decodeHeight(String str, double d, double d2) {
        Decode decode = DECODE.get();
        return (decode == null || decode.width != d) ? d2 : decode.height;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    static Decode lift(String str, double d, double d2) throws IOException {
        String path = str;
        double dMin = Math.min(d, d2);
        Decode decode = null;
        if (dMin < HD_TARGET) {
            return null;
        }
        if (path == null) {
            path = null;
        } else if (path.startsWith("file:")) {
            path = Uri.parse(path).getPath();
        } else if (!new File(path).isAbsolute()) {
            path = null;
        }
        if (path == null) {
            return (Decode) skip("not a file");
        }
        File file = new File(path);
        long length = file.length();
        if (!file.isFile() || length <= 0) {
            return (Decode) skip("unreadable file");
        }
        if (length > MAX_BYTES) {
            return (Decode) skip("over 20 MB");
        }
        if (!startsLikeJpeg(file)) {
            return (Decode) skip("not a JPEG");
        }
        int[] iArrBounds = bounds(path);
        if (iArrBounds == null) {
            return (Decode) skip("no image size");
        }
        char c = 0;
        int i = 1;
        int iMax = Math.max(iArrBounds[0], iArrBounds[1]);
        if (iMax <= dMin) {
            return null;
        }
        int i2 = orientation(file, 1) > 1 ? 2 : 1;
        long jMin = Math.min(MAX_DECODE_BYTES, freeMemory.getAsLong());
        int i3 = 1;
        while (i3 <= MAX_SAMPLE) {
            double d3 = ((iMax + i3) - i) / i3;
            if (d3 <= dMin) {
                break;
            }
            Decode decode2 = decode;
            char c2 = c;
            int i4 = i;
            long j = jMin;
            if (((long) i2) * 4 * ((long) (((iArrBounds[c2] + i3) - i) / i3)) * ((long) (((iArrBounds[i4] + i3) - 1) / i3)) > j) {
                i3 *= 2;
                c = c2;
                decode = decode2;
                jMin = j;
                i = i4;
            } else {
                if (!Settings.enabled(KEY)) {
                    return decode2;
                }
                Log.i("MessengerLM", "Original photo: " + iArrBounds[c2] + "x" + iArrBounds[i4] + (i3 == i4 ? " sent whole" : " sent at 1/" + i3));
                return new Decode(d3, d3, i3);
            }
        }
        return (Decode) skip("not enough memory for " + iArrBounds[c] + "x" + iArrBounds[i]);
    }

    public static Bitmap decodeFile(String str) throws PackageManager.NameNotFoundException {
        Decode decode = DECODE.get();
        DECODE.remove();
        if (decode == null || str == null) {
            return BitmapFactory.decodeFile(str);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        int iSample = 1;
        try {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            if (decode.sample > 0) {
                iSample = decode.sample;
            } else if (options.outWidth > 0 && options.outHeight > 0) {
                iSample = sample(options.outWidth, options.outHeight, decode.width, decode.height);
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = iSample;
            while (true) {
                try {
                    return decoder.decode(str, options2);
                } catch (OutOfMemoryError e) {
                    if (options2.inSampleSize >= MAX_SAMPLE) {
                        Settings.hookFailedPrivately(KEY, "Original photo ran out of memory on a photo", e);
                        return null;
                    }
                    options2.inSampleSize *= 2;
                }
            }
        } catch (RuntimeException e2) {
            Settings.hookFailedPrivately(KEY, "Original photo couldn't read a photo's size", e2);
            return BitmapFactory.decodeFile(str);
        }
    }

    static int sample(int i, int i2, double d, double d2) {
        double d3 = i;
        double d4 = i2;
        double dMin = Math.min(Math.max(d3 / d, d4 / d2), Math.max(d4 / d, d3 / d2));
        int i3 = 1;
        while (i3 < MAX_SAMPLE) {
            int i4 = i3 * 2;
            if (i4 > dMin) {
                break;
            }
            i3 = i4;
        }
        return i3;
    }

    static long freeMemory() {
        Context context = Settings.appContext;
        ActivityManager activityManager = context == null ? null : (ActivityManager) context.getSystemService(ActivityManager.class);
        if (activityManager == null) {
            return 0L;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        if (memoryInfo.lowMemory) {
            return 0L;
        }
        return Math.max(0L, (memoryInfo.availMem - memoryInfo.threshold) / 2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0073  */
    static Prepared prepare(String str, double d, double d2, Map<?, ?> map) throws Throwable {
        String path = str;
        if (map == null || !Boolean.TRUE.equals(map.get("IS_HD"))) {
            return null;
        }
        if (Boolean.TRUE.equals(map.get("IS_PREVIEW")) || !Settings.wouldUse(KEY)) {
            return null;
        }
        double dMax = Math.max(d, d2);
        double dMin = Math.min(d, d2);
        if (dMax > 0.0d && dMax < MIN_TARGET) {
            return (Prepared) skip("preview size " + ((int) d) + "x" + ((int) d2));
        }
        if (path == null) {
            path = null;
        } else if (path.startsWith("file:")) {
            path = Uri.parse(path).getPath();
        } else if (!new File(path).isAbsolute()) {
            path = null;
        }
        if (path == null) {
            return (Prepared) skip("not a file");
        }
        File file = new File(path);
        long length = file.length();
        if (!file.isFile() || length <= 0) {
            return (Prepared) skip("unreadable file");
        }
        if (length > MAX_BYTES) {
            return (Prepared) skip("over 20 MB");
        }
        if (!startsLikeJpeg(file)) {
            return (Prepared) skip("not a JPEG");
        }
        int iOrientation = orientation(file, 1);
        if (iOrientation < 0 || iOrientation > 8) {
            return (Prepared) skip("unknown rotation tag " + iOrientation);
        }
        if (iOrientation == 1) {
            iOrientation = 0;
        }
        int[] iArrBounds = bounds(path);
        if (iArrBounds == null) {
            return (Prepared) skip("no image size");
        }
        int iMax = Math.max(iArrBounds[0], iArrBounds[1]);
        int iMin = Math.min(iArrBounds[0], iArrBounds[1]);
        if (dMax > 0.0d && (iMax > dMax || iMin > dMin)) {
            return (Prepared) skip(iArrBounds[0] + "x" + iArrBounds[1] + " is larger than " + ((int) d) + "x" + ((int) d2));
        }
        if (SWEPT.compareAndSet(false, true)) {
            sweepOldCopies(tempDir != null ? tempDir : new File(System.getProperty("java.io.tmpdir")), System.currentTimeMillis());
        }
        File fileCreateTempFile = File.createTempFile("hush-photo", ".jpg", tempDir);
        try {
            copyImageData(file, fileCreateTempFile, iOrientation);
            int[] iArrBounds2 = bounds(fileCreateTempFile.getPath());
            if (iArrBounds2 == null || iArrBounds2[0] != iArrBounds[0] || iArrBounds2[1] != iArrBounds[1]) {
                throw new NotPassable("copy decodes differently");
            }
            if (orientation(fileCreateTempFile, 0) != iOrientation) {
                throw new NotPassable("rotation tag didn't carry over");
            }
            if (!Settings.enabled(KEY)) {
                fileCreateTempFile.delete();
                return null;
            }
            return new Prepared(fileCreateTempFile, iArrBounds[0], iArrBounds[1], iOrientation);
        } catch (NotPassable e) {
            fileCreateTempFile.delete();
            return (Prepared) skip(e.getMessage());
        } catch (IOException e2) {
            e = e2;
            fileCreateTempFile.delete();
            throw e;
        } catch (OutOfMemoryError e3) {
            e = e3;
            fileCreateTempFile.delete();
            throw e;
        } catch (RuntimeException e4) {
            e = e4;
            fileCreateTempFile.delete();
            throw e;
        }
    }

    static int[] bounds(String str) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Throwable th = null;
        try {
            LimitedInput limitedInput = new LimitedInput(new File(str));
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(limitedInput);
                try {
                    BitmapFactory.decodeStream(bufferedInputStream, null, options);
                    limitedInput.check();
                    bufferedInputStream.close();
                    limitedInput.close();
                    if (options.outWidth <= 0 || options.outHeight <= 0) {
                        return null;
                    }
                    return new int[]{options.outWidth, options.outHeight};
                } catch (Throwable th2) {
                    bufferedInputStream.close();
                    throw th2;
                }
            } catch (Throwable th3) {
                if (0 == 0) {
                    th = th3;
                } else if (null != th3) {
                    th.addSuppressed(th3);
                }
                limitedInput.close();
                throw th;
            }
        } catch (Throwable th4) {
            if (0 == 0) {
                throw th4;
            }
            if (null != th4) {
                th.addSuppressed(th4);
            }
            throw null;
        }
    }

    static <T> T skip(String str) {
        Log.i("MessengerLM", "Original photo skipped: " + str);
        return null;
    }

    static boolean startsLikeJpeg(File file) throws IOException {
        Throwable th = null;
        try {
            LimitedInput limitedInput = new LimitedInput(file);
            try {
                boolean z = limitedInput.read() == 255 && limitedInput.read() == 216;
                limitedInput.check();
                return z;
            } finally {
                limitedInput.close();
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                th.addSuppressed(th2);
            }
            throw null;
        }
    }

    private static int orientation(File file, int i) throws IOException {
        Throwable th = null;
        try {
            LimitedInput limitedInput = new LimitedInput(file);
            try {
                int attributeInt = new ExifInterface(limitedInput).getAttributeInt("Orientation", i);
                limitedInput.check();
                return attributeInt;
            } finally {
                limitedInput.close();
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                th.addSuppressed(th2);
            }
            throw null;
        }
    }

    static void copyImageData(File file, File file2, int i) throws IOException {
        Throwable th = null;
        try {
            LimitedInput limitedInput = new LimitedInput(file);
            try {
                DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(limitedInput, 65536));
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2), 65536);
                    try {
                        if (dataInputStream.readUnsignedByte() != 255 || dataInputStream.readUnsignedByte() != 216) {
                            throw new NotPassable("not a JPEG");
                        }
                        bufferedOutputStream.write(255);
                        bufferedOutputStream.write(216);
                        boolean z = i != 0;
                        int iNextMarker = nextMarker(dataInputStream);
                        while (iNextMarker != 217) {
                            if (iNextMarker == 1 || (iNextMarker >= 208 && iNextMarker <= 215)) {
                                throw new NotPassable("stray marker");
                            }
                            int unsignedShort = dataInputStream.readUnsignedShort();
                            if (unsignedShort < 2) {
                                throw new NotPassable("bad segment length");
                            }
                            int i2 = unsignedShort - 2;
                            byte[] bArrCopyOf = new byte[i2];
                            dataInputStream.readFully(bArrCopyOf);
                            if (keep(iNextMarker, bArrCopyOf)) {
                                if (iNextMarker == 224) {
                                    if (i2 < 14) {
                                        throw new NotPassable("short JFIF header");
                                    }
                                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, 14);
                                    bArrCopyOf[13] = 0;
                                    bArrCopyOf[12] = 0;
                                }
                                if (z && iNextMarker != 224) {
                                    writeSegment(bufferedOutputStream, 225, orientationExif(i));
                                    z = false;
                                }
                                writeSegment(bufferedOutputStream, iNextMarker, bArrCopyOf);
                            }
                            iNextMarker = iNextMarker == 218 ? copyScan(dataInputStream, bufferedOutputStream) : nextMarker(dataInputStream);
                        }
                        bufferedOutputStream.write(255);
                        bufferedOutputStream.write(217);
                        limitedInput.check();
                        bufferedOutputStream.flush();
                        if (file2.length() > MAX_BYTES) {
                            throw new NotPassable("over 20 MB");
                        }
                        bufferedOutputStream.close();
                        dataInputStream.close();
                        limitedInput.close();
                    } catch (Throwable th2) {
                        bufferedOutputStream.close();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    if (0 == 0) {
                        th = th3;
                    } else if (null != th3) {
                        th.addSuppressed(th3);
                    }
                    dataInputStream.close();
                    throw th;
                }
            } catch (Throwable th4) {
                if (0 == 0) {
                    th = th4;
                } else if (null != th4) {
                    th.addSuppressed(th4);
                }
                limitedInput.close();
                throw th;
            }
        } catch (Throwable th5) {
            if (0 == 0) {
                throw th5;
            }
            if (null != th5) {
                try {
                    th.addSuppressed(th5);
                } catch (EOFException e) {
                    throw new NotPassable("ends early");
                }
            }
            throw null;
        }
    }

    static void writeSegment(OutputStream outputStream, int i, byte[] bArr) throws IOException {
        int length = bArr.length + 2;
        outputStream.write(255);
        outputStream.write(i);
        outputStream.write(length >> 8);
        outputStream.write(length & 255);
        outputStream.write(bArr);
    }

    static byte[] orientationExif(int i) {
        byte[] bArr = new byte[32];
        bArr[0] = 69;
        bArr[1] = 120;
        bArr[2] = 105;
        bArr[3] = 102;
        bArr[6] = 77;
        bArr[7] = 77;
        bArr[9] = 42;
        bArr[13] = 8;
        bArr[15] = 1;
        bArr[16] = 1;
        bArr[17] = 18;
        bArr[19] = 3;
        bArr[23] = 1;
        bArr[25] = (byte) i;
        return bArr;
    }

    static int nextMarker(DataInputStream dataInputStream) throws IOException {
        int unsignedByte;
        if (dataInputStream.readUnsignedByte() != 255) {
            throw new NotPassable("expected a marker");
        }
        do {
            unsignedByte = dataInputStream.readUnsignedByte();
        } while (unsignedByte == 255);
        if (unsignedByte == 0) {
            throw new NotPassable("expected a marker");
        }
        return unsignedByte;
    }

    static int copyScan(DataInputStream dataInputStream, OutputStream outputStream) throws IOException {
        int unsignedByte;
        while (true) {
            int unsignedByte2 = dataInputStream.readUnsignedByte();
            if (unsignedByte2 == 255) {
                do {
                    unsignedByte = dataInputStream.readUnsignedByte();
                } while (unsignedByte == 255);
                if (unsignedByte != 0 && (unsignedByte < 208 || unsignedByte > 215)) {
                    break;
                }
                outputStream.write(255);
                outputStream.write(unsignedByte);
            } else {
                outputStream.write(unsignedByte2);
            }
        }
        return unsignedByte;
    }

    static boolean keep(int i, byte[] bArr) {
        if (i == 224) {
            return startsWith(bArr, "JFIF\u0000");
        }
        if (i == 226) {
            return startsWith(bArr, "ICC_PROFILE\u0000");
        }
        if (i == 238) {
            return startsWith(bArr, "Adobe");
        }
        return (i < 224 || i > 239) && i != 254;
    }

    static boolean startsWith(byte[] bArr, String str) {
        byte[] bytes = str.getBytes(StandardCharsets.US_ASCII);
        if (bArr.length < bytes.length) {
            return false;
        }
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }
}
