package app.hushmessenger.extension;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class ChatDialogs {
    static final int BLUR_DP = 32;
    static final int BUTTON_CORNER_DP = 20;
    static final int BUTTON_GAP_DP = 8;
    static final int BUTTON_PADDING_DP = 18;
    static final int CORNER_DP = 28;
    static final float DIM = 0.45f;
    static final float DIM_WITH_BLUR = 0.2f;
    static final int FROST_SCALE = 8;
    static final int GLASS_ALPHA = 166;
    static final int HEADER_REST_ALPHA = 153;
    static final int INSET_DP = 16;
    static volatile Blur blur = new Blur() { // from class: app.hushmessenger.extension.ChatDialogs$$ExternalSyntheticLambda1
        @Override // app.hushmessenger.extension.ChatDialogs.Blur
        public final boolean enabled(Context context) {
            return ChatDialogs.defaultBlur(context);
        }
    };
    static volatile Copier copier = new Copier() { // from class: app.hushmessenger.extension.ChatDialogs$$ExternalSyntheticLambda2
        @Override // app.hushmessenger.extension.ChatDialogs.Copier
        public final void copy(Window window, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
            PixelCopy.request(window, bitmap, onPixelCopyFinishedListener, handler);
        }
    };

    interface Blur {
        boolean enabled(Context context);
    }

    interface Copier {
        void copy(Window window, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler);
    }

    private ChatDialogs() {
    }

    static void dress(Dialog dialog) {
        Window window;
        if (dialog == null) {
            window = null;
        } else {
            try {
                window = dialog.getWindow();
            } catch (Throwable th) {
                Settings.hookFailedPrivately("chat_dialog", "Can't dress a question over a chat", th);
                return;
            }
        }
        if (window == null) {
            return;
        }
        Context context = dialog.getContext();
        float fDensity = density(context);
        boolean zChatIsLight = MaterialYouTheme.chatIsLight();
        boolean z = Build.VERSION.SDK_INT >= 31 && blur.enabled(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(28.0f * fDensity);
        gradientDrawable.setColor(z ? glass(surface(zChatIsLight)) : surface(zChatIsLight));
        if (z) {
            gradientDrawable.setStroke(hairline(fDensity), edge(zChatIsLight));
        }
        int i = (int) (16.0f * fDensity);
        window.setBackgroundDrawable(new InsetDrawable((Drawable) gradientDrawable, i, i, i, i));
        window.setDimAmount(z ? DIM_WITH_BLUR : DIM);
        if (z) {
            window.addFlags(4);
            window.getAttributes().setBlurBehindRadius((int) (fDensity * 32.0f));
        } else {
            frost(dialog, window, zChatIsLight, fDensity, i);
        }
    }

    private static void frost(final Dialog dialog, final Window window, final boolean z, final float f, final int i) {
        Activity activity = ChatJump.activity(dialog.getContext());
        Window window2 = activity == null ? null : activity.getWindow();
        View viewPeekDecorView = window2 != null ? window2.peekDecorView() : null;
        if (viewPeekDecorView == null || !viewPeekDecorView.isAttachedToWindow() || viewPeekDecorView.getWidth() <= 0 || viewPeekDecorView.getHeight() <= 0) {
            return;
        }
        final int[] iArr = new int[2];
        viewPeekDecorView.getLocationOnScreen(iArr);
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(1, viewPeekDecorView.getWidth() / 8), Math.max(1, viewPeekDecorView.getHeight() / 8), Bitmap.Config.ARGB_8888);
        copier.copy(window2, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: app.hushmessenger.extension.ChatDialogs$$ExternalSyntheticLambda0
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i2) throws PackageManager.NameNotFoundException {
                ChatDialogs.lambda$2(dialog, bitmapCreateBitmap, f, iArr, window, z, i, i2);
            }
        }, new Handler(Looper.getMainLooper()));
    }

    static /* synthetic */ void lambda$2(Dialog dialog, Bitmap bitmap, float f, int[] iArr, Window window, boolean z, int i, int i2) throws PackageManager.NameNotFoundException {
        if (i2 != 0) {
            return;
        }
        try {
            if (!dialog.isShowing()) {
                return;
            }
            blur(bitmap, Math.max(1, Math.round((32.0f * f) / 8.0f)));
            window.setBackgroundDrawable(new InsetDrawable((Drawable) new Frost(bitmap, iArr, window.getDecorView(), f * 28.0f, glass(surface(z)), edge(z), hairline(f)), i, i, i, i));
        } catch (Throwable th) {
            Settings.hookFailedPrivately("chat_dialog", "Can't frost a question over a chat", th);
        }
    }

    static void blur(Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        Bitmap bitmap2 = bitmap;
        bitmap2.getPixels(iArr, 0, width, 0, 0, width, height);
        int i3 = 0;
        while (i3 < 3) {
            int i4 = height;
            Bitmap bitmap3 = bitmap2;
            int i5 = width;
            int[] iArr3 = iArr;
            int[] iArr4 = iArr2;
            boxBlur(iArr3, iArr4, i5, i4, i, 1, width);
            iArr = iArr3;
            width = i5;
            boxBlur(iArr4, iArr, i4, width, i, width, 1);
            i3++;
            iArr2 = iArr4;
            bitmap2 = bitmap3;
            height = i4;
        }
        bitmap2.setPixels(iArr, 0, width, 0, 0, width, height);
    }

    private static void boxBlur(int[] iArr, int[] iArr2, int i, int i2, int i3, int i4, int i5) {
        int i6 = (i3 * 2) + 1;
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = i7 * i5;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            for (int i13 = -i3; i13 <= i3; i13++) {
                int i14 = iArr[(Math.min(i - 1, Math.max(0, i13)) * i4) + i8];
                i9 += i14 >>> 24;
                i10 += (i14 >> INSET_DP) & 255;
                i11 += (i14 >> 8) & 255;
                i12 += i14 & 255;
            }
            for (int i15 = 0; i15 < i; i15++) {
                iArr2[(i15 * i4) + i8] = ((i9 / i6) << 24) | ((i10 / i6) << INSET_DP) | ((i11 / i6) << 8) | (i12 / i6);
                int i16 = iArr[(Math.max(0, i15 - i3) * i4) + i8];
                int i17 = iArr[(Math.min(i - 1, i15 + i3 + 1) * i4) + i8];
                i9 += (i17 >>> 24) - (i16 >>> 24);
                i10 += ((i17 >> INSET_DP) & 255) - ((i16 >> INSET_DP) & 255);
                i11 += ((i17 >> 8) & 255) - ((i16 >> 8) & 255);
                i12 += (i17 & 255) - (i16 & 255);
            }
        }
    }

    static final class Frost extends Drawable {
        private final int[] copiedAt;
        final Bitmap copy;
        private final float corner;
        private final int edge;
        private final float edgeWidth;
        private final View host;
        private final BitmapShader shader;
        private final int tint;
        private final int[] hostAt = new int[2];
        private final Paint picture = new Paint(3);
        private final Paint fill = new Paint(1);
        private final Matrix place = new Matrix();
        private final RectF card = new RectF();

        Frost(Bitmap bitmap, int[] iArr, View view, float f, int i, int i2, float f2) {
            this.copy = bitmap;
            this.copiedAt = iArr;
            this.host = view;
            this.corner = f;
            this.tint = i;
            this.edge = i2;
            this.edgeWidth = f2;
            this.shader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            this.picture.setShader(this.shader);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            this.card.set(getBounds());
            this.host.getLocationOnScreen(this.hostAt);
            this.place.setScale(8.0f, 8.0f);
            this.place.postTranslate(this.copiedAt[0] - this.hostAt[0], this.copiedAt[1] - this.hostAt[1]);
            this.shader.setLocalMatrix(this.place);
            canvas.drawRoundRect(this.card, this.corner, this.corner, this.picture);
            this.fill.setStyle(Paint.Style.FILL);
            this.fill.setColor(1912602624);
            canvas.drawRoundRect(this.card, this.corner, this.corner, this.fill);
            this.fill.setColor(this.tint);
            canvas.drawRoundRect(this.card, this.corner, this.corner, this.fill);
            this.fill.setStyle(Paint.Style.STROKE);
            this.fill.setStrokeWidth(this.edgeWidth);
            this.fill.setColor(this.edge);
            this.card.inset(this.edgeWidth / 2.0f, this.edgeWidth / 2.0f);
            canvas.drawRoundRect(this.card, this.corner, this.corner, this.fill);
        }

        @Override // android.graphics.drawable.Drawable
        public void getOutline(Outline outline) {
            outline.setRoundRect(getBounds(), this.corner);
            outline.setAlpha(Color.alpha(this.tint) / 255.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }
    }

    static void dressButtons(Dialog dialog) {
        try {
            if (dialog instanceof AlertDialog) {
                AlertDialog alertDialog = (AlertDialog) dialog;
                boolean zChatIsLight = MaterialYouTheme.chatIsLight();
                float fDensity = density(dialog.getContext());
                dressButton(alertDialog.getButton(-1), true, zChatIsLight, fDensity);
                dressButton(alertDialog.getButton(-2), false, zChatIsLight, fDensity);
                dressButton(alertDialog.getButton(-3), false, zChatIsLight, fDensity);
                dressWords(alertDialog, onCard(zChatIsLight));
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately("chat_dialog", "Can't dress a question's buttons", th);
        }
    }

    private static void dressWords(AlertDialog alertDialog, int i) {
        String[] strArr = {"alertTitle", "message"};
        for (int i2 = 0; i2 < 2; i2++) {
            View viewPart = part(alertDialog, strArr[i2]);
            if (viewPart instanceof TextView) {
                ((TextView) viewPart).setTextColor(i);
            }
        }
        View viewPart2 = part(alertDialog, "date_picker_header");
        if (viewPart2 == null) {
            return;
        }
        viewPart2.setBackgroundColor(0);
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_activated}, new int[0]}, new int[]{i, (16777215 & i) | (-1728053248)});
        String[] strArr2 = {"date_picker_header_year", "date_picker_header_date"};
        for (int i3 = 0; i3 < 2; i3++) {
            View viewPart3 = part(alertDialog, strArr2[i3]);
            if (viewPart3 instanceof TextView) {
                ((TextView) viewPart3).setTextColor(colorStateList);
            }
        }
    }

    private static View part(Dialog dialog, String str) {
        int identifier = dialog.getContext().getResources().getIdentifier(str, "id", "android");
        if (identifier == 0) {
            return null;
        }
        return dialog.findViewById(identifier);
    }

    private static void dressButton(Button button, boolean z, boolean z2, float f) {
        if (button == null || button.getVisibility() != 0) {
            return;
        }
        button.setAllCaps(false);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(20.0f * f);
        if (z) {
            gradientDrawable.setColor(accent());
            button.setTextColor(onAccent());
            if (button.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) button.getLayoutParams();
                marginLayoutParams.setMarginStart((int) (8.0f * f));
                button.setLayoutParams(marginLayoutParams);
            }
        } else {
            gradientDrawable.setColor(0);
            gradientDrawable.setStroke(Math.max(1, (int) f), outline(z2));
            button.setTextColor(accent());
        }
        button.setBackground(gradientDrawable);
        int i = (int) (f * 18.0f);
        button.setPadding(i, button.getPaddingTop(), i, button.getPaddingBottom());
    }

    static int surface(boolean z) {
        return MaterialYouTheme.fds(z ? -1 : -14342360);
    }

    static int onCard(boolean z) {
        return onAccent(surface(z));
    }

    static int accent() {
        return MaterialYouTheme.fds(-16089857);
    }

    static int onAccent() {
        return onAccent(accent());
    }

    static int onAccent(int i) {
        return (((((i >> INSET_DP) & 255) * 299) + (((i >> 8) & 255) * 587)) + ((i & 255) * 114)) / 1000 >= 160 ? -16777216 : -1;
    }

    static int outline(boolean z) {
        return z ? 855638016 : 872415231;
    }

    static int glass(int i) {
        return (i & 16777215) | (-1509949440);
    }

    static int edge(boolean z) {
        return z ? -2130706433 : 654311423;
    }

    private static int hairline(float f) {
        return Math.max(1, Math.round(f));
    }

    private static float density(Context context) {
        if (context == null) {
            return 1.0f;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (displayMetrics.density <= 0.0f) {
            return 1.0f;
        }
        return displayMetrics.density;
    }

    static boolean defaultBlur(Context context) {
        if (Build.VERSION.SDK_INT < 31 || context == null) {
            return false;
        }
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
            return windowManager != null && windowManager.isCrossWindowBlurEnabled();
        } catch (Throwable th) {
            return false;
        }
    }
}
