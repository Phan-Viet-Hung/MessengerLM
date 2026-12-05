package app.hushmessenger.extension;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.inspector.WindowInspector;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class ChatBarPlus {
    private static final String BAR = "ComposerBarLeftPrimaryButtonsView";
    private static final String BUTTON = "ComposerActionButton";
    private static final int DARK_TEXT = -16448251;
    private static final int EDGE_DP = 16;
    private static final int ICON_DP = 24;
    private static final int ICON_SLOT_DP = 44;
    static final String KEY = "chat_bar_plus";
    private static final int LIGHT_TEXT = -1775893;
    private static final int NEAR_BAR_DP = 16;
    static final String ROWS = "chat_bar_plus_rows";
    private static final int ROW_DP = 48;
    private static final Map<View, Boolean> watched = new WeakHashMap();

    private ChatBarPlus() {
    }

    public static void chatShown(Object obj, View view) throws PackageManager.NameNotFoundException {
        try {
            watch(view);
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't follow the chat bar", th);
        }
    }

    static Chat watch(View view) throws PackageManager.NameNotFoundException {
        if (view == null || Build.VERSION.SDK_INT < 29 || watched.containsKey(view)) {
            return null;
        }
        watched.put(view, true);
        Chat chat = new Chat(view);
        view.addOnAttachStateChangeListener(chat);
        if (view.isAttachedToWindow()) {
            chat.onViewAttachedToWindow(view);
        }
        return chat;
    }

    private static final class Moved {
        final View button;
        final Bitmap icon;

        Moved(View view, Bitmap bitmap) {
            this.button = view;
            this.icon = bitmap;
        }
    }

    private static final class Rows extends LinearLayout {
        final View window;

        Rows(View view) {
            super(view.getContext());
            this.window = view;
        }
    }

    static final class Chat implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnWindowFocusChangeListener {
        private ViewGroup bar;
        private final List<Moved> moved = new ArrayList();
        private final View root;

        Chat(View view) {
            this.root = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) throws PackageManager.NameNotFoundException {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(this);
            viewTreeObserver.addOnWindowFocusChangeListener(this);
            look();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            viewTreeObserver.removeOnGlobalLayoutListener(this);
            viewTreeObserver.removeOnWindowFocusChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() throws PackageManager.NameNotFoundException {
            look();
        }

        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public void onWindowFocusChanged(boolean z) {
            if (!z) {
                this.root.post(new ChatBarPlus$Chat$$ExternalSyntheticLambda0(this));
            }
        }

        void look() throws PackageManager.NameNotFoundException {
            try {
                if (!Settings.wouldUse(ChatBarPlus.KEY)) {
                    giveBack();
                    return;
                }
                ViewGroup viewGroupBarIn = (this.bar == null || !this.bar.isAttachedToWindow()) ? ChatBarPlus.barIn(this.root) : this.bar;
                if (viewGroupBarIn != this.bar) {
                    giveBack();
                }
                this.bar = viewGroupBarIn;
                if (this.bar != null && ChatBarPlus.holdsPlus(this.bar)) {
                    boolean z = false;
                    for (int i = 0; i < this.bar.getChildCount(); i++) {
                        View childAt = this.bar.getChildAt(i);
                        if (ChatBarPlus.isButton(childAt) && childAt.getVisibility() == 0 && InvisibleButtons.nameOf(childAt) != null) {
                            if (!isMoved(childAt)) {
                                this.moved.add(new Moved(childAt, ChatBarPlus.iconOf(childAt)));
                            }
                            childAt.setVisibility(8);
                            z = true;
                        }
                    }
                    if (z) {
                        Settings.enabled(ChatBarPlus.KEY);
                        return;
                    }
                    return;
                }
                giveBack();
            } catch (Throwable th) {
                Settings.hookFailedPrivately(ChatBarPlus.KEY, "Can't tidy the chat bar", th);
            }
        }

        private boolean isMoved(View view) {
            Iterator<Moved> it = this.moved.iterator();
            while (it.hasNext()) {
                if (it.next().button == view) {
                    return true;
                }
            }
            return false;
        }

        private void giveBack() {
            for (Moved moved : this.moved) {
                if (moved.button.getVisibility() == 8) {
                    moved.button.setVisibility(0);
                }
            }
            this.moved.clear();
        }

        void findMenu() {
            try {
                if (Build.VERSION.SDK_INT >= 29 && !this.moved.isEmpty() && this.bar != null && this.bar.isAttachedToWindow() && Settings.wouldUse(ChatBarPlus.KEY)) {
                    for (View view : WindowInspector.getGlobalWindowViews()) {
                        if (view != null && InvisibleButtons.isMenu(view) && !InvisibleButtons.ours(view.getContext())) {
                            if (view.getHeight() == 0 && ChatBarPlus.listIn(view) != null) {
                                afterLayout(view);
                            } else if (isPlusMenu(view)) {
                                addRows(view);
                                return;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately(ChatBarPlus.KEY, "Can't add to the + menu", th);
            }
        }

        private void afterLayout(View view) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: app.hushmessenger.extension.ChatBarPlus.Chat.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    view2.removeOnLayoutChangeListener(this);
                    view2.post(new ChatBarPlus$Chat$$ExternalSyntheticLambda0(Chat.this));
                }
            });
        }

        private boolean isPlusMenu(View view) {
            if (!view.isAttachedToWindow() || ChatBarPlus.listIn(view) == null) {
                return false;
            }
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr);
            this.bar.getLocationOnScreen(iArr2);
            return Math.abs((iArr[1] + view.getHeight()) - iArr2[1]) <= ChatBarPlus.dp(view, 16) && iArr[0] < iArr2[0] + this.bar.getWidth();
        }

        private void addRows(View view) {
            View viewListIn = ChatBarPlus.listIn(view);
            ViewParent parent = viewListIn.getParent();
            View view2 = viewListIn;
            while ((parent instanceof View) && !(parent instanceof LinearLayout)) {
                view2 = parent;
                parent = parent.getParent();
            }
            if (!(parent instanceof LinearLayout)) {
                throw new IllegalStateException("No column around the menu's list");
            }
            LinearLayout linearLayout = (LinearLayout) parent;
            View viewFindViewWithTag = linearLayout.findViewWithTag(ChatBarPlus.ROWS);
            if ((viewFindViewWithTag instanceof Rows) && ((Rows) viewFindViewWithTag).window == view) {
                return;
            }
            if (viewFindViewWithTag != null) {
                linearLayout.removeView(viewFindViewWithTag);
            }
            if (linearLayout.getChildCount() == 1) {
                linearLayout.setOrientation(1);
            } else if (linearLayout.getOrientation() != 1) {
                throw new IllegalStateException("The menu isn't a column");
            }
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            layoutParams.height = view2.getHeight();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams).weight = 0.0f;
            }
            view2.setLayoutParams(layoutParams);
            ChatBarPlus.wearCard(linearLayout, viewListIn);
            int iRowHeight = ChatBarPlus.rowHeight(view, viewListIn);
            int iTextOn = ChatBarPlus.textOn(linearLayout);
            Rows rows = new Rows(view);
            rows.setOrientation(1);
            rows.setTag(ChatBarPlus.ROWS);
            int i = 0;
            for (Moved moved : this.moved) {
                String strNameOf = InvisibleButtons.nameOf(moved.button);
                if (strNameOf != null) {
                    View view3 = view;
                    rows.addView(row(view3, moved, ChatBarPlus.label(strNameOf), iRowHeight, iTextOn), new LinearLayout.LayoutParams(-1, iRowHeight));
                    i++;
                    view = view3;
                }
            }
            if (i == 0) {
                return;
            }
            linearLayout.addView(rows, new LinearLayout.LayoutParams(-1, -2));
            ChatBarPlus.grow(view, rows, iRowHeight * i);
            Settings.enabled(ChatBarPlus.KEY);
        }

        private View row(final View view, Moved moved, String str, int i, int i2) {
            Context context = view.getContext();
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setMinimumHeight(i);
            linearLayout.setPadding(ChatBarPlus.dp(view, 2), 0, ChatBarPlus.dp(view, 16), 0);
            linearLayout.setClickable(true);
            linearLayout.setFocusable(true);
            linearLayout.setContentDescription(str);
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true) && typedValue.resourceId != 0) {
                linearLayout.setBackgroundResource(typedValue.resourceId);
            }
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setImageBitmap(moved.icon);
            imageView.setImportantForAccessibility(2);
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(ChatBarPlus.dp(view, 44), ChatBarPlus.dp(view, ChatBarPlus.ICON_DP)));
            TextView textView = new TextView(context);
            textView.setText(str);
            textView.setTextColor(i2);
            textView.setTextSize(2, 17.0f);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setImportantForAccessibility(2);
            linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
            final View view2 = moved.button;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ChatBarPlus$Chat$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    this.f$0.m59lambda$1$apphushmessengerextensionChatBarPlus$Chat(view, view2, view3);
                }
            });
            return linearLayout;
        }

        /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-ChatBarPlus$Chat, reason: not valid java name */
        /* synthetic */ void m59lambda$1$apphushmessengerextensionChatBarPlus$Chat(View view, final View view2, View view3) {
            ChatBarPlus.close(view);
            View view4 = this.root;
            view2.getClass();
            view4.post(new Runnable() { // from class: app.hushmessenger.extension.ChatBarPlus$Chat$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    view2.performClick();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void grow(View view, View view2, int i) {
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) view.getLayoutParams();
        if ((layoutParams.gravity & 112) != 80) {
            layoutParams.y -= i;
        }
        if (layoutParams.height > 0) {
            layoutParams.height += i;
        }
        view2.measure(0, 0);
        int iMin = Math.min(view2.getMeasuredWidth(), view.getResources().getDisplayMetrics().widthPixels - (Math.max(0, layoutParams.x) * 2));
        if (layoutParams.width > 0 && iMin > layoutParams.width) {
            layoutParams.width = iMin;
        }
        ((WindowManager) view.getContext().getSystemService("window")).updateViewLayout(view, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void wearCard(LinearLayout linearLayout, View view) {
        if (linearLayout.getBackground() != null) {
            return;
        }
        View view2 = null;
        while (view != linearLayout) {
            if (view.getBackground() != null) {
                view2 = view;
            }
            view = (View) view.getParent();
        }
        if (view2 == null) {
            return;
        }
        Drawable background = view2.getBackground();
        view2.setBackground(null);
        linearLayout.setBackground(background);
        linearLayout.setOutlineProvider(view2.getOutlineProvider());
        linearLayout.setClipToOutline(view2.getClipToOutline());
        linearLayout.setElevation(view2.getElevation());
        view2.setElevation(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int textOn(View view) {
        Drawable background = view.getBackground();
        if (background != null) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(8, 8, Bitmap.Config.ARGB_8888);
            Rect rectCopyBounds = background.copyBounds();
            background.setBounds(0, 0, 8, 8);
            background.draw(new Canvas(bitmapCreateBitmap));
            background.setBounds(rectCopyBounds);
            int pixel = bitmapCreateBitmap.getPixel(4, 4);
            bitmapCreateBitmap.recycle();
            if (Color.alpha(pixel) > 128) {
                return Color.luminance(pixel) < 0.5f ? LIGHT_TEXT : DARK_TEXT;
            }
        }
        return (view.getResources().getConfiguration().uiMode & ROW_DP) == 16 ? DARK_TEXT : LIGHT_TEXT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void close(View view) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        view.dispatchKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 0, 4, 0));
        view.dispatchKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 1, 4, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap iconOf(View view) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        try {
            view.draw(new Canvas(bitmapCreateBitmap));
            int[] iArr = new int[width * height];
            bitmapCreateBitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            int iMax = -1;
            int iMax2 = -1;
            int iMin = width;
            int iMin2 = height;
            for (int i = 0; i < height; i++) {
                for (int i2 = 0; i2 < width; i2++) {
                    if (Color.alpha(iArr[(i * width) + i2]) > 16) {
                        iMin = Math.min(iMin, i2);
                        iMax = Math.max(iMax, i2);
                        iMin2 = Math.min(iMin2, i);
                        iMax2 = Math.max(iMax2, i);
                    }
                }
            }
            if (iMax < 0) {
                return null;
            }
            return Bitmap.createBitmap(bitmapCreateBitmap, iMin, iMin2, (iMax - iMin) + 1, (iMax2 - iMin2) + 1);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    static String label(String str) {
        return str.endsWith(".") ? str.substring(0, str.length() - 1) : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int rowHeight(View view, View view2) {
        int height;
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            if (viewGroup.getChildCount() > 0 && (height = viewGroup.getChildAt(0).getHeight()) > 0) {
                return height;
            }
        }
        return dp(view, ROW_DP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isButton(View view) {
        return BUTTON.equals(view.getClass().getSimpleName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean holdsPlus(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (!isButton(childAt) && (childAt instanceof ViewGroup)) {
                ViewGroup viewGroup2 = (ViewGroup) childAt;
                for (int i2 = 0; i2 < viewGroup2.getChildCount(); i2++) {
                    if (isButton(viewGroup2.getChildAt(i2))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ViewGroup barIn(View view) {
        if (!(view instanceof ViewGroup) || ChatJump.isList(view.getClass())) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (BAR.equals(viewGroup.getClass().getSimpleName())) {
            return viewGroup;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            ViewGroup viewGroupBarIn = barIn(viewGroup.getChildAt(i));
            if (viewGroupBarIn != null) {
                return viewGroupBarIn;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static View listIn(View view) {
        if (ChatJump.isList(view.getClass())) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View viewListIn = listIn(viewGroup.getChildAt(i));
            if (viewListIn != null) {
                return viewListIn;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int dp(View view, int i) {
        return Math.round(i * view.getResources().getDisplayMetrics().density);
    }
}
