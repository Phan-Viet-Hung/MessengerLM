package app.hushmessenger.extension;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedByInterruptException;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.function.ToLongFunction;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class XheAudio {
    static final long ACTIVE_MS = 3600000;
    static final String BESIDE = ".hush-";
    static final int BIT_RATE = 160000;
    static final String CONVERSION = "2";
    static final int FILE_TYPE_BOX = 1718909296;
    static final long KEEP_MS = 86400000;
    static final String KEY = "xhe_audio";
    static final int MOST_BOXES = 4096;
    static final String PICKED = "hush-xhe";
    static final long PRUNE_SLACK_MS = 60000;
    static final int ROOM_ROUNDS = 16;
    static final int SAMPLE_BYTES = 8388608;
    static final int SAMSUNG_BOX = 1936025188;
    static final String SCRATCH = "pick-";
    static final long SLACK_US = 500000;
    static final int SLOTS = 2;
    static final long STALL_MS = 10000;
    static final int STALL_ROUNDS = 3000;
    private static final long WAIT_US = 10000;
    static final int XHE_OBJECT_TYPE = 42;
    private static long claimedCache;
    private static long claimedDisk;
    static long pruneAt;
    private static final byte[] FREE = {102, 114, 101, 101};
    static final Semaphore WORKERS = new Semaphore(2, true);
    private static final Object ROOM = new Object();
    static volatile Limits limits = new Limits();
    static Executor pruneWork = new Executor() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda16
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            XheAudio.lambda$0(runnable);
        }
    };

    interface Opener {
        void open(MediaExtractor mediaExtractor) throws IOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface Step {
        void run() throws Exception;
    }

    static final class Limits {
        long inputBytes = 1073741824;
        long cacheBytes = 3221225472L;
        long reserveBytes = 268435456;
        long workMs = 600000;
        long slotWaitMs = 30000;

        Limits() {
        }
    }

    static final class OverBudget extends IOException {
        OverBudget(String str) {
            super(str);
        }
    }

    static final class Work {
        final long deadline;
        private final File folder;
        private final long reserveBytes;
        private int rounds;

        Work(long j, File file, long j2) {
            this.deadline = SystemClock.elapsedRealtime() + j;
            this.folder = file;
            this.reserveBytes = j2;
        }

        void check() throws IOException {
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException("the conversion was cancelled");
            }
            if (SystemClock.elapsedRealtime() >= this.deadline) {
                throw new OverBudget("the conversion ran out of time");
            }
            int i = this.rounds;
            this.rounds = i + 1;
            if (i % XheAudio.ROOM_ROUNDS == 0 && this.folder.getUsableSpace() < this.reserveBytes) {
                throw new OverBudget("the phone is nearly full");
            }
        }
    }

    private static void takeSlot() throws IOException {
        try {
            if (!WORKERS.tryAcquire(limits.slotWaitMs, TimeUnit.MILLISECONDS)) {
                throw new OverBudget("both conversion slots stayed busy");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("the send was cancelled while it waited to convert");
        }
    }

    private XheAudio() {
    }

    public static void fixSharedFile(File file) throws PackageManager.NameNotFoundException {
        if (file != null) {
            try {
                if (Looper.myLooper() != Looper.getMainLooper() && Settings.enabled(KEY)) {
                    fix(file);
                }
            } catch (OverBudget | InterruptedIOException | ClosedByInterruptException e) {
                Log.w("MessengerLM", "Left the shared video as it is: " + e.getMessage());
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't convert the shared video's sound", th);
            }
        }
    }

    public static String transcodeSource(String str) throws PackageManager.NameNotFoundException {
        if (str != null) {
            try {
                if (!str.isEmpty() && Looper.myLooper() != Looper.getMainLooper() && Settings.enabled(KEY)) {
                    Context context = Settings.appContext;
                    File fileConvertPicked = context == null ? null : convertPicked(context, str);
                    if (fileConvertPicked == null) {
                        return str;
                    }
                    pruneLater(context);
                    return str.startsWith("/") ? fileConvertPicked.getPath() : Uri.fromFile(fileConvertPicked).toString();
                }
            } catch (OverBudget e) {
                e = e;
                Log.w("MessengerLM", "Sent the picked video as it is: " + e.getMessage());
                return str;
            } catch (InterruptedIOException e2) {
                e = e2;
                Log.w("MessengerLM", "Sent the picked video as it is: " + e.getMessage());
                return str;
            } catch (ClosedByInterruptException e3) {
                e = e3;
                Log.w("MessengerLM", "Sent the picked video as it is: " + e.getMessage());
                return str;
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't convert the picked video's sound", th);
                return str;
            }
        }
        return str;
    }

    static File convertPicked(Context context, String str) throws IOException {
        Uri uriFromFile = str.startsWith("/") ? Uri.fromFile(new File(str)) : Uri.parse(str);
        boolean zEquals = "file".equals(uriFromFile.getScheme());
        if (!zEquals && !"content".equals(uriFromFile.getScheme())) {
            return null;
        }
        File file = zEquals ? new File(uriFromFile.getPath()) : null;
        boolean z = false;
        if (!zEquals ? needsFix(context, uriFromFile) || hasSamsungBox(context, uriFromFile) : needsFix(file) || hasSamsungBox(file)) {
            z = true;
        }
        if (!z) {
            return null;
        }
        Limits limits2 = limits;
        if (zEquals && file.length() > limits2.inputBytes) {
            throw new OverBudget("the picked video is bigger than a conversion takes");
        }
        File file2 = new File(context.getCacheDir(), PICKED);
        takeSlot();
        try {
            return convertPicked(context, uriFromFile, file, file2, limits2, new Work(limits2.workMs, file2, limits2.reserveBytes));
        } finally {
            WORKERS.release();
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0138 A[Catch: all -> 0x013d, TRY_ENTER, TryCatch #3 {all -> 0x013d, blocks: (B:13:0x0041, B:23:0x0063, B:27:0x008a, B:29:0x0090, B:34:0x00a1, B:36:0x00a7, B:77:0x0138, B:79:0x013c, B:14:0x0047), top: B:98:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0144  */
    /* JADX WARN: Code duplicated, block: B:86:0x0149  */
    private static File convertPicked(Context context, Uri uri, File file, File file2, Limits limits2, Work work) throws Throwable {
        Throwable th;
        File fileCreateTempFile;
        File fileCreateTempFile2;
        if (!file2.mkdirs() && !file2.isDirectory()) {
            throw new IOException("the cache has no room for the converted video");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        prune(file2, jCurrentTimeMillis);
        if (file2.getUsableSpace() < limits2.reserveBytes) {
            throw new OverBudget("the phone is nearly full");
        }
        File fileCreateTempFile3 = File.createTempFile(SCRATCH, ".source", file2);
        long j = 0;
        File file3 = null;
        try {
            try {
                InputStream fileInputStream = file != null ? new FileInputStream(file) : context.getContentResolver().openInputStream(uri);
                try {
                    if (fileInputStream == null) {
                        throw new IOException("the picked video could not be opened");
                    }
                    String strCopyAndName = copyAndName(fileInputStream, fileCreateTempFile3, limits2, work);
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                            th = null;
                            if (th != null) {
                                throw th;
                            }
                            if (th != th) {
                                th.addSuppressed(th);
                            }
                            throw th;
                        }
                    }
                    File file4 = new File(file2, strCopyAndName + ".mp4");
                    if (reuse(file4)) {
                        fileCreateTempFile3.delete();
                        unclaim(0L, true);
                        return file4;
                    }
                    boolean zNeedsFix = needsFix(fileCreateTempFile3);
                    if (!zNeedsFix && !hasSamsungBox(fileCreateTempFile3)) {
                        fileCreateTempFile3.delete();
                        unclaim(0L, true);
                        return null;
                    }
                    long jConverting = zNeedsFix ? converting(fileCreateTempFile3) : 0L;
                    makeRoom(file2, jConverting, jCurrentTimeMillis, limits2);
                    try {
                        if (zNeedsFix) {
                            fileCreateTempFile = File.createTempFile(SCRATCH, ".sound.mp4", file2);
                            try {
                                fileCreateTempFile2 = File.createTempFile(SCRATCH, ".joined.mp4", file2);
                                reencode(fileCreateTempFile3, fileCreateTempFile, work);
                                join(fileCreateTempFile3, fileCreateTempFile, fileCreateTempFile2, work);
                                if (!repaired(fileCreateTempFile2, fileCreateTempFile3)) {
                                    throw new IOException("the converted video came out incomplete");
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j = jConverting;
                                file3 = fileCreateTempFile;
                                fileCreateTempFile3.delete();
                                if (file3 != null) {
                                    file3.delete();
                                }
                                if (file3 != 0) {
                                    file3.delete();
                                }
                                unclaim(j, true);
                                throw th;
                            }
                        } else {
                            if (!whole(fileCreateTempFile3)) {
                                throw new IOException("the picked video came in cut short");
                            }
                            long length = fileCreateTempFile3.length();
                            dropSamsungBoxes(fileCreateTempFile3);
                            if (fileCreateTempFile3.length() != length || hasSamsungBox(fileCreateTempFile3)) {
                                throw new IOException("the renamed video came out wrong");
                            }
                            fileCreateTempFile = null;
                            fileCreateTempFile2 = fileCreateTempFile3;
                        }
                        work.check();
                        File filePublish = publish(fileCreateTempFile2, file4);
                        fileCreateTempFile3.delete();
                        if (fileCreateTempFile != null) {
                            fileCreateTempFile.delete();
                        }
                        if (fileCreateTempFile2 != null) {
                            fileCreateTempFile2.delete();
                        }
                        unclaim(jConverting, true);
                        return filePublish;
                    } catch (Throwable th4) {
                        th = th4;
                        j = jConverting;
                        fileCreateTempFile3.delete();
                        if (file3 != null) {
                            file3.delete();
                        }
                        if (file3 != 0) {
                            file3.delete();
                        }
                        unclaim(j, true);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    if (fileInputStream == null) {
                        throw th;
                    }
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th6) {
                        th = th6;
                        if (th != null) {
                            throw th;
                        }
                        if (th != th) {
                            th.addSuppressed(th);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (SecurityException e) {
            fileCreateTempFile3.delete();
            unclaim(0L, true);
            return null;
        }
    }

    static String copyAndName(InputStream inputStream, File file, Limits limits2, Work work) throws IOException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(CONVERSION.getBytes(StandardCharsets.US_ASCII));
            Throwable th = null;
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[65536];
                    long j = 0;
                    int i = 0;
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 != -1) {
                            work.check();
                            if (i2 == 0) {
                                i++;
                                if (i >= STALL_ROUNDS) {
                                    throw new IOException("the picked video stopped coming");
                                }
                            } else {
                                j += (long) i2;
                                if (j > limits2.inputBytes) {
                                    throw new OverBudget("the picked video is bigger than a conversion takes");
                                }
                                fileOutputStream.write(bArr, 0, i2);
                                messageDigest.update(bArr, 0, i2);
                                i = 0;
                            }
                        } else {
                            fileOutputStream.close();
                            StringBuilder sb = new StringBuilder(64);
                            for (byte b : messageDigest.digest()) {
                                sb.append(Character.forDigit((b >> 4) & 15, ROOM_ROUNDS)).append(Character.forDigit(b & 15, ROOM_ROUNDS));
                            }
                            return sb.toString();
                        }
                    }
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
        } catch (NoSuchAlgorithmException e) {
            throw new IOException("SHA-256 is missing", e);
        }
    }

    static File publish(File file, File file2) throws IOException {
        if (reuse(file2) || file.renameTo(file2) || reuse(file2)) {
            return file2;
        }
        throw new IOException("the converted video could not be kept");
    }

    static boolean reuse(File file) {
        synchronized (ROOM) {
            if (file.length() <= 0) {
                return false;
            }
            file.setLastModified(System.currentTimeMillis());
            return file.isFile();
        }
    }

    static void prune(File file, long j) {
        synchronized (ROOM) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            long j2 = limits.workMs * 2;
            for (File file2 : fileArrListFiles) {
                long jLastModified = j - file2.lastModified();
                if (jLastModified > KEEP_MS || (file2.getName().startsWith(SCRATCH) && jLastModified > j2)) {
                    file2.delete();
                }
            }
        }
    }

    static /* synthetic */ void lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMXhePrune");
        thread.setDaemon(true);
        thread.start();
    }

    static void pruneLater(final Context context) {
        pruneWork.execute(new Runnable() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                XheAudio.pruneNow(new File(context.getCacheDir(), XheAudio.PICKED));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pruneNow(final File file) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            prune(file, jCurrentTimeMillis);
            long jNextPrune = nextPrune(file, jCurrentTimeMillis);
            if (jNextPrune == 0) {
                return;
            }
            final long jUptimeMillis = ((SystemClock.uptimeMillis() + jNextPrune) - jCurrentTimeMillis) + PRUNE_SLACK_MS;
            synchronized (ROOM) {
                if (pruneAt == 0 || pruneAt > jUptimeMillis) {
                    pruneAt = jUptimeMillis;
                    new Handler(Looper.getMainLooper()).postAtTime(new Runnable() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            XheAudio.lambda$2(jUptimeMillis, file);
                        }
                    }, jUptimeMillis);
                }
            }
        } catch (Throwable th) {
            Log.w("MessengerLM", "Can't clear old converted videos", th);
        }
    }

    static /* synthetic */ void lambda$2(long j, final File file) {
        synchronized (ROOM) {
            if (pruneAt == j) {
                pruneAt = 0L;
            }
        }
        pruneWork.execute(new Runnable() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                XheAudio.pruneNow(file);
            }
        });
    }

    static long nextPrune(File file, long j) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return 0L;
        }
        long j2 = limits.workMs * 2;
        long jMin = Long.MAX_VALUE;
        for (File file2 : fileArrListFiles) {
            long jLastModified = file2.lastModified() + (file2.getName().startsWith(SCRATCH) ? j2 : KEEP_MS);
            if (jLastModified >= j) {
                jMin = Math.min(jMin, jLastModified);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return 0L;
        }
        return jMin;
    }

    static boolean finished(String str) {
        return str.length() == 68 && str.endsWith(".mp4") && str.substring(0, 64).matches("[0-9a-f]+");
    }

    static void makeRoom(File file, long j, long j2, Limits limits2) throws IOException {
        synchronized (ROOM) {
            if ((file.getUsableSpace() - claimedDisk) - j < limits2.reserveBytes) {
                throw new OverBudget("the phone is nearly full");
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                throw new IOException("the converted copies could not be listed");
            }
            long length = claimedCache;
            ArrayList<long[]> arrayList = new ArrayList();
            for (int i = 0; i < fileArrListFiles.length; i++) {
                length += fileArrListFiles[i].length();
                long jLastModified = fileArrListFiles[i].lastModified();
                if (finished(fileArrListFiles[i].getName()) && j2 - jLastModified >= ACTIVE_MS) {
                    arrayList.add(new long[]{jLastModified, i});
                }
            }
            arrayList.sort(Comparator.comparingLong(new ToLongFunction() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda12
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return XheAudio.lambda$4((long[]) obj);
                }
            }));
            for (long[] jArr : arrayList) {
                if (length + j <= limits2.cacheBytes) {
                    break;
                }
                File file2 = fileArrListFiles[(int) jArr[1]];
                long length2 = file2.length();
                if (file2.delete()) {
                    length -= length2;
                }
            }
            if (length + j > limits2.cacheBytes) {
                throw new OverBudget("the converted copies fill their share of the cache");
            }
            claimedDisk += j;
            claimedCache += j;
        }
    }

    static /* synthetic */ long lambda$4(long[] jArr) {
        return jArr[0];
    }

    static void claimDisk(File file, long j, Limits limits2) throws IOException {
        synchronized (ROOM) {
            if ((file.getUsableSpace() - claimedDisk) - j < limits2.reserveBytes) {
                throw new OverBudget("the phone is nearly full");
            }
            claimedDisk += j;
        }
    }

    static void unclaim(long j, boolean z) {
        synchronized (ROOM) {
            claimedDisk -= j;
            if (z) {
                claimedCache -= j;
            }
        }
    }

    static long claimed() {
        long j;
        synchronized (ROOM) {
            j = claimedDisk + claimedCache;
        }
        return j;
    }

    static long converting(final File file) {
        Tracks tracksOf = Tracks.of(new Opener() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda0
            @Override // app.hushmessenger.extension.XheAudio.Opener
            public final void open(MediaExtractor mediaExtractor) throws IOException {
                mediaExtractor.setDataSource(file.getPath());
            }
        });
        return file.length() + ((((((tracksOf != null ? Math.max(0L, tracksOf.soundUs) : 0L) / 1000000) + 1) * 2) * 160000) / 8);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e6  */
    static boolean fix(File file) throws Throwable {
        Throwable th;
        String lowerCase = file.getName().toLowerCase(Locale.ROOT);
        if (!lowerCase.endsWith(".mp4") && !lowerCase.endsWith(".m4v")) {
            return false;
        }
        Limits limits2 = limits;
        File parentFile = file.getAbsoluteFile().getParentFile();
        clearLeftovers(parentFile, System.currentTimeMillis(), limits2);
        if (!needsFix(file)) {
            return dropSamsungBoxes(file);
        }
        if (file.length() > limits2.inputBytes) {
            throw new OverBudget("the shared video is bigger than a conversion takes");
        }
        long jConverting = converting(file);
        takeSlot();
        File file2 = null;
        try {
            claimDisk(parentFile, jConverting, limits2);
            try {
                Work work = new Work(limits2.workMs, parentFile, limits2.reserveBytes);
                File fileCreateTempFile = File.createTempFile(file.getName() + BESIDE, ".sound.mp4", parentFile);
                try {
                    File fileCreateTempFile2 = File.createTempFile(file.getName() + BESIDE, ".joined.mp4", parentFile);
                    reencode(file, fileCreateTempFile, work);
                    join(file, fileCreateTempFile, fileCreateTempFile2, work);
                    if (!repaired(fileCreateTempFile2, file)) {
                        throw new IOException("the converted video came out incomplete");
                    }
                    work.check();
                    if (!fileCreateTempFile2.renameTo(file)) {
                        throw new IOException("the converted video could not replace the copy");
                    }
                    WORKERS.release();
                    if (fileCreateTempFile != null) {
                        fileCreateTempFile.delete();
                    }
                    if (fileCreateTempFile2 != null) {
                        fileCreateTempFile2.delete();
                    }
                    unclaim(jConverting, false);
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    file2 = fileCreateTempFile;
                    WORKERS.release();
                    if (file2 != null) {
                        file2.delete();
                    }
                    if (file2 != 0) {
                        file2.delete();
                    }
                    unclaim(jConverting, false);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                WORKERS.release();
                if (file2 != null) {
                    file2.delete();
                }
                if (file2 != 0) {
                    file2.delete();
                }
                unclaim(jConverting, false);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            jConverting = 0;
        }
    }

    static void clearLeftovers(File file, long j, Limits limits2) {
        File[] fileArrListFiles = file == null ? null : file.listFiles(new FilenameFilter() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda2
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                return XheAudio.lambda$6(file2, str);
            }
        });
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (j - file2.lastModified() >= limits2.workMs * 2) {
                file2.delete();
            }
        }
    }

    static /* synthetic */ boolean lambda$6(File file, String str) {
        return str.contains(BESIDE) && (str.endsWith(".sound.mp4") || str.endsWith(".joined.mp4"));
    }

    static boolean needsFix(final File file) {
        return needsFix(new Opener() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda13
            @Override // app.hushmessenger.extension.XheAudio.Opener
            public final void open(MediaExtractor mediaExtractor) throws IOException {
                mediaExtractor.setDataSource(file.getPath());
            }
        });
    }

    static boolean needsFix(final Context context, final Uri uri) {
        return needsFix(new Opener() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda17
            @Override // app.hushmessenger.extension.XheAudio.Opener
            public final void open(MediaExtractor mediaExtractor) throws IOException {
                mediaExtractor.setDataSource(context, uri, (Map<String, String>) null);
            }
        });
    }

    private static boolean needsFix(Opener opener) {
        Tracks tracksOf = Tracks.of(opener);
        return tracksOf != null && tracksOf.pictures > 0 && tracksOf.sounds == 1 && tracksOf.xhe == 1;
    }

    static boolean repaired(final File file, final File file2) {
        Tracks tracksOf = Tracks.of(new Opener() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda14
            @Override // app.hushmessenger.extension.XheAudio.Opener
            public final void open(MediaExtractor mediaExtractor) throws IOException {
                mediaExtractor.setDataSource(file.getPath());
            }
        });
        Tracks tracksOf2 = Tracks.of(new Opener() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda15
            @Override // app.hushmessenger.extension.XheAudio.Opener
            public final void open(MediaExtractor mediaExtractor) throws IOException {
                mediaExtractor.setDataSource(file2.getPath());
            }
        });
        return tracksOf != null && tracksOf2 != null && tracksOf.pictures == tracksOf2.pictures && tracksOf.pictures > 0 && tracksOf.sounds == tracksOf2.sounds && tracksOf.sounds > 0 && tracksOf.xhe == 0 && lasts(tracksOf.pictureUs, tracksOf2.pictureUs) && lasts(tracksOf.soundUs, tracksOf2.soundUs);
    }

    static boolean lasts(long j, long j2) {
        return j2 <= 0 || j >= j2 - Math.max(SLACK_US, j2 / 100);
    }

    static final class Tracks {
        int pictures;
        int sounds;
        int xhe;
        long pictureUs = -1;
        long soundUs = -1;

        Tracks() {
        }

        static Tracks of(Opener opener) {
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                try {
                    opener.open(mediaExtractor);
                    Tracks tracks = new Tracks();
                    for (int i = 0; i < mediaExtractor.getTrackCount(); i++) {
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                        String string = trackFormat.getString("mime");
                        if (string != null) {
                            long j = trackFormat.containsKey("durationUs") ? trackFormat.getLong("durationUs") : -1L;
                            if (string.startsWith("video/")) {
                                tracks.pictures++;
                                tracks.pictureUs = Math.max(tracks.pictureUs, j);
                            }
                            if (string.startsWith("audio/")) {
                                tracks.sounds++;
                                tracks.soundUs = Math.max(tracks.soundUs, j);
                                if ("audio/mp4a-latm".equalsIgnoreCase(string) && XheAudio.objectType(trackFormat.getByteBuffer("csd-0")) == XheAudio.XHE_OBJECT_TYPE) {
                                    tracks.xhe++;
                                }
                            }
                        }
                    }
                    return tracks;
                } finally {
                    mediaExtractor.release();
                }
            } catch (IOException | IllegalArgumentException | SecurityException e) {
                mediaExtractor.release();
                return null;
            }
        }
    }

    static boolean hasSamsungBox(File file) {
        Throwable th = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                return !samsungBoxes(fileInputStream.getChannel()).isEmpty();
            } finally {
                fileInputStream.close();
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                try {
                    th.addSuppressed(th2);
                } catch (IOException e) {
                    return false;
                }
            }
            throw null;
        }
    }

    static boolean hasSamsungBox(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return false;
            }
            Throwable th = null;
            try {
                ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptorOpenFileDescriptor);
                try {
                    return !samsungBoxes(autoCloseInputStream.getChannel()).isEmpty();
                } finally {
                    autoCloseInputStream.close();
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
        } catch (IOException | SecurityException e) {
            return false;
        }
    }

    static boolean dropSamsungBoxes(File file) throws IOException {
        if (!hasSamsungBox(file)) {
            return false;
        }
        Throwable th = null;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                List<Long> listSamsungBoxes = samsungBoxes(channel);
                Iterator<Long> it = listSamsungBoxes.iterator();
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(FREE);
                    while (byteBufferWrap.hasRemaining()) {
                        channel.write(byteBufferWrap, 4 + jLongValue + ((long) byteBufferWrap.position()));
                    }
                }
                return !listSamsungBoxes.isEmpty();
            } finally {
                randomAccessFile.close();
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

    static List<Long> samsungBoxes(FileChannel fileChannel) throws IOException {
        ArrayList arrayList = new ArrayList();
        walk(fileChannel, arrayList);
        return arrayList;
    }

    static boolean whole(File file) throws ClosedByInterruptException {
        Throwable th = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileChannel channel = fileInputStream.getChannel();
                return walk(channel, new ArrayList()) == channel.size();
            } finally {
                fileInputStream.close();
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                try {
                    th.addSuppressed(th2);
                } catch (ClosedByInterruptException e) {
                    throw e;
                } catch (IOException e2) {
                    return false;
                }
            }
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0087  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x0086 A[EDGE_INSN: B:54:0x0086->B:38:0x0086 BREAK  A[LOOP:0: B:6:0x0019->B:43:0x0098], SYNTHETIC] */
    private static long walk(FileChannel fileChannel, List<Long> list) throws IOException {
        long size = fileChannel.size();
        long j = 8;
        long j2 = -1;
        if (size < 8) {
            return -1L;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(ROOM_ROUNDS);
        int i = 0;
        int i2 = 0;
        long j3 = 0;
        while (true) {
            long j4 = size - j3;
            if (j4 < j) {
                break;
            }
            long j5 = j;
            if (i2 == MOST_BOXES) {
                return size;
            }
            if (j4 < 16) {
            }
            while (byteBufferAllocate.hasRemaining()) {
                long j6 = j2;
                if (fileChannel.read(byteBufferAllocate, ((long) byteBufferAllocate.position()) + j3) < 0) {
                    return j3;
                }
                j2 = j6;
                i = 0;
            }
            long j7 = j2;
            long j8 = ((long) byteBufferAllocate.getInt(i)) & 4294967295L;
            int i3 = byteBufferAllocate.getInt(4);
            if (i2 == 0 && i3 != FILE_TYPE_BOX) {
                return j7;
            }
            if (j8 != 1) {
                if (j8 != 0) {
                    if (j8 >= j5) {
                        break;
                    }
                    break;
                }
                j8 = j4;
                if (j8 > j4) {
                    break;
                    break;
                }
                if (i3 == SAMSUNG_BOX) {
                    list.add(Long.valueOf(j3));
                }
                j3 += j8;
                i2++;
                j = j5;
                j2 = j7;
                i = 0;
            } else {
                if (byteBufferAllocate.limit() < ROOM_ROUNDS) {
                    break;
                }
                j8 = byteBufferAllocate.getLong(8);
                if (j8 < 16) {
                    break;
                }
                if (j8 > j4) {
                    break;
                }
                if (i3 == SAMSUNG_BOX) {
                    list.add(Long.valueOf(j3));
                }
                j3 += j8;
                i2++;
                j = j5;
                j2 = j7;
                i = 0;
            }
        }
        return j3;
    }

    static int objectType(ByteBuffer byteBuffer) {
        if (byteBuffer == null || byteBuffer.remaining() < 1) {
            return -1;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        int i = byteBufferDuplicate.get() & 255;
        int i2 = i >>> 3;
        if (i2 != 31) {
            return i2;
        }
        if (!byteBufferDuplicate.hasRemaining()) {
            return -1;
        }
        return (((byteBufferDuplicate.get() & 255) >>> 5) | ((i & 7) << 3)) + 32;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0280 A[Catch: all -> 0x0309, TryCatch #8 {all -> 0x0309, blocks: (B:95:0x0248, B:96:0x025c, B:97:0x0273, B:98:0x027b, B:101:0x0280, B:103:0x028a, B:105:0x0290, B:107:0x02a9, B:110:0x02e1, B:112:0x02e7, B:132:0x0337, B:135:0x0340, B:160:0x03b1, B:161:0x03cb, B:158:0x03ab, B:136:0x0352, B:137:0x035a, B:139:0x035d, B:144:0x036d, B:148:0x0375, B:149:0x038e, B:150:0x0396, B:151:0x0397, B:114:0x02f4, B:115:0x02fc, B:116:0x02fd, B:117:0x0305, B:124:0x0318), top: B:213:0x0248 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x028a A[Catch: all -> 0x0309, TryCatch #8 {all -> 0x0309, blocks: (B:95:0x0248, B:96:0x025c, B:97:0x0273, B:98:0x027b, B:101:0x0280, B:103:0x028a, B:105:0x0290, B:107:0x02a9, B:110:0x02e1, B:112:0x02e7, B:132:0x0337, B:135:0x0340, B:160:0x03b1, B:161:0x03cb, B:158:0x03ab, B:136:0x0352, B:137:0x035a, B:139:0x035d, B:144:0x036d, B:148:0x0375, B:149:0x038e, B:150:0x0396, B:151:0x0397, B:114:0x02f4, B:115:0x02fc, B:116:0x02fd, B:117:0x0305, B:124:0x0318), top: B:213:0x0248 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0290 A[Catch: all -> 0x0309, TryCatch #8 {all -> 0x0309, blocks: (B:95:0x0248, B:96:0x025c, B:97:0x0273, B:98:0x027b, B:101:0x0280, B:103:0x028a, B:105:0x0290, B:107:0x02a9, B:110:0x02e1, B:112:0x02e7, B:132:0x0337, B:135:0x0340, B:160:0x03b1, B:161:0x03cb, B:158:0x03ab, B:136:0x0352, B:137:0x035a, B:139:0x035d, B:144:0x036d, B:148:0x0375, B:149:0x038e, B:150:0x0396, B:151:0x0397, B:114:0x02f4, B:115:0x02fc, B:116:0x02fd, B:117:0x0305, B:124:0x0318), top: B:213:0x0248 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02a9 A[Catch: all -> 0x0309, TRY_LEAVE, TryCatch #8 {all -> 0x0309, blocks: (B:95:0x0248, B:96:0x025c, B:97:0x0273, B:98:0x027b, B:101:0x0280, B:103:0x028a, B:105:0x0290, B:107:0x02a9, B:110:0x02e1, B:112:0x02e7, B:132:0x0337, B:135:0x0340, B:160:0x03b1, B:161:0x03cb, B:158:0x03ab, B:136:0x0352, B:137:0x035a, B:139:0x035d, B:144:0x036d, B:148:0x0375, B:149:0x038e, B:150:0x0396, B:151:0x0397, B:114:0x02f4, B:115:0x02fc, B:116:0x02fd, B:117:0x0305, B:124:0x0318), top: B:213:0x0248 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x02e7 A[Catch: all -> 0x0309, TryCatch #8 {all -> 0x0309, blocks: (B:95:0x0248, B:96:0x025c, B:97:0x0273, B:98:0x027b, B:101:0x0280, B:103:0x028a, B:105:0x0290, B:107:0x02a9, B:110:0x02e1, B:112:0x02e7, B:132:0x0337, B:135:0x0340, B:160:0x03b1, B:161:0x03cb, B:158:0x03ab, B:136:0x0352, B:137:0x035a, B:139:0x035d, B:144:0x036d, B:148:0x0375, B:149:0x038e, B:150:0x0396, B:151:0x0397, B:114:0x02f4, B:115:0x02fc, B:116:0x02fd, B:117:0x0305, B:124:0x0318), top: B:213:0x0248 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0306  */
    /* JADX WARN: Code duplicated, block: B:121:0x0310  */
    /* JADX WARN: Code duplicated, block: B:126:0x0320  */
    /* JADX WARN: Code duplicated, block: B:134:0x033e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0340 A[Catch: all -> 0x0309, TryCatch #8 {all -> 0x0309, blocks: (B:95:0x0248, B:96:0x025c, B:97:0x0273, B:98:0x027b, B:101:0x0280, B:103:0x028a, B:105:0x0290, B:107:0x02a9, B:110:0x02e1, B:112:0x02e7, B:132:0x0337, B:135:0x0340, B:160:0x03b1, B:161:0x03cb, B:158:0x03ab, B:136:0x0352, B:137:0x035a, B:139:0x035d, B:144:0x036d, B:148:0x0375, B:149:0x038e, B:150:0x0396, B:151:0x0397, B:114:0x02f4, B:115:0x02fc, B:116:0x02fd, B:117:0x0305, B:124:0x0318), top: B:213:0x0248 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x035b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x035d A[Catch: all -> 0x0309, TryCatch #8 {all -> 0x0309, blocks: (B:95:0x0248, B:96:0x025c, B:97:0x0273, B:98:0x027b, B:101:0x0280, B:103:0x028a, B:105:0x0290, B:107:0x02a9, B:110:0x02e1, B:112:0x02e7, B:132:0x0337, B:135:0x0340, B:160:0x03b1, B:161:0x03cb, B:158:0x03ab, B:136:0x0352, B:137:0x035a, B:139:0x035d, B:144:0x036d, B:148:0x0375, B:149:0x038e, B:150:0x0396, B:151:0x0397, B:114:0x02f4, B:115:0x02fc, B:116:0x02fd, B:117:0x0305, B:124:0x0318), top: B:213:0x0248 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0367  */
    /* JADX WARN: Code duplicated, block: B:142:0x036a  */
    /* JADX WARN: Code duplicated, block: B:148:0x0375 A[Catch: all -> 0x0309, TryCatch #8 {all -> 0x0309, blocks: (B:95:0x0248, B:96:0x025c, B:97:0x0273, B:98:0x027b, B:101:0x0280, B:103:0x028a, B:105:0x0290, B:107:0x02a9, B:110:0x02e1, B:112:0x02e7, B:132:0x0337, B:135:0x0340, B:160:0x03b1, B:161:0x03cb, B:158:0x03ab, B:136:0x0352, B:137:0x035a, B:139:0x035d, B:144:0x036d, B:148:0x0375, B:149:0x038e, B:150:0x0396, B:151:0x0397, B:114:0x02f4, B:115:0x02fc, B:116:0x02fd, B:117:0x0305, B:124:0x0318), top: B:213:0x0248 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:155:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:157:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:158:0x03ab A[Catch: all -> 0x0309, TryCatch #8 {all -> 0x0309, blocks: (B:95:0x0248, B:96:0x025c, B:97:0x0273, B:98:0x027b, B:101:0x0280, B:103:0x028a, B:105:0x0290, B:107:0x02a9, B:110:0x02e1, B:112:0x02e7, B:132:0x0337, B:135:0x0340, B:160:0x03b1, B:161:0x03cb, B:158:0x03ab, B:136:0x0352, B:137:0x035a, B:139:0x035d, B:144:0x036d, B:148:0x0375, B:149:0x038e, B:150:0x0396, B:151:0x0397, B:114:0x02f4, B:115:0x02fc, B:116:0x02fd, B:117:0x0305, B:124:0x0318), top: B:213:0x0248 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x0248 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x027c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x023c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x02fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x02f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0352 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x038e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x03cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x03b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0231  */
    /* JADX WARN: Code duplicated, block: B:91:0x023e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0240  */
    /* JADX WARN: Code duplicated, block: B:93:0x0242  */
    static void reencode(File file, File file2, Work work) throws IOException {
        MediaExtractor mediaExtractor;
        final MediaCodec mediaCodecCreateByCodecName;
        final MediaCodec mediaCodecStartEncoder;
        Throwable thAttempt;
        long j;
        boolean z;
        ByteBuffer byteBuffer;
        long j2;
        int i;
        int i2;
        String str;
        String str2;
        int iDequeueInputBuffer;
        int iDequeueOutputBuffer;
        int i3;
        ByteBuffer outputBuffer;
        boolean z2;
        boolean z3;
        int i4;
        int iDequeueInputBuffer2;
        ByteBuffer inputBuffer;
        int i5;
        MediaCodec mediaCodec;
        int iDequeueInputBuffer3;
        boolean z4;
        String str3 = "channel-count";
        String str4 = "sample-rate";
        MediaMuxer mediaMuxer = null;
        Throwable thAttempt2 = null;
        int i6 = 0;
        try {
            mediaExtractor = new MediaExtractor();
            try {
                try {
                    mediaExtractor.setDataSource(file.getPath());
                    MediaFormat mediaFormatSoundTrack = soundTrack(mediaExtractor);
                    if (mediaFormatSoundTrack != null) {
                        int i7 = 2;
                        mediaFormatSoundTrack.setInteger("pcm-encoding", 2);
                        String strFindDecoderForFormat = new MediaCodecList(0).findDecoderForFormat(mediaFormatSoundTrack);
                        if (strFindDecoderForFormat != null) {
                            try {
                                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(strFindDecoderForFormat);
                            } catch (Throwable th) {
                                thAttempt = th;
                                mediaCodecCreateByCodecName = null;
                                mediaCodecStartEncoder = null;
                            }
                        } else {
                            mediaCodecCreateByCodecName = MediaCodec.createDecoderByType(mediaFormatSoundTrack.getString("mime"));
                        }
                        try {
                            mediaCodecCreateByCodecName.configure(mediaFormatSoundTrack, (Surface) null, (MediaCrypto) null, 0);
                            mediaCodecCreateByCodecName.start();
                            mediaMuxer = new MediaMuxer(file2.getPath(), 0);
                            try {
                                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                mediaCodecStartEncoder = null;
                                ByteBuffer byteBuffer2 = null;
                                int i8 = 0;
                                boolean z5 = false;
                                i6 = 0;
                                boolean z6 = false;
                                int i9 = 0;
                                boolean z7 = false;
                                boolean z8 = false;
                                int i10 = 0;
                                int i11 = -1;
                                long jMax = 0;
                                int i12 = -1;
                                while (!z5) {
                                    try {
                                        work.check();
                                        long j3 = jUptimeMillis;
                                        boolean z9 = true;
                                        if (!z6 && (iDequeueInputBuffer3 = mediaCodecCreateByCodecName.dequeueInputBuffer(10000L)) >= 0) {
                                            ByteBuffer inputBuffer2 = mediaCodecCreateByCodecName.getInputBuffer(iDequeueInputBuffer3);
                                            int sampleData = inputBuffer2 == null ? -1 : mediaExtractor.readSampleData(inputBuffer2, i6);
                                            if (sampleData < 0) {
                                                mediaCodecStartEncoder = mediaCodecStartEncoder;
                                                i8 = i8;
                                                mediaExtractor = mediaExtractor;
                                                j = 0;
                                                try {
                                                    mediaCodecCreateByCodecName.queueInputBuffer(iDequeueInputBuffer3, 0, 0, 0L, 4);
                                                    z4 = true;
                                                } catch (Throwable th2) {
                                                    thAttempt = th2;
                                                    mediaCodecStartEncoder = mediaCodecStartEncoder;
                                                }
                                            } else {
                                                mediaCodecStartEncoder = mediaCodecStartEncoder;
                                                i8 = i8;
                                                mediaExtractor = mediaExtractor;
                                                j = 0;
                                                mediaCodecCreateByCodecName.queueInputBuffer(iDequeueInputBuffer3, 0, sampleData, Math.max(0L, mediaExtractor.getSampleTime()), 0);
                                                mediaExtractor.advance();
                                                z4 = z6;
                                            }
                                            z = true;
                                            z6 = z4;
                                            if (byteBuffer2 == null) {
                                                i8 = i8;
                                                byteBuffer = byteBuffer2;
                                                j2 = jMax;
                                                i = i12;
                                                mediaCodecStartEncoder = mediaCodecStartEncoder;
                                                z7 = z7;
                                            } else {
                                                i8 = i8;
                                                byteBuffer = byteBuffer2;
                                                j2 = jMax;
                                                i = i12;
                                                mediaCodecStartEncoder = mediaCodecStartEncoder;
                                                z7 = z7;
                                            }
                                            if (mediaCodecStartEncoder == null) {
                                                if (byteBuffer != null) {
                                                    str = str3;
                                                    iDequeueInputBuffer2 = mediaCodecStartEncoder.dequeueInputBuffer(10000L);
                                                    if (iDequeueInputBuffer2 >= 0) {
                                                        inputBuffer = mediaCodecStartEncoder.getInputBuffer(iDequeueInputBuffer2);
                                                        if (inputBuffer != null) {
                                                            throw new IOException("the encoder gave no input buffer");
                                                        }
                                                        int iMin = Math.min(inputBuffer.remaining(), byteBuffer.remaining());
                                                        i5 = iMin - (iMin % i7);
                                                        if (i5 > 0) {
                                                            throw new IOException("the encoder's input buffer holds no whole frame");
                                                        }
                                                        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                                                        inputBuffer.put(byteBufferDuplicate);
                                                        str2 = str4;
                                                        long j4 = j2 + ((((long) (i5 / i7)) * 1000000) / ((long) i8));
                                                        mediaCodec = mediaCodecStartEncoder;
                                                        mediaCodec.queueInputBuffer(iDequeueInputBuffer2, 0, i5, j2, 0);
                                                        if (!byteBuffer.hasRemaining()) {
                                                            mediaCodecCreateByCodecName.releaseOutputBuffer(i, false);
                                                            byteBuffer = null;
                                                            i = -1;
                                                        }
                                                        j2 = j4;
                                                        z = true;
                                                        z8 = z8;
                                                    } else {
                                                        str2 = str4;
                                                        z8 = z8;
                                                    }
                                                } else {
                                                    str = str3;
                                                    str2 = str4;
                                                    z8 = z8;
                                                    z8 = z8;
                                                    if (z7) {
                                                        iDequeueInputBuffer = mediaCodecStartEncoder.dequeueInputBuffer(10000L);
                                                        z8 = z8;
                                                        if (iDequeueInputBuffer >= 0) {
                                                            mediaCodecStartEncoder.queueInputBuffer(iDequeueInputBuffer, 0, 0, j2, 4);
                                                            z = true;
                                                            z8 = true;
                                                        }
                                                    }
                                                }
                                                iDequeueOutputBuffer = mediaCodecStartEncoder.dequeueOutputBuffer(bufferInfo, 10000L);
                                                if (iDequeueOutputBuffer == -2) {
                                                    if (i6 == 0) {
                                                        throw new IOException("the encoder changed its format twice");
                                                    }
                                                    int iAddTrack = mediaMuxer.addTrack(mediaCodecStartEncoder.getOutputFormat());
                                                    mediaMuxer.start();
                                                    i11 = iAddTrack;
                                                    i6 = 1;
                                                    i3 = 0;
                                                    z5 = z5;
                                                } else if (iDequeueOutputBuffer >= 0) {
                                                    outputBuffer = mediaCodecStartEncoder.getOutputBuffer(iDequeueOutputBuffer);
                                                    if ((bufferInfo.flags & 2) != 0) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    if (outputBuffer != null) {
                                                        if (i6 != 0) {
                                                            throw new IOException("the encoder gave sound before its format");
                                                        }
                                                        mediaMuxer.writeSampleData(i11, outputBuffer, bufferInfo);
                                                        i9++;
                                                    }
                                                    i3 = 0;
                                                    mediaCodecStartEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                                    z3 = z5;
                                                    if ((bufferInfo.flags & 4) != 0) {
                                                        z3 = true;
                                                    }
                                                    z5 = z3;
                                                } else {
                                                    i3 = 0;
                                                    z9 = z;
                                                    z5 = z5;
                                                }
                                                if (z9) {
                                                    i4 = i3;
                                                } else {
                                                    i4 = i10 + 1;
                                                }
                                                if (z9) {
                                                    i6 = i3;
                                                    str4 = str2;
                                                    i12 = i;
                                                    jUptimeMillis = SystemClock.uptimeMillis();
                                                    i10 = i4;
                                                    str3 = str;
                                                    jMax = j2;
                                                    byteBuffer2 = byteBuffer;
                                                    thAttempt2 = null;
                                                } else {
                                                    stalled(j3, i4, "the re-encode");
                                                    i6 = i3;
                                                    str4 = str2;
                                                    i12 = i;
                                                    jUptimeMillis = j3;
                                                    i10 = i4;
                                                    str3 = str;
                                                    jMax = j2;
                                                    byteBuffer2 = byteBuffer;
                                                    thAttempt2 = null;
                                                }
                                            } else {
                                                if (!z7) {
                                                    throw new IOException("the decoder gave no sound format");
                                                }
                                                if (z) {
                                                    i2 = 0;
                                                } else {
                                                    i2 = i10 + 1;
                                                }
                                                if (z) {
                                                    byteBuffer2 = byteBuffer;
                                                    i12 = i;
                                                    i10 = i2;
                                                    jUptimeMillis = SystemClock.uptimeMillis();
                                                    jMax = j2;
                                                    thAttempt2 = null;
                                                    i6 = 0;
                                                } else {
                                                    stalled(j3, i2, "the decoder");
                                                    byteBuffer2 = byteBuffer;
                                                    i12 = i;
                                                    i10 = i2;
                                                    jMax = j2;
                                                    thAttempt2 = null;
                                                    jUptimeMillis = j3;
                                                    i6 = 0;
                                                }
                                            }
                                            mediaExtractor = mediaExtractor;
                                            throw thAttempt;
                                        }
                                        j = 0;
                                        z = false;
                                        z6 = z6;
                                        if (byteBuffer2 == null || z7) {
                                            i8 = i8;
                                            byteBuffer = byteBuffer2;
                                            j2 = jMax;
                                            i = i12;
                                            mediaCodecStartEncoder = mediaCodecStartEncoder;
                                            z7 = z7;
                                        } else {
                                            int iDequeueOutputBuffer2 = mediaCodecCreateByCodecName.dequeueOutputBuffer(bufferInfo, 10000L);
                                            if (iDequeueOutputBuffer2 == -2) {
                                                MediaFormat outputFormat = mediaCodecCreateByCodecName.getOutputFormat();
                                                int integer = outputFormat.containsKey(str4) ? outputFormat.getInteger(str4) : 0;
                                                int integer2 = outputFormat.containsKey(str3) ? outputFormat.getInteger(str3) : 0;
                                                if (integer <= 0 || integer2 <= 0) {
                                                    throw new IOException("the decoder gave no sample rate or channel count");
                                                }
                                                if (mediaCodecStartEncoder == null) {
                                                    i8 = integer;
                                                    mediaCodecStartEncoder = startEncoder(integer, integer2);
                                                    i7 = integer2 * 2;
                                                } else {
                                                    sameFormat(integer, integer2, i8, i7);
                                                    i8 = i8;
                                                    mediaCodecStartEncoder = mediaCodecStartEncoder;
                                                }
                                                byteBuffer = byteBuffer2;
                                                j2 = jMax;
                                                i = i12;
                                                z = true;
                                                z7 = z7;
                                            } else if (iDequeueOutputBuffer2 >= 0) {
                                                boolean z10 = z7;
                                                if ((bufferInfo.flags & 4) != 0) {
                                                    z10 = true;
                                                }
                                                ByteBuffer outputBuffer2 = mediaCodecCreateByCodecName.getOutputBuffer(iDequeueOutputBuffer2);
                                                if (outputBuffer2 == null || bufferInfo.size <= 0) {
                                                    mediaCodecCreateByCodecName.releaseOutputBuffer(iDequeueOutputBuffer2, false);
                                                } else {
                                                    jMax = Math.max(j, bufferInfo.presentationTimeUs);
                                                    byteBuffer2 = outputBuffer2;
                                                    i12 = iDequeueOutputBuffer2;
                                                }
                                                i8 = i8;
                                                byteBuffer = byteBuffer2;
                                                j2 = jMax;
                                                i = i12;
                                                mediaCodecStartEncoder = mediaCodecStartEncoder;
                                                z = true;
                                                z7 = z10;
                                            } else {
                                                i8 = i8;
                                                byteBuffer = byteBuffer2;
                                                j2 = jMax;
                                                i = i12;
                                                mediaCodecStartEncoder = mediaCodecStartEncoder;
                                                z7 = z7;
                                            }
                                        }
                                        if (mediaCodecStartEncoder == null) {
                                            if (byteBuffer != null) {
                                                str = str3;
                                                iDequeueInputBuffer2 = mediaCodecStartEncoder.dequeueInputBuffer(10000L);
                                                if (iDequeueInputBuffer2 >= 0) {
                                                    inputBuffer = mediaCodecStartEncoder.getInputBuffer(iDequeueInputBuffer2);
                                                    if (inputBuffer != null) {
                                                        throw new IOException("the encoder gave no input buffer");
                                                    }
                                                    int iMin2 = Math.min(inputBuffer.remaining(), byteBuffer.remaining());
                                                    i5 = iMin2 - (iMin2 % i7);
                                                    if (i5 > 0) {
                                                        throw new IOException("the encoder's input buffer holds no whole frame");
                                                    }
                                                    ByteBuffer byteBufferDuplicate2 = byteBuffer.duplicate();
                                                    inputBuffer.put(byteBufferDuplicate2);
                                                    str2 = str4;
                                                    long j5 = j2 + ((((long) (i5 / i7)) * 1000000) / ((long) i8));
                                                    mediaCodec = mediaCodecStartEncoder;
                                                    try {
                                                        mediaCodec.queueInputBuffer(iDequeueInputBuffer2, 0, i5, j2, 0);
                                                        if (!byteBuffer.hasRemaining()) {
                                                            mediaCodecCreateByCodecName.releaseOutputBuffer(i, false);
                                                            byteBuffer = null;
                                                            i = -1;
                                                        }
                                                        j2 = j5;
                                                        z = true;
                                                        z8 = z8;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        mediaCodecStartEncoder = mediaCodec;
                                                        thAttempt = th;
                                                        mediaExtractor = mediaExtractor;
                                                        throw thAttempt;
                                                    }
                                                } else {
                                                    str2 = str4;
                                                    z8 = z8;
                                                }
                                            } else {
                                                str = str3;
                                                str2 = str4;
                                                z8 = z8;
                                                z8 = z8;
                                                if (z7 && !z8) {
                                                    iDequeueInputBuffer = mediaCodecStartEncoder.dequeueInputBuffer(10000L);
                                                    z8 = z8;
                                                    if (iDequeueInputBuffer >= 0) {
                                                        mediaCodecStartEncoder.queueInputBuffer(iDequeueInputBuffer, 0, 0, j2, 4);
                                                        z = true;
                                                        z8 = true;
                                                    }
                                                }
                                            }
                                            iDequeueOutputBuffer = mediaCodecStartEncoder.dequeueOutputBuffer(bufferInfo, 10000L);
                                            if (iDequeueOutputBuffer == -2) {
                                                if (i6 == 0) {
                                                    throw new IOException("the encoder changed its format twice");
                                                }
                                                int iAddTrack2 = mediaMuxer.addTrack(mediaCodecStartEncoder.getOutputFormat());
                                                mediaMuxer.start();
                                                i11 = iAddTrack2;
                                                i6 = 1;
                                                i3 = 0;
                                                z5 = z5;
                                            } else if (iDequeueOutputBuffer >= 0) {
                                                outputBuffer = mediaCodecStartEncoder.getOutputBuffer(iDequeueOutputBuffer);
                                                if ((bufferInfo.flags & 2) != 0) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                if (outputBuffer != null && bufferInfo.size > 0 && !z2) {
                                                    if (i6 != 0) {
                                                        throw new IOException("the encoder gave sound before its format");
                                                    }
                                                    mediaMuxer.writeSampleData(i11, outputBuffer, bufferInfo);
                                                    i9++;
                                                }
                                                i3 = 0;
                                                mediaCodecStartEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                                z3 = z5;
                                                if ((bufferInfo.flags & 4) != 0) {
                                                    z3 = true;
                                                }
                                                z5 = z3;
                                            } else {
                                                i3 = 0;
                                                z9 = z;
                                                z5 = z5;
                                            }
                                            if (z9) {
                                                i4 = i3;
                                            } else {
                                                i4 = i10 + 1;
                                            }
                                            if (z9) {
                                                i6 = i3;
                                                str4 = str2;
                                                i12 = i;
                                                jUptimeMillis = SystemClock.uptimeMillis();
                                                i10 = i4;
                                                str3 = str;
                                                jMax = j2;
                                                byteBuffer2 = byteBuffer;
                                                thAttempt2 = null;
                                            } else {
                                                stalled(j3, i4, "the re-encode");
                                                i6 = i3;
                                                str4 = str2;
                                                i12 = i;
                                                jUptimeMillis = j3;
                                                i10 = i4;
                                                str3 = str;
                                                jMax = j2;
                                                byteBuffer2 = byteBuffer;
                                                thAttempt2 = null;
                                            }
                                        } else {
                                            if (!z7) {
                                                throw new IOException("the decoder gave no sound format");
                                            }
                                            if (z) {
                                                i2 = 0;
                                            } else {
                                                i2 = i10 + 1;
                                            }
                                            if (z) {
                                                try {
                                                    byteBuffer2 = byteBuffer;
                                                    i12 = i;
                                                    i10 = i2;
                                                    jUptimeMillis = SystemClock.uptimeMillis();
                                                    jMax = j2;
                                                    thAttempt2 = null;
                                                    i6 = 0;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    thAttempt = th;
                                                    mediaExtractor = mediaExtractor;
                                                    throw thAttempt;
                                                }
                                            } else {
                                                stalled(j3, i2, "the decoder");
                                                byteBuffer2 = byteBuffer;
                                                i12 = i;
                                                i10 = i2;
                                                jMax = j2;
                                                thAttempt2 = null;
                                                jUptimeMillis = j3;
                                                i6 = 0;
                                            }
                                        }
                                        mediaExtractor = mediaExtractor;
                                        throw thAttempt;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        thAttempt = th;
                                        mediaMuxer = mediaMuxer;
                                        i6 = i6;
                                    }
                                }
                                if (i6 == 0 || i9 == 0) {
                                    try {
                                        throw new IOException("the re-encode made no sound");
                                    } catch (Throwable th6) {
                                        th = th6;
                                        thAttempt = th;
                                        mediaMuxer = mediaMuxer;
                                        i6 = i6;
                                        throw thAttempt;
                                    }
                                }
                                if (i6 != 0) {
                                    mediaMuxer.getClass();
                                    thAttempt2 = attempt(thAttempt2, new XheAudio$$ExternalSyntheticLambda4(mediaMuxer));
                                }
                                mediaMuxer.getClass();
                                Throwable thAttempt3 = attempt(thAttempt2, new XheAudio$$ExternalSyntheticLambda8(mediaMuxer));
                                if (mediaCodecStartEncoder != null) {
                                    mediaCodecStartEncoder.getClass();
                                    Throwable thAttempt4 = attempt(thAttempt3, new Step() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda6
                                        @Override // app.hushmessenger.extension.XheAudio.Step
                                        public final void run() {
                                            mediaCodecStartEncoder.stop();
                                        }
                                    });
                                    mediaCodecStartEncoder.getClass();
                                    thAttempt3 = attempt(thAttempt4, new Step() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda5
                                        @Override // app.hushmessenger.extension.XheAudio.Step
                                        public final void run() {
                                            mediaCodecStartEncoder.release();
                                        }
                                    });
                                }
                                if (mediaCodecCreateByCodecName != null) {
                                    mediaCodecCreateByCodecName.getClass();
                                    Throwable thAttempt5 = attempt(thAttempt3, new Step() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda6
                                        @Override // app.hushmessenger.extension.XheAudio.Step
                                        public final void run() {
                                            mediaCodecCreateByCodecName.stop();
                                        }
                                    });
                                    mediaCodecCreateByCodecName.getClass();
                                    thAttempt3 = attempt(thAttempt5, new Step() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda5
                                        @Override // app.hushmessenger.extension.XheAudio.Step
                                        public final void run() {
                                            mediaCodecCreateByCodecName.release();
                                        }
                                    });
                                }
                                mediaExtractor.getClass();
                                Throwable thAttempt6 = attempt(thAttempt3, new XheAudio$$ExternalSyntheticLambda7(mediaExtractor));
                                if (thAttempt6 != null) {
                                    throw new IOException("the re-encoded sound could not be finished: " + thAttempt6.getClass().getSimpleName(), thAttempt6);
                                }
                                return;
                            } catch (Throwable th7) {
                                th = th7;
                                mediaMuxer = mediaMuxer;
                                mediaCodecStartEncoder = null;
                                thAttempt = th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            mediaMuxer = null;
                        }
                    } else {
                        try {
                            throw new IOException("the video holds no sound track");
                        } catch (Throwable th9) {
                            th = th9;
                            i6 = 0;
                            mediaExtractor = mediaExtractor;
                        }
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
                throw thAttempt;
            } catch (Throwable th11) {
                if (mediaMuxer != null) {
                    if (i6 != 0) {
                        mediaMuxer.getClass();
                        thAttempt = attempt(thAttempt, new XheAudio$$ExternalSyntheticLambda4(mediaMuxer));
                    }
                    mediaMuxer.getClass();
                    thAttempt = attempt(thAttempt, new XheAudio$$ExternalSyntheticLambda8(mediaMuxer));
                }
                if (mediaCodecStartEncoder != null) {
                    mediaCodecStartEncoder.getClass();
                    Throwable thAttempt7 = attempt(thAttempt, new Step() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda6
                        @Override // app.hushmessenger.extension.XheAudio.Step
                        public final void run() {
                            mediaCodecStartEncoder.stop();
                        }
                    });
                    mediaCodecStartEncoder.getClass();
                    thAttempt = attempt(thAttempt7, new Step() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda5
                        @Override // app.hushmessenger.extension.XheAudio.Step
                        public final void run() {
                            mediaCodecStartEncoder.release();
                        }
                    });
                }
                if (mediaCodecCreateByCodecName != null) {
                    mediaCodecCreateByCodecName.getClass();
                    Throwable thAttempt8 = attempt(thAttempt, new Step() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda6
                        @Override // app.hushmessenger.extension.XheAudio.Step
                        public final void run() {
                            mediaCodecCreateByCodecName.stop();
                        }
                    });
                    mediaCodecCreateByCodecName.getClass();
                    thAttempt = attempt(thAttempt8, new Step() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda5
                        @Override // app.hushmessenger.extension.XheAudio.Step
                        public final void run() {
                            mediaCodecCreateByCodecName.release();
                        }
                    });
                }
                if (mediaExtractor != null) {
                    mediaExtractor.getClass();
                    attempt(thAttempt, new XheAudio$$ExternalSyntheticLambda7(mediaExtractor));
                }
                throw th11;
            }
            mediaMuxer = null;
        } catch (Throwable th12) {
            th = th12;
            mediaMuxer = null;
            mediaExtractor = null;
        }
        mediaCodecCreateByCodecName = null;
        mediaCodecStartEncoder = null;
        thAttempt = th;
    }

    static long startShift(boolean z, long j, boolean z2, long j2) {
        if (!z) {
            j = 0;
        }
        if (!z2) {
            j2 = 0;
        }
        long jMin = Math.min(j, j2);
        if (jMin < 0) {
            return -jMin;
        }
        return 0L;
    }

    static boolean takePicture(boolean z, long j, boolean z2, long j2) {
        if (z2) {
            return z && j <= j2;
        }
        return true;
    }

    static void join(File file, File file2, File file3, Work work) throws IOException {
        Throwable thAttempt;
        MediaMuxer mediaMuxer;
        MediaExtractor mediaExtractor = new MediaExtractor();
        MediaExtractor mediaExtractor2 = new MediaExtractor();
        Throwable th = null;
        boolean z = false;
        try {
            mediaExtractor.setDataSource(file.getPath());
            mediaExtractor2.setDataSource(file2.getPath());
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            while (i < mediaExtractor.getTrackCount()) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                String string = trackFormat.getString("mime");
                if (string != null && string.startsWith("video/")) {
                    mediaExtractor.selectTrack(i);
                    arrayList.add(Integer.valueOf(i));
                    arrayList2.add(trackFormat);
                }
                i++;
                th = null;
            }
            if (arrayList.isEmpty()) {
                throw new IOException("the video holds no picture track");
            }
            MediaFormat mediaFormatSoundTrack = soundTrack(mediaExtractor2);
            if (mediaFormatSoundTrack == null) {
                throw new IOException("the converted sound holds no track");
            }
            mediaMuxer = new MediaMuxer(file3.getPath(), 0);
            try {
                mediaMuxer.setOrientationHint(rotation(file));
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Integer.valueOf(mediaMuxer.addTrack((MediaFormat) it.next())));
                    th = null;
                }
                int iAddTrack = mediaMuxer.addTrack(mediaFormatSoundTrack);
                mediaMuxer.start();
                try {
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(SAMPLE_BYTES);
                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                    long jStartShift = startShift(mediaExtractor.getSampleTrackIndex() >= 0, mediaExtractor.getSampleTime(), mediaExtractor2.getSampleTrackIndex() >= 0, mediaExtractor2.getSampleTime());
                    while (true) {
                        work.check();
                        boolean z2 = mediaExtractor.getSampleTrackIndex() >= 0;
                        boolean z3 = mediaExtractor2.getSampleTrackIndex() >= 0;
                        if (!z2 && !z3) {
                            break;
                        }
                        boolean zTakePicture = takePicture(z2, mediaExtractor.getSampleTime(), z3, mediaExtractor2.getSampleTime());
                        MediaExtractor mediaExtractor3 = zTakePicture ? mediaExtractor : mediaExtractor2;
                        int iIntValue = zTakePicture ? ((Integer) arrayList3.get(arrayList.indexOf(Integer.valueOf(mediaExtractor3.getSampleTrackIndex())))).intValue() : iAddTrack;
                        MediaExtractor mediaExtractor4 = mediaExtractor3;
                        int sampleData = mediaExtractor4.readSampleData(byteBufferAllocateDirect, 0);
                        if (sampleData < 0) {
                            break;
                        }
                        bufferInfo.set(0, sampleData, mediaExtractor4.getSampleTime() + jStartShift, (mediaExtractor4.getSampleFlags() & 1) != 0 ? 1 : 0);
                        mediaMuxer.writeSampleData(iIntValue, byteBufferAllocateDirect, bufferInfo);
                        mediaExtractor4.advance();
                        th = null;
                    }
                    mediaMuxer.getClass();
                    Throwable thAttempt2 = attempt(th, new XheAudio$$ExternalSyntheticLambda4(mediaMuxer));
                    mediaMuxer.getClass();
                    Throwable thAttempt3 = attempt(thAttempt2, new XheAudio$$ExternalSyntheticLambda8(mediaMuxer));
                    mediaExtractor.getClass();
                    Throwable thAttempt4 = attempt(thAttempt3, new XheAudio$$ExternalSyntheticLambda7(mediaExtractor));
                    mediaExtractor2.getClass();
                    Throwable thAttempt5 = attempt(thAttempt4, new XheAudio$$ExternalSyntheticLambda7(mediaExtractor2));
                    if (thAttempt5 != null) {
                        throw new IOException("the converted video could not be finished: " + thAttempt5.getClass().getSimpleName(), thAttempt5);
                    }
                } catch (Throwable th2) {
                    thAttempt = th2;
                    z = true;
                    try {
                        throw thAttempt;
                    } catch (Throwable th3) {
                        if (mediaMuxer != null) {
                            if (z) {
                                mediaMuxer.getClass();
                                thAttempt = attempt(thAttempt, new XheAudio$$ExternalSyntheticLambda4(mediaMuxer));
                            }
                            mediaMuxer.getClass();
                            thAttempt = attempt(thAttempt, new XheAudio$$ExternalSyntheticLambda8(mediaMuxer));
                        }
                        mediaExtractor.getClass();
                        Throwable thAttempt6 = attempt(thAttempt, new XheAudio$$ExternalSyntheticLambda7(mediaExtractor));
                        mediaExtractor2.getClass();
                        attempt(thAttempt6, new XheAudio$$ExternalSyntheticLambda7(mediaExtractor2));
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                thAttempt = th4;
            }
        } catch (Throwable th5) {
            thAttempt = th5;
            mediaMuxer = null;
        }
    }

    static int rotation(File file) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(file.getPath());
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(24);
            int i = strExtractMetadata == null ? 0 : Integer.parseInt(strExtractMetadata.trim());
            return (i == 90 || i == 180 || i == 270) ? i : 0;
        } catch (RuntimeException e) {
            return 0;
        } finally {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e2) {
            }
        }
    }

    static void sameFormat(int i, int i2, int i3, int i4) throws IOException {
        if (i != i3 || i2 * 2 != i4) {
            throw new IOException("the decoder changed its sound format");
        }
    }

    static MediaCodec startEncoder(int i, int i2) throws IOException {
        final MediaCodec mediaCodecCreateEncoderByType;
        final MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", i, i2);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger("bitrate", BIT_RATE);
        String strFindEncoderForFormat = new MediaCodecList(0).findEncoderForFormat(mediaFormatCreateAudioFormat);
        if (strFindEncoderForFormat != null) {
            mediaCodecCreateEncoderByType = MediaCodec.createByCodecName(strFindEncoderForFormat);
        } else {
            mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("audio/mp4a-latm");
        }
        Runnable runnable = new Runnable() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                XheAudio.lambda$22(mediaCodecCreateEncoderByType, mediaFormatCreateAudioFormat);
            }
        };
        mediaCodecCreateEncoderByType.getClass();
        return (MediaCodec) startedOrReleased(mediaCodecCreateEncoderByType, runnable, new Runnable() { // from class: app.hushmessenger.extension.XheAudio$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                mediaCodecCreateEncoderByType.release();
            }
        });
    }

    static /* synthetic */ void lambda$22(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        mediaCodec.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
        mediaCodec.start();
    }

    static <T> T startedOrReleased(T t, Runnable runnable, Runnable runnable2) {
        try {
            runnable.run();
            return t;
        } catch (RuntimeException e) {
            try {
                runnable2.run();
            } catch (RuntimeException e2) {
                e.addSuppressed(e2);
            }
            throw e;
        }
    }

    private static void stalled(long j, int i, String str) throws IOException {
        if (SystemClock.uptimeMillis() - j > 10000 || i > STALL_ROUNDS) {
            throw new IOException(str + " stalled for 10 seconds");
        }
    }

    private static MediaFormat soundTrack(MediaExtractor mediaExtractor) {
        for (int i = 0; i < mediaExtractor.getTrackCount(); i++) {
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
            String string = trackFormat.getString("mime");
            if (string != null && string.startsWith("audio/")) {
                mediaExtractor.selectTrack(i);
                return trackFormat;
            }
        }
        return null;
    }

    private static Throwable attempt(Throwable th, Step step) {
        try {
            step.run();
            return th;
        } catch (Throwable th2) {
            return th != null ? th : th2;
        }
    }
}
