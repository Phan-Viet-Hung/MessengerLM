package app.hushmessenger.extension;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.StandardCopyOption;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class FontFile {
    static final String ADJUSTED = "hushmessenger-font-adjusted";
    static final int COLLECTION = 1953784678;
    private static final int FVAR = 1719034226;
    private static final int HEAD = 1751474532;
    private static final int HHEA = 1751672161;
    private static final int MAX_AXES = 64;
    static final long MAX_BYTES = 20971520;
    static final int MAX_MEGABYTES = 20;
    private static final int MAX_TABLES = 512;
    static final int MOST_EMPTY_READS = 16;
    static final String NAME = "hushmessenger-font";
    static final int OPENTYPE_CFF = 1330926671;
    private static final int OS2 = 1330851634;
    static final String PARTIAL = "hushmessenger-font.part";
    static final int SCALE_LEAST = 70;
    static final int SCALE_MOST = 160;
    static final int SCALE_STEP = 5;
    static final int SHIFT_MOST = 20;
    static final int SHIFT_STEP = 2;
    static final String SIZING = "hushmessenger-font-sizing";
    static final long SIZING_STALE_MS = 600000;
    static final int TRUETYPE = 65536;
    static final int TRUETYPE_APPLE = 1953658213;
    private static final int WGHT = 2003265652;
    static volatile File testFolder;
    static final Object LOCK = new Object();
    private static final Choice FILE_ONLY = new Choice() { // from class: app.hushmessenger.extension.FontFile.1
        @Override // app.hushmessenger.extension.FontFile.Choice
        public boolean save() {
            return true;
        }

        @Override // app.hushmessenger.extension.FontFile.Choice
        public void undo() {
        }
    };

    interface Check {
        boolean loads(File file);
    }

    interface Choice {
        boolean save();

        void undo();
    }

    enum Refusal {
        UNREADABLE,
        NOT_A_FONT,
        TOO_LARGE,
        WONT_LOAD,
        NOT_SAVED;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Refusal[] valuesCustom() {
            Refusal[] refusalArrValuesCustom = values();
            int length = refusalArrValuesCustom.length;
            Refusal[] refusalArr = new Refusal[length];
            System.arraycopy(refusalArrValuesCustom, 0, refusalArr, 0, length);
            return refusalArr;
        }
    }

    static final class Refused extends Exception {
        final Refusal reason;

        Refused(Refusal refusal, String str) {
            super(str);
            this.reason = refusal;
        }
    }

    private FontFile() {
    }

    static File file(Context context) {
        File filesDir = testFolder;
        if (filesDir == null) {
            filesDir = context.getFilesDir();
        }
        return new File(filesDir, NAME);
    }

    static boolean isFontTag(int i) {
        return i == TRUETYPE || i == TRUETYPE_APPLE || i == OPENTYPE_CFF || i == COLLECTION;
    }

    static void copy(InputStream inputStream, File file, Check check) throws Refused {
        copy(inputStream, file, check, FILE_ONLY);
    }

    static void copy(InputStream inputStream, File file, Check check, Choice choice) throws Refused {
        boolean zLoads;
        if (inputStream == null) {
            throw new Refused(Refusal.UNREADABLE, "No stream to read");
        }
        File fileNewPartial = null;
        try {
            byte[] bArr = new byte[4];
            int fully = readFully(inputStream, bArr);
            if (fully >= 4 && isFontTag(tagOf(bArr))) {
                fileNewPartial = newPartial(file.getParentFile());
                write(inputStream, bArr, fileNewPartial);
                close(inputStream);
                boolean zSave = false;
                try {
                    zLoads = check.loads(fileNewPartial);
                } catch (RuntimeException e) {
                    zLoads = false;
                }
                if (!zLoads) {
                    throw new Refused(Refusal.WONT_LOAD, "Android built no typeface from it");
                }
                synchronized (LOCK) {
                    try {
                        zSave = choice.save();
                    } catch (RuntimeException e2) {
                    }
                    if (!zSave) {
                        undo(choice);
                        throw new Refused(Refusal.NOT_SAVED, "The font file's name couldn't be saved");
                    }
                    try {
                        moveIn(fileNewPartial, file);
                    } catch (Refused e3) {
                        undo(choice);
                        throw e3;
                    }
                }
                close(inputStream);
                return;
            }
            throw new Refused(Refusal.NOT_A_FONT, fully < 4 ? "Shorter than a font header" : "No font tag");
        } catch (Throwable th) {
            close(inputStream);
            if (fileNewPartial != null) {
                fileNewPartial.delete();
            }
            throw th;
        }
    }

    private static void close(InputStream inputStream) {
        try {
            inputStream.close();
        } catch (IOException | RuntimeException e) {
        }
    }

    private static File newPartial(File file) throws Refused {
        try {
            if (file == null) {
                throw new IOException("No folder");
            }
            return File.createTempFile("hushmessenger-font.part-", null, file);
        } catch (IOException | RuntimeException e) {
            throw new Refused(Refusal.NOT_SAVED, e.getClass().getSimpleName());
        }
    }

    private static void undo(Choice choice) {
        try {
            choice.undo();
        } catch (RuntimeException e) {
        }
    }

    private static void moveIn(File file, File file2) throws Refused {
        try {
            Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException | RuntimeException e) {
            throw new Refused(Refusal.NOT_SAVED, e.getClass().getSimpleName());
        }
    }

    private static void write(InputStream inputStream, byte[] bArr, File file) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(bArr);
                    long length = bArr.length;
                    byte[] bArr2 = new byte[TRUETYPE];
                    int i = 0;
                    while (true) {
                        int i2 = read(inputStream, bArr2, 0, TRUETYPE);
                        if (i2 != -1) {
                            if (i2 == 0 && (i = i + 1) > MOST_EMPTY_READS) {
                                throw new Refused(Refusal.UNREADABLE, "Reads return nothing");
                            }
                            if (i2 > 0) {
                                i = 0;
                            }
                            length += (long) i2;
                            if (length > MAX_BYTES) {
                                throw new Refused(Refusal.TOO_LARGE, "Larger than 20971520 bytes");
                            }
                            fileOutputStream2.write(bArr2, 0, i2);
                        } else {
                            fileOutputStream2.close();
                            return;
                        }
                    }
                } catch (IOException e) {
                    e = e;
                    throw new Refused(Refusal.NOT_SAVED, e.getClass().getSimpleName());
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
        }
    }

    private static int read(InputStream inputStream, byte[] bArr, int i, int i2) throws Refused {
        if (Thread.currentThread().isInterrupted()) {
            throw new Refused(Refusal.UNREADABLE, "Stopped");
        }
        try {
            return inputStream.read(bArr, i, i2);
        } catch (IOException | RuntimeException e) {
            throw new Refused(Refusal.UNREADABLE, e.getClass().getSimpleName());
        }
    }

    private static int readFully(InputStream inputStream, byte[] bArr) throws Refused {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (i2 < bArr.length && (i = read(inputStream, bArr, i2, bArr.length - i2)) >= 0) {
            if (i == 0 && (i3 = i3 + 1) > MOST_EMPTY_READS) {
                throw new Refused(Refusal.UNREADABLE, "Reads return nothing");
            }
            i2 += i;
        }
        return i2;
    }

    private static int tagOf(byte[] bArr) {
        return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << MOST_EMPTY_READS) | ((bArr[2] & 255) << 8);
    }

    static float[] weightAxis(File file) throws Throwable {
        Throwable th;
        float[] fArr;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            long unsignedInt = 0;
            try {
                long j = 12;
                char c = 1;
                if (readInt(randomAccessFile, 0L) == COLLECTION) {
                    if (readInt(randomAccessFile, 8L) < 1) {
                        randomAccessFile.close();
                        return null;
                    }
                    unsignedInt = readUnsignedInt(randomAccessFile, 12L);
                }
                long j2 = 4;
                int unsignedShort = readUnsignedShort(randomAccessFile, unsignedInt + 4);
                if (unsignedShort > MAX_TABLES) {
                    randomAccessFile.close();
                    return null;
                }
                int i = 0;
                while (i < unsignedShort) {
                    long j3 = j;
                    long j4 = unsignedInt + j + (((long) i) * 16);
                    if (readInt(randomAccessFile, j4) == FVAR) {
                        long unsignedInt2 = readUnsignedInt(randomAccessFile, j4 + 8);
                        int unsignedShort2 = readUnsignedShort(randomAccessFile, unsignedInt2 + 4);
                        int unsignedShort3 = readUnsignedShort(randomAccessFile, 8 + unsignedInt2);
                        int unsignedShort4 = readUnsignedShort(randomAccessFile, 10 + unsignedInt2);
                        if (unsignedShort4 < 20 || unsignedShort3 > MAX_AXES) {
                            randomAccessFile.close();
                            return null;
                        }
                        int i2 = 0;
                        while (i2 < unsignedShort3) {
                            char c2 = c;
                            long j5 = j2;
                            long j6 = ((long) unsignedShort2) + unsignedInt2 + (((long) unsignedShort4) * ((long) i2));
                            if (readInt(randomAccessFile, j6) == WGHT) {
                                float f = readInt(randomAccessFile, j6 + j5) / 65536.0f;
                                float f2 = readInt(randomAccessFile, j6 + j3) / 65536.0f;
                                if (f < 1.0f || f2 > 1000.0f || f > f2) {
                                    fArr = null;
                                } else {
                                    fArr = new float[2];
                                    fArr[0] = f;
                                    fArr[c2] = f2;
                                }
                                randomAccessFile.close();
                                return fArr;
                            }
                            i2++;
                            c = c2;
                            j2 = j5;
                        }
                        randomAccessFile.close();
                        return null;
                    }
                    i++;
                    j = j3;
                }
                randomAccessFile.close();
                return null;
            } catch (Throwable th2) {
                th = th2;
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (Throwable th3) {
                    th = th3;
                    if (th == null) {
                        throw th;
                    }
                    if (th != th) {
                        try {
                            th.addSuppressed(th);
                        } catch (IOException | RuntimeException e) {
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

    static File adjusted(File file, int i, int i2) {
        File fileCreateTempFile;
        File parentFile = file.getParentFile();
        long length = file.length();
        if (parentFile == null || length <= 0 || length > MAX_BYTES) {
            return null;
        }
        String str = "hushmessenger-font-adjusted-" + i + "-" + (i2 + 20) + "-" + Long.toHexString(file.lastModified()) + "-" + length;
        File file2 = new File(parentFile, str);
        dropAdjusted(parentFile, str);
        if (file2.isFile() && file2.length() == length) {
            return file2;
        }
        try {
            byte[] allBytes = Files.readAllBytes(file.toPath());
            if (!adjust(allBytes, i, i2)) {
                return null;
            }
            fileCreateTempFile = File.createTempFile("hushmessenger-font-sizing-", null, parentFile);
            try {
                Files.write(fileCreateTempFile.toPath(), allBytes, new OpenOption[0]);
                Files.move(fileCreateTempFile.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
                return file2;
            } catch (IOException e) {
                e = e;
            } catch (OutOfMemoryError e2) {
                e = e2;
            } catch (RuntimeException e3) {
                e = e3;
            }
        } catch (IOException | OutOfMemoryError | RuntimeException e4) {
            e = e4;
            fileCreateTempFile = null;
        }
        if (fileCreateTempFile != null) {
            fileCreateTempFile.delete();
        }
        Log.w("MessengerLM", "custom_font: couldn't size the font file: " + e.getClass().getSimpleName());
        return null;
    }

    static void dropAdjusted(File file, final String str) {
        File[] fileArrListFiles;
        final long jCurrentTimeMillis = System.currentTimeMillis() - SIZING_STALE_MS;
        if (file == null) {
            fileArrListFiles = null;
        } else {
            final String str2 = "hushmessenger-font-adjusted-";
            final String str3 = "hushmessenger-font-sizing-";
            fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: app.hushmessenger.extension.FontFile$$ExternalSyntheticLambda0
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str4) {
                    return FontFile.lambda$0(str2, str, str3, jCurrentTimeMillis, file2, str4);
                }
            });
        }
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        }
    }

    static /* synthetic */ boolean lambda$0(String str, String str2, String str3, long j, File file, String str4) {
        return (str4.startsWith(str) && !str4.equals(str2)) || ((str4.startsWith(str3) || str4.startsWith(PARTIAL)) && new File(file, str4).lastModified() < j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v3 */
    static boolean adjust(byte[] bArr, int i, int i2) {
        int i3;
        ?? r16;
        ?? r2 = 0;
        int i4 = 0;
        if (i < SCALE_LEAST || i > SCALE_MOST) {
            return false;
        }
        if (Math.abs(i2) > 20) {
            return false;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        try {
            ?? r6 = 1;
            if (byteBufferWrap.getInt(0) != COLLECTION) {
                i3 = 0;
            } else {
                if (byteBufferWrap.getInt(8) < 1) {
                    return false;
                }
                i3 = byteBufferWrap.getInt(12);
            }
            if (isFontTag(byteBufferWrap.getInt(i3)) && byteBufferWrap.getInt(i3) != COLLECTION) {
                short s = 65535;
                int i5 = byteBufferWrap.getShort(i3 + 4) & 65535;
                if (i5 > MAX_TABLES) {
                    return false;
                }
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < i5) {
                    try {
                        r16 = i4;
                        int i10 = i3 + 12 + (i7 * MOST_EMPTY_READS);
                        int i11 = byteBufferWrap.getInt(i10);
                        int i12 = byteBufferWrap.getInt(i10 + 8);
                        int i13 = byteBufferWrap.getInt(i10 + 12);
                        if (i11 == HEAD || i11 == HHEA || i11 == OS2) {
                            if (i12 < 0 || i13 < 0 || i12 > bArr.length - i13) {
                                return r16;
                            }
                            if (i11 == HEAD && i13 >= 54) {
                                i6 = i12;
                            } else if (i11 == HHEA && i13 >= 36) {
                                i8 = i12;
                            } else if (i11 == OS2 && i13 >= 78) {
                                i9 = i12;
                            }
                        }
                        i7++;
                        i4 = r16 == true ? 1 : 0;
                        r6 = 1;
                        s = 65535;
                    } catch (IndexOutOfBoundsException e) {
                        return r16;
                    }
                }
                if (i6 < 0) {
                    return i4;
                }
                if (i8 < 0) {
                    return i4;
                }
                int i14 = i6 + 18;
                int i15 = byteBufferWrap.getShort(i14) & s;
                int iRound = Math.round((i15 * 100.0f) / i);
                if (i15 < MOST_EMPTY_READS || iRound < MOST_EMPTY_READS) {
                    return i4;
                }
                if (iRound > 16384) {
                    return i4;
                }
                int iRound2 = Math.round((iRound * i2) / 100.0f);
                int i16 = i8 + 4;
                int i17 = i8 + 6;
                int i18 = unset(byteBufferWrap, i16, i17) ? i4 : iRound2;
                int i19 = (i9 < 0 || unset(byteBufferWrap, i9 + 68, i9 + SCALE_LEAST)) ? i4 : iRound2;
                int i20 = (i9 < 0 || unset(byteBufferWrap, i9 + 74, i9 + 76)) ? i4 : iRound2;
                int[][] iArr = {new int[]{i6 + 38, iRound2}, new int[]{i6 + 42, iRound2}, new int[]{i16, i18}, new int[]{i17, i18}};
                int[][] iArr2 = i9 < 0 ? new int[i4][] : new int[][]{new int[]{i9 + 68, i19}, new int[]{i9 + SCALE_LEAST, i19}};
                int[][] iArr3 = i9 < 0 ? new int[i4][] : new int[][]{new int[]{i9 + 74, i20}, new int[]{i9 + 76, -i20}};
                int[][][] iArr4 = {iArr, iArr2};
                r2 = i4;
                for (int i21 = i4; i21 < 2; i21++) {
                    int[][] iArr5 = iArr4[i21];
                    int length = iArr5.length;
                    int i22 = r2 == true ? 1 : 0;
                    ?? r3 = r2;
                    while (i22 < length) {
                        int[] iArr6 = iArr5[i22];
                        r16 = r3;
                        if (!fits(byteBufferWrap.getShort(iArr6[r3]) + iArr6[r6], -32768, 32767)) {
                            return r16;
                        }
                        i22++;
                        r3 = r16 == true ? 1 : 0;
                    }
                    r2 = r3;
                }
                int length2 = iArr3.length;
                for (int i23 = r2 == true ? 1 : 0; i23 < length2; i23++) {
                    int[] iArr7 = iArr3[i23];
                    if (!fits((byteBufferWrap.getShort(iArr7[r2 == true ? 1 : 0]) & s) + iArr7[r6], r2 == true ? 1 : 0, s)) {
                        return r2;
                    }
                }
                byteBufferWrap.putShort(i14, (short) iRound);
                int[][][] iArr8 = {iArr, iArr2, iArr3};
                for (int i24 = r2 == true ? 1 : 0; i24 < 3; i24++) {
                    int[][] iArr9 = iArr8[i24];
                    int length3 = iArr9.length;
                    for (int i25 = r2 == true ? 1 : 0; i25 < length3; i25++) {
                        int[] iArr10 = iArr9[i25];
                        byteBufferWrap.putShort(iArr10[r2 == true ? 1 : 0], (short) (byteBufferWrap.getShort(iArr10[r2 == true ? 1 : 0]) + iArr10[r6]));
                    }
                }
                return r6;
            }
            return false;
        } catch (IndexOutOfBoundsException e2) {
            return r2;
        }
    }

    private static boolean unset(ByteBuffer byteBuffer, int i, int i2) {
        return byteBuffer.getShort(i) == 0 && byteBuffer.getShort(i2) == 0;
    }

    private static boolean fits(int i, int i2, int i3) {
        return i >= i2 && i <= i3;
    }

    private static int readInt(RandomAccessFile randomAccessFile, long j) throws IOException {
        randomAccessFile.seek(j);
        return randomAccessFile.readInt();
    }

    private static long readUnsignedInt(RandomAccessFile randomAccessFile, long j) throws IOException {
        return ((long) readInt(randomAccessFile, j)) & 4294967295L;
    }

    private static int readUnsignedShort(RandomAccessFile randomAccessFile, long j) throws IOException {
        randomAccessFile.seek(j);
        return randomAccessFile.readUnsignedShort();
    }
}
