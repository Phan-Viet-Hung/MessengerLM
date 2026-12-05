package app.hushmessenger.extension;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import android.util.Size;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.StandardCopyOption;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class HomeHeaderPicture {
    static final long MAX_BYTES = 20971520;
    static final int MAX_HEIGHT = 256;
    static final int MAX_MEGABYTES = 20;
    static final int MAX_WIDTH = 1024;
    static final String PARTIAL = "hushmessenger-home-header.png.part";

    enum Refusal {
        UNREADABLE,
        NOT_A_PICTURE,
        TOO_LARGE,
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

    private HomeHeaderPicture() {
    }

    static void copy(InputStream inputStream, File file, BooleanSupplier booleanSupplier) throws Throwable {
        copy(inputStream, file, booleanSupplier, MAX_WIDTH, MAX_HEIGHT, new ChoiceFiles$$ExternalSyntheticLambda1());
    }

    static void copy(InputStream inputStream, File file, BooleanSupplier booleanSupplier, int i, int i2, Runnable runnable) throws Throwable {
        if (inputStream == null) {
            throw new Refused(Refusal.UNREADABLE, "No stream to read");
        }
        File filePartial = partial(file);
        boolean z = false;
        try {
            Bitmap bitmapShrink = shrink(readAll(inputStream), i, i2);
            try {
                write(bitmapShrink, filePartial);
                bitmapShrink.recycle();
                if (!booleanSupplier.getAsBoolean()) {
                    throw new Refused(Refusal.NOT_SAVED, "Given up on");
                }
                try {
                    Files.move(filePartial.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                    try {
                        runnable.run();
                        try {
                            inputStream.close();
                        } catch (IOException | RuntimeException e) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        try {
                            inputStream.close();
                        } catch (IOException e2) {
                        } catch (RuntimeException e3) {
                        }
                        if (!z) {
                            filePartial.delete();
                            throw th;
                        }
                        throw th;
                    }
                } catch (IOException | RuntimeException e4) {
                    throw new Refused(Refusal.NOT_SAVED, e4.getClass().getSimpleName());
                }
            } catch (Throwable th2) {
                bitmapShrink.recycle();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    static byte[] keep(File file) {
        try {
            if (!file.isFile() || file.length() > MAX_BYTES) {
                return null;
            }
            return Files.readAllBytes(file.toPath());
        } catch (IOException | RuntimeException e) {
            return null;
        }
    }

    static File partial(File file) {
        return new File(file.getParentFile(), file.getName() + ".part");
    }

    static boolean restore(byte[] bArr, File file) {
        return restore(bArr, file, new ChoiceFiles$$ExternalSyntheticLambda1());
    }

    static boolean restore(byte[] bArr, File file, Runnable runnable) {
        File filePartial = partial(file);
        try {
            Files.write(filePartial.toPath(), bArr, new OpenOption[0]);
            Files.move(filePartial.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            runnable.run();
            return true;
        } catch (IOException | RuntimeException e) {
            Log.w("MessengerLM", "Can't put the header picture back: " + e.getClass().getSimpleName());
            filePartial.delete();
            return false;
        }
    }

    static boolean remove(File file) {
        return remove(file, new ChoiceFiles$$ExternalSyntheticLambda1());
    }

    static boolean remove(File file, Runnable runnable) {
        boolean z = !file.exists() || file.delete();
        runnable.run();
        return z;
    }

    static int[] fit(int i, int i2) {
        return fit(i, i2, MAX_WIDTH, MAX_HEIGHT);
    }

    static int[] fit(int i, int i2, int i3, int i4) {
        float f = i;
        float f2 = i2;
        float fMin = Math.min(1.0f, Math.min(i3 / f, i4 / f2));
        return new int[]{Math.max(1, Math.round(f * fMin)), Math.max(1, Math.round(f2 * fMin))};
    }

    static Bitmap shrink(byte[] bArr) throws Refused {
        return shrink(bArr, MAX_WIDTH, MAX_HEIGHT);
    }

    static Bitmap shrink(byte[] bArr, final int i, final int i2) throws Refused {
        try {
            Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(ByteBuffer.wrap(bArr)), new ImageDecoder.OnHeaderDecodedListener() { // from class: app.hushmessenger.extension.HomeHeaderPicture$$ExternalSyntheticLambda0
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    HomeHeaderPicture.lambda$3(i, i2, imageDecoder, imageInfo, source);
                }
            });
            if (bitmapDecodeBitmap.getWidth() <= 0 || bitmapDecodeBitmap.getHeight() <= 0) {
                throw new Refused(Refusal.NOT_A_PICTURE, "Decoded to nothing");
            }
            return bitmapDecodeBitmap;
        } catch (IOException | RuntimeException e) {
            throw new Refused(Refusal.NOT_A_PICTURE, e.getClass().getSimpleName());
        }
    }

    static /* synthetic */ void lambda$3(int i, int i2, ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        imageDecoder.setAllocator(1);
        Size size = imageInfo.getSize();
        int[] iArrFit = fit(size.getWidth(), size.getHeight(), i, i2);
        if (iArrFit[0] != size.getWidth() || iArrFit[1] != size.getHeight()) {
            imageDecoder.setTargetSize(iArrFit[0], iArrFit[1]);
        }
    }

    static byte[] readAll(InputStream inputStream) throws Refused {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[65536];
        long j = 0;
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    if (j == 0) {
                        throw new Refused(Refusal.NOT_A_PICTURE, "Empty file");
                    }
                    return byteArrayOutputStream.toByteArray();
                }
                j += (long) i;
                if (j > MAX_BYTES) {
                    throw new Refused(Refusal.TOO_LARGE, "Larger than 20971520 bytes");
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } catch (IOException | RuntimeException e) {
                throw new Refused(Refusal.UNREADABLE, e.getClass().getSimpleName());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Throwable] */
    private static void write(Bitmap bitmap, File file) throws Refused {
        ?? r0 = 0;
        r0 = 0;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                    r0 = "The PNG wasn't written";
                    throw new Refused(Refusal.NOT_SAVED, "The PNG wasn't written");
                }
            } finally {
                fileOutputStream.close();
            }
        } catch (Throwable th) {
            if (r0 == 0) {
                throw th;
            }
            if (r0 != th) {
                try {
                    r0.addSuppressed(th);
                } catch (IOException e) {
                    throw new Refused(Refusal.NOT_SAVED, e.getClass().getSimpleName());
                }
            }
            throw r0;
        }
    }
}
