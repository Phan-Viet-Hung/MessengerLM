package app.hushmessenger.extension;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.BiConsumer;
import java.util.function.Predicate;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class MenuBlur {
    static final float DIM = 0.25f;
    static final String KEY = "menu_blur";
    static final int MENU_SEARCH_LIMIT = 64;
    static final String MESSAGE_MENU = "com.facebook.messaging.reactions.MessageReactionsOverlayView";
    static final int RADIUS_DP = 24;
    static Predicate<Window> available = new Predicate() { // from class: app.hushmessenger.extension.MenuBlur$$ExternalSyntheticLambda0
        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return MenuBlur.crossWindowBlur((Window) obj);
        }
    };
    static BiConsumer<View, Float> screenEffect = new BiConsumer() { // from class: app.hushmessenger.extension.MenuBlur$$ExternalSyntheticLambda1
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            MenuBlur.renderEffect((View) obj, (Float) obj2);
        }
    };
    static final Map<View, Integer> blurredScreens = new WeakHashMap();
    private static final Map<Dialog, View> holders = new WeakHashMap();
    private static final Set<Dialog> watched = Collections.newSetFromMap(new WeakHashMap());

    private MenuBlur() {
    }

    public static void shown(Dialog dialog) throws PackageManager.NameNotFoundException {
        Window window;
        FloatingMenu.shown(dialog);
        if (dialog == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 31 || !dialog.isShowing() || (window = dialog.getWindow()) == null) {
                return;
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            boolean z = (attributes.flags & 2) != 0 && attributes.dimAmount > 0.0f;
            if (z || holdsMessageMenu(window.peekDecorView())) {
                if (Settings.enabled(KEY) || ChatPreviewSize.privatePreview()) {
                    if (!available.test(window)) {
                        blurScreen(dialog, window, attributes, z);
                    } else {
                        blur(window, attributes, z);
                    }
                }
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Couldn't blur behind a menu", th);
        }
    }

    public static void inChat(View view) throws PackageManager.NameNotFoundException {
        InChatMenu.shown(view);
    }

    static boolean holdsMessageMenu(View view) {
        return messageMenu(view) != null;
    }

    static View messageMenu(View view) {
        if (view == null) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(view);
        for (int i = 0; !arrayDeque.isEmpty() && i < MENU_SEARCH_LIMIT; i++) {
            View view2 = (View) arrayDeque.poll();
            if (MESSAGE_MENU.equals(view2.getClass().getName())) {
                return view2;
            }
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    arrayDeque.add(viewGroup.getChildAt(i2));
                }
            }
        }
        return null;
    }

    private static void blur(Window window, WindowManager.LayoutParams layoutParams, boolean z) {
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
        layoutParams2.copyFrom(layoutParams);
        layoutParams2.flags |= 4;
        layoutParams2.setBlurBehindRadius(radius(window));
        if (z) {
            layoutParams2.dimAmount = Math.min(layoutParams.dimAmount, DIM);
        }
        window.setAttributes(layoutParams2);
    }

    private static void blurScreen(final Dialog dialog, Window window, WindowManager.LayoutParams layoutParams, boolean z) throws PackageManager.NameNotFoundException {
        for (Dialog dialog2 : new ArrayList(holders.keySet())) {
            if (dialog2 != dialog && !dialog2.isShowing()) {
                release(dialog2);
            }
        }
        if (holders.containsKey(dialog)) {
            return;
        }
        Activity activity = activity(dialog.getContext());
        Window window2 = activity == null ? null : activity.getWindow();
        if (window2 == null || activity.isFinishing()) {
            return;
        }
        View decorView = window2.getDecorView();
        Integer num = blurredScreens.get(decorView);
        if (num == null) {
            screenEffect.accept(decorView, Float.valueOf(radius(window)));
        }
        blurredScreens.put(decorView, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        holders.put(dialog, decorView);
        if (z) {
            window.setDimAmount(Math.min(layoutParams.dimAmount, DIM));
        }
        if (watched.add(dialog)) {
            window.getDecorView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: app.hushmessenger.extension.MenuBlur.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) throws PackageManager.NameNotFoundException {
                    view.removeOnAttachStateChangeListener(this);
                    MenuBlur.watched.remove(dialog);
                    MenuBlur.release(dialog);
                }
            });
        }
    }

    static void release(Dialog dialog) throws PackageManager.NameNotFoundException {
        try {
            View viewRemove = holders.remove(dialog);
            if (viewRemove == null) {
                return;
            }
            Integer num = blurredScreens.get(viewRemove);
            if (num != null && num.intValue() > 1) {
                blurredScreens.put(viewRemove, Integer.valueOf(num.intValue() - 1));
            } else {
                blurredScreens.remove(viewRemove);
                screenEffect.accept(viewRemove, Float.valueOf(0.0f));
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Couldn't clear the blur behind a menu", th);
        }
    }

    private static int radius(Window window) {
        return Math.round(window.getContext().getResources().getDisplayMetrics().density * 24.0f);
    }

    static Activity activity(Context context) {
        for (int i = 0; context != null && i < 16; i++) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void renderEffect(View view, Float f) {
        view.setRenderEffect(f.floatValue() > 0.0f ? RenderEffect.createBlurEffect(f.floatValue(), f.floatValue(), Shader.TileMode.CLAMP) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean crossWindowBlur(Window window) {
        WindowManager windowManager = window.getWindowManager();
        return windowManager != null && windowManager.isCrossWindowBlurEnabled();
    }

    static void resetForTests() {
        holders.clear();
        blurredScreens.clear();
        watched.clear();
    }
}
