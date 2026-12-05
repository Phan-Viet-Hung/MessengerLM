package app.hushmessenger.extension;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.file.Files;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class HomeHeader {
    static final float DEFAULT_BOTTOM = 0.76f;
    static final float DEFAULT_TOP = 0.375f;
    static final int FALLBACK_HEIGHT_DP = 24;
    static final String KEY = "home_header";
    static final int MAX_LENGTH = 30;
    static final int MAX_SAMPLES = 16;
    static final float MAX_WIDTH_SHARE = 0.55f;
    static final int MESSENGER_BLUE = -16226561;
    static final String PICTURE = "hushmessenger-home-header.png";
    static final String TEXT = "home_header_text";
    private static Bitmap picture;
    private static final Map<Drawable, Drawable> marks = new WeakHashMap();
    private static final Map<Drawable, String> signatures = new WeakHashMap();
    private static long pictureModified = -1;
    private static long pictureLength = -1;
    private static final AtomicBoolean WARMING = new AtomicBoolean();

    private HomeHeader() {
    }

    public static Drawable dress(Drawable drawable) throws PackageManager.NameNotFoundException {
        File file = null;
        if (drawable == null) {
            return null;
        }
        try {
            if (!Settings.wouldUse(KEY)) {
                return drawable;
            }
            Context context = Settings.appContext;
            if (context != null) {
                file = file(context);
            }
            String strSignature = signature(file);
            if (strSignature == null) {
                return drawable;
            }
            synchronized (marks) {
                Drawable drawableMake = marks.get(drawable);
                if (drawableMake == null || !strSignature.equals(signatures.get(drawable))) {
                    drawableMake = make(drawable, file, strSignature);
                    if (drawableMake == null) {
                        return drawable;
                    }
                    marks.put(drawable, drawableMake);
                    signatures.put(drawable, strSignature);
                }
                Settings.activeAt.put(KEY, Long.valueOf(System.currentTimeMillis()));
                return drawableMake;
            }
        } catch (OutOfMemoryError | RuntimeException e) {
            Settings.hookFailed(KEY, "Can't put your home header in", e);
            return drawable;
        }
    }

    static String signature(File file) {
        if (file != null && file.isFile()) {
            return "picture\n" + file.lastModified() + "\n" + file.length();
        }
        SharedPreferences sharedPreferences = Settings.preferences;
        String strClean = clean(sharedPreferences == null ? null : sharedPreferences.getString(TEXT, ""));
        if (strClean.isEmpty()) {
            return null;
        }
        return "text\n" + strClean;
    }

    static String inUse(Context context) {
        String strSignature;
        return (Settings.wouldUse(KEY) && (strSignature = signature(file(context))) != null) ? strSignature : "";
    }

    static File file(Context context) {
        return new File(context.getFilesDir(), PICTURE);
    }

    private static Drawable make(Drawable drawable, File file, String str) throws Throwable {
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicHeight <= 0) {
            intrinsicHeight = Math.round(Resources.getSystem().getDisplayMetrics().density * 24.0f);
        }
        int i = intrinsicHeight;
        int iRound = Math.round(Resources.getSystem().getDisplayMetrics().widthPixels * MAX_WIDTH_SHARE);
        Look look = look(drawable);
        if (str.startsWith("picture\n")) {
            Bitmap bitmapLoad = load(file);
            if (bitmapLoad != null) {
                return new PictureMark(bitmapLoad, i, iRound, look, drawable);
            }
            SharedPreferences sharedPreferences = Settings.preferences;
            String strClean = clean(sharedPreferences == null ? null : sharedPreferences.getString(TEXT, ""));
            if (!strClean.isEmpty()) {
                return new TextMark(strClean, i, iRound, look, drawable);
            }
            return null;
        }
        return new TextMark(str.substring(5), i, iRound, look, drawable);
    }

    private static Bitmap load(File file) {
        long jLastModified = file.lastModified();
        long length = file.length();
        if (picture != null && jLastModified == pictureModified && length == pictureLength) {
            return picture;
        }
        Bitmap bitmapDecode = decode(file);
        if (bitmapDecode == null) {
            Log.w("MessengerLM", "The home header picture won't decode, so the words or wordmark stay");
            return null;
        }
        picture = bitmapDecode;
        pictureModified = jLastModified;
        pictureLength = length;
        return bitmapDecode;
    }

    private static Bitmap decode(File file) {
        try {
            byte[] allBytes = Files.readAllBytes(file.toPath());
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(allBytes, 0, allBytes.length);
            if (bitmapDecodeByteArray == null || bitmapDecodeByteArray.getWidth() <= 0 || bitmapDecodeByteArray.getHeight() <= 0) {
                return null;
            }
            return bitmapDecodeByteArray;
        } catch (IOException | RuntimeException e) {
            return null;
        }
    }

    static void warmUp() {
        if (WARMING.compareAndSet(false, true)) {
            Thread thread = new Thread(new Runnable() { // from class: app.hushmessenger.extension.HomeHeader$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    HomeHeader.lambda$0();
                }
            }, "MessengerLMHeader");
            thread.setDaemon(true);
            thread.start();
        }
    }

    static /* synthetic */ void lambda$0() {
        try {
            warm();
        } catch (LinkageError | OutOfMemoryError | RuntimeException e) {
            Log.w("MessengerLM", "home_header: couldn't read the picture ahead of time: " + e.getClass().getSimpleName());
        }
    }

    static void warm() {
        Bitmap bitmapDecode;
        Context context = Settings.appContext;
        if (context == null || !Settings.wouldUse(KEY)) {
            return;
        }
        File file = file(context);
        long jLastModified = file.lastModified();
        long length = file.length();
        if (file.isFile() && (bitmapDecode = decode(file)) != null) {
            synchronized (marks) {
                if (picture == null && file.lastModified() == jLastModified && file.length() == length) {
                    picture = bitmapDecode;
                    pictureModified = jLastModified;
                    pictureLength = length;
                }
            }
        }
    }

    static void forget() {
        synchronized (marks) {
            picture = null;
            pictureLength = -1L;
            pictureModified = -1L;
            marks.clear();
            signatures.clear();
        }
    }

    static String clean(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int iCharCount = 0;
        int i = 0;
        boolean z = false;
        while (iCharCount < str.length() && i < MAX_LENGTH) {
            int iCodePointAt = str.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            int type = Character.getType(iCodePointAt);
            if (Character.isWhitespace(iCodePointAt) || Character.isSpaceChar(iCodePointAt)) {
                z = sb.length() > 0;
            } else if (type != 15 && type != MAX_SAMPLES && type != 0 && type != 18 && type != 19) {
                if (z) {
                    i++;
                    if (i >= MAX_LENGTH) {
                        break;
                    }
                    sb.append(' ');
                    z = false;
                }
                sb.appendCodePoint(iCodePointAt);
                i++;
            }
        }
        return sb.toString();
    }

    static final class Look {
        final float bottom;
        final int[] colors;
        final float start;
        final float top;
        static final Look WHOLE = new Look(new int[]{HomeHeader.MESSENGER_BLUE}, 0.0f, 1.0f, 0.0f);
        static final Look DEFAULT = new Look(null, HomeHeader.DEFAULT_TOP, HomeHeader.DEFAULT_BOTTOM, 0.0f);

        Look(int[] iArr, float f, float f2, float f3) {
            this.colors = iArr;
            this.top = f;
            this.bottom = f2;
            this.start = f3;
        }
    }

    static Look look(Drawable drawable) throws Throwable {
        Bitmap bitmap;
        char c;
        int i;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return Look.WHOLE;
        }
        float f = intrinsicHeight;
        float fMin = Math.min(1.0f, 48.0f / f);
        char c2 = 3;
        int iMax = Math.max(3, Math.round(intrinsicWidth * fMin));
        int iMax2 = Math.max(1, Math.round(f * fMin));
        Drawable.ConstantState constantState = drawable.getConstantState();
        Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
        Drawable drawableMutate = drawableNewDrawable != null ? drawableNewDrawable.mutate() : drawable;
        if (drawableMutate != drawable) {
            drawableMutate.setColorFilter(drawable.getColorFilter());
        }
        Rect rect = new Rect(drawableMutate.getBounds());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
        int i2 = 0;
        try {
            drawableMutate.setBounds(0, 0, iMax, iMax2);
            drawableMutate.draw(new Canvas(bitmapCreateBitmap));
            int[] iArr = new int[iMax * iMax2];
            bitmapCreateBitmap.getPixels(iArr, 0, iMax, 0, 0, iMax, iMax2);
            char c3 = 2;
            int i3 = 4;
            long[][] jArr = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 3, 4);
            int i4 = -1;
            int iMin = iMax2;
            int i5 = 0;
            int iMin2 = iMax;
            while (i5 < iMax2) {
                char c4 = c2;
                int i6 = i2;
                int i7 = i6;
                while (i7 < iMax) {
                    int i8 = iArr[(i5 * iMax) + i7];
                    if (Color.alpha(i8) < 160) {
                        int i9 = i4;
                        bitmap = bitmapCreateBitmap;
                        i = i9;
                        c = 2;
                    } else {
                        long[] jArr2 = jArr[Math.min(2, (i7 * 3) / iMax)];
                        bitmap = bitmapCreateBitmap;
                        try {
                            jArr2[i6] = jArr2[i6] + ((long) Color.red(i8));
                            jArr2[1] = jArr2[1] + ((long) Color.green(i8));
                            c = 2;
                            jArr2[2] = jArr2[2] + ((long) Color.blue(i8));
                            jArr2[c4] = jArr2[c4] + 1;
                            iMin = Math.min(iMin, i5);
                            iMin2 = Math.min(iMin2, i7);
                            i = i5;
                        } catch (Throwable th) {
                            th = th;
                        }
                    }
                    i7++;
                    Bitmap bitmap2 = bitmap;
                    i4 = i;
                    bitmapCreateBitmap = bitmap2;
                    c3 = c;
                    iArr = iArr;
                    i3 = 4;
                }
                i5++;
                c2 = c4;
                i2 = i6;
            }
            long[] jArr3 = new long[i3];
            int length = jArr.length;
            char c5 = c2;
            int i10 = i2;
            while (i10 < length) {
                long[] jArr4 = jArr[i10];
                int i11 = i2;
                while (i2 < i3) {
                    jArr3[i2] = jArr3[i2] + jArr4[i2];
                    i2++;
                }
                i10++;
                i2 = i11;
            }
            if (jArr3[c5] != 0) {
                int iAverage = average(jArr3, jArr3);
                int iAverage2 = average(jArr[i2], jArr3);
                int iAverage3 = average(jArr[1], jArr3);
                int iAverage4 = average(jArr[c3], jArr3);
                int[] iArr2 = (apart(iAverage2, iAverage4) || apart(iAverage2, iAverage3) || apart(iAverage3, iAverage4)) ? new int[]{iAverage2, iAverage3, iAverage4} : new int[]{iAverage};
                float f2 = iMax2;
                Look look = new Look(iArr2, iMin / f2, (i4 + 1) / f2, (iMin2 * intrinsicWidth) / iMax);
                if (drawableMutate == drawable) {
                    drawable.setBounds(rect);
                }
                bitmapCreateBitmap.recycle();
                return look;
            }
            if (drawableMutate == drawable) {
                drawable.setBounds(rect);
            }
            bitmapCreateBitmap.recycle();
            return null;
        } catch (Throwable th2) {
            th = th2;
            bitmap = bitmapCreateBitmap;
        }
        if (drawableMutate == drawable) {
            drawable.setBounds(rect);
        }
        bitmap.recycle();
        throw th;
    }

    static Look provisional(Drawable drawable) {
        ColorFilter colorFilter = drawable.getColorFilter();
        if (colorFilter == null) {
            return Look.DEFAULT;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        try {
            Paint paint = new Paint();
            paint.setColor(-1);
            paint.setColorFilter(colorFilter);
            new Canvas(bitmapCreateBitmap).drawRect(0.0f, 0.0f, 1.0f, 1.0f, paint);
            int pixel = bitmapCreateBitmap.getPixel(0, 0);
            return Color.alpha(pixel) < 160 ? Look.DEFAULT : new Look(new int[]{pixel | (-16777216)}, DEFAULT_TOP, DEFAULT_BOTTOM, 0.0f);
        } finally {
            bitmapCreateBitmap.recycle();
        }
    }

    private static int average(long[] jArr, long[] jArr2) {
        if (jArr[3] == 0) {
            jArr = jArr2;
        }
        return Color.rgb((int) (jArr[0] / jArr[3]), (int) (jArr[1] / jArr[3]), (int) (jArr[2] / jArr[3]));
    }

    static boolean apart(int i, int i2) {
        return (Math.abs(Color.red(i) - Color.red(i2)) + Math.abs(Color.green(i) - Color.green(i2))) + Math.abs(Color.blue(i) - Color.blue(i2)) > 48;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static RectF fitted(Rect rect, int i, int i2, RectF rectF) {
        float f = i;
        float f2 = i2;
        float fMin = Math.min(rect.width() / f, rect.height() / f2);
        float f3 = (f * fMin) / 2.0f;
        float f4 = (f2 * fMin) / 2.0f;
        rectF.set(rect.exactCenterX() - f3, rect.exactCenterY() - f4, rect.exactCenterX() + f3, rect.exactCenterY() + f4);
        return rectF;
    }

    static abstract class Mark extends Drawable implements Drawable.Callback {
        final int height;
        private int samples;
        private boolean sampling;
        private volatile boolean stale = true;
        private volatile Drawable waiting;
        int width;

        abstract void drawMark(Canvas canvas);

        abstract int lay(Look look, int i);

        Mark(int i, Drawable drawable) {
            this.height = i;
            this.waiting = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
            }
        }

        final boolean waiting() {
            return this.waiting != null;
        }

        @Override // android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            Drawable drawable = this.waiting;
            if (drawable != null && this.stale && this.samples < HomeHeader.MAX_SAMPLES) {
                this.stale = false;
                this.samples++;
                settle(drawable);
            }
            drawMark(canvas);
        }

        private void settle(Drawable drawable) {
            this.sampling = true;
            try {
                Look look = HomeHeader.look(drawable);
                this.sampling = false;
                if (look == null) {
                    return;
                }
                this.waiting = null;
                drawable.setCallback(null);
                lay(look, this.width);
                Log.i("MessengerLM", "home_header: the wordmark loaded, its letters fill " + look.top + " to " + look.bottom + " of its height");
            } catch (Throwable th) {
                this.sampling = false;
                throw th;
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            if (drawable != this.waiting || this.sampling) {
                return;
            }
            this.stale = true;
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            Drawable.Callback callback = getCallback();
            if (callback != null) {
                callback.scheduleDrawable(this, runnable, j);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = getCallback();
            if (callback != null) {
                callback.unscheduleDrawable(this, runnable);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public boolean setVisible(boolean z, boolean z2) {
            Drawable drawable = this.waiting;
            if (drawable != null) {
                drawable.setVisible(z, z2);
            }
            return super.setVisible(z, z2);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return this.width;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return this.height;
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }
    }

    static final class PictureMark extends Mark {
        private final Paint paint;
        final Bitmap picture;
        private final RectF place;
        final RectF shown;
        private final RectF slot;

        PictureMark(Bitmap bitmap, int i, int i2, Look look) {
            this(bitmap, i, i2, look, null);
        }

        PictureMark(Bitmap bitmap, int i, int i2, Look look, Drawable drawable) {
            super(i, look != null ? null : drawable);
            this.shown = new RectF();
            this.paint = new Paint(3);
            this.slot = new RectF();
            this.place = new RectF();
            this.picture = bitmap;
            this.width = lay(look == null ? Look.DEFAULT : look, i2);
        }

        @Override // app.hushmessenger.extension.HomeHeader.Mark
        int lay(Look look, int i) {
            float f = look.start;
            float fMax = Math.max(1.0f, (look.bottom - look.top) * this.height);
            float width = (this.picture.getWidth() * fMax) / this.picture.getHeight();
            float fMax2 = Math.max(1.0f, i - f);
            if (i > 0 && width > fMax2) {
                fMax = (fMax * fMax2) / width;
                width = fMax2;
            }
            float f2 = ((look.top + look.bottom) / 2.0f) * this.height;
            float f3 = fMax / 2.0f;
            float f4 = width + f;
            this.shown.set(f, f2 - f3, f4, f2 + f3);
            return Math.max(1, Math.round(f4));
        }

        @Override // app.hushmessenger.extension.HomeHeader.Mark
        void drawMark(Canvas canvas) {
            HomeHeader.fitted(getBounds(), this.width, this.height, this.slot);
            float fHeight = this.slot.height() / this.height;
            this.place.set(this.slot.left + (this.shown.left * fHeight), this.slot.top + (this.shown.top * fHeight), this.slot.left + (this.shown.right * fHeight), this.slot.top + (this.shown.bottom * fHeight));
            canvas.drawBitmap(this.picture, (Rect) null, this.place, this.paint);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.paint.setAlpha(i);
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public int getAlpha() {
            return this.paint.getAlpha();
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setTintList(ColorStateList colorStateList) {
        }
    }

    static final class TextMark extends Mark {
        private int alpha;
        int[] colors;
        private final Paint paint;
        private final RectF slot;
        final String text;
        private float x;
        private float y;

        TextMark(String str, int i, int i2, Look look) {
            this(str, i, i2, look, null);
        }

        TextMark(String str, int i, int i2, Look look, Drawable drawable) {
            super(i, look == null ? drawable : null);
            this.paint = new Paint(129);
            this.slot = new RectF();
            this.alpha = 255;
            this.text = str;
            this.paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
            this.width = lay(look == null ? drawable != null ? HomeHeader.provisional(drawable) : Look.DEFAULT : look, i2);
        }

        @Override // app.hushmessenger.extension.HomeHeader.Mark
        int lay(Look look, int i) {
            this.colors = look.colors;
            float f = look.start;
            float fMax = Math.max(1.0f, (look.bottom - look.top) * this.height);
            this.paint.setShader(null);
            if (this.colors != null) {
                this.paint.setColor(this.colors[0]);
            }
            this.paint.setAlpha(this.alpha);
            this.paint.setTextSize(100.0f);
            Rect rectReach = reach();
            if (rectReach.height() > 0) {
                fMax = (fMax * 100.0f) / rectReach.height();
            }
            this.paint.setTextSize(fMax);
            Rect rect = new Rect();
            this.paint.getTextBounds(this.text, 0, this.text.length(), rect);
            float fMax2 = Math.max(1.0f, i - f);
            if (i > 0 && rect.width() > fMax2) {
                this.paint.setTextSize((fMax * fMax2) / rect.width());
                this.paint.getTextBounds(this.text, 0, this.text.length(), rect);
            }
            Rect rectReach2 = reach();
            int iMax = Math.max(1, Math.round(rect.width() + f));
            this.x = f - rect.left;
            this.y = (((look.top + look.bottom) / 2.0f) * this.height) - ((rectReach2.top + rectReach2.bottom) / 2.0f);
            if (this.colors != null && this.colors.length > 1) {
                this.paint.setShader(new LinearGradient(f, 0.0f, iMax, 0.0f, this.colors, (float[]) null, Shader.TileMode.CLAMP));
            }
            return iMax;
        }

        private Rect reach() {
            Rect rect = new Rect();
            this.paint.getTextBounds(this.text, 0, this.text.length(), rect);
            Rect rect2 = new Rect();
            this.paint.getTextBounds("H", 0, 1, rect2);
            rect.union(rect2);
            return rect;
        }

        @Override // app.hushmessenger.extension.HomeHeader.Mark
        void drawMark(Canvas canvas) {
            if (this.colors == null) {
                return;
            }
            HomeHeader.fitted(getBounds(), this.width, this.height, this.slot);
            int iSave = canvas.save();
            canvas.translate(this.slot.left, this.slot.top);
            float fHeight = this.slot.height() / this.height;
            canvas.scale(fHeight, fHeight);
            canvas.drawText(this.text, this.x, this.y, this.paint);
            canvas.restoreToCount(iSave);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.alpha = i;
            this.paint.setAlpha(i);
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public int getAlpha() {
            return this.alpha;
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.paint.setColorFilter(colorFilter);
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public ColorFilter getColorFilter() {
            return this.paint.getColorFilter();
        }
    }
}
