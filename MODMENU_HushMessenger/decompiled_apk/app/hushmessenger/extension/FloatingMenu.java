package app.hushmessenger.extension;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.Function;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class FloatingMenu {
    static final int ANCHOR_DP = 24;
    static final int CARD_PADDING_DP = 6;
    static final int CHAT_SEARCH_LIMIT = 600;
    static final int CORNER_DP = 16;
    static final int EDGE_DP = 12;
    static final int ELEVATION_DP = 12;
    static final int GAP_DP = 10;
    static final int ICON_DP = 20;
    static final String KEY = "floating_menu";
    static final float LABEL_SP = 16.0f;
    static final int MAX_ACTIONS = 8;
    static final int MENU_SEARCH_LIMIT = 96;
    static final int MIN_ACTIONS = 2;
    static final int ROW_HEIGHT_DP = 50;
    static final int ROW_PADDING_DP = 18;
    static final int TALL_ROWS = 2;
    static final int WIDTH_DP = 232;
    private static final Set<View> dressed = Collections.newSetFromMap(new WeakHashMap());
    static Function<View, Rect> bounds = new FloatingMenu$$ExternalSyntheticLambda0();

    private FloatingMenu() {
    }

    static boolean wanted() {
        SharedPreferences sharedPreferences = Settings.preferences;
        return sharedPreferences != null && Settings.running() && sharedPreferences.getBoolean(KEY, false) && Settings.installed.contains("menu_blur");
    }

    static void shown(Dialog dialog) throws PackageManager.NameNotFoundException {
        if (dialog != null) {
            try {
                if (dialog.isShowing() && wanted()) {
                    Window window = dialog.getWindow();
                    View viewMessageMenu = window == null ? null : MenuBlur.messageMenu(window.peekDecorView());
                    if (viewMessageMenu != null && dressed.add(viewMessageMenu)) {
                        dress(viewMessageMenu, host(dialog));
                    }
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Couldn't float a long-press menu", th);
            }
        }
    }

    static View host(Dialog dialog) {
        Window window;
        Activity activity = MenuBlur.activity(dialog.getContext());
        if (activity == null || activity.isFinishing() || (window = activity.getWindow()) == null) {
            return null;
        }
        return window.peekDecorView();
    }

    static View dress(View view, View view2) {
        return dress(view, view2, null);
    }

    static View dress(View view, View view2, IntConsumer intConsumer) {
        FrameLayout frameLayoutFrame;
        Rect rectApply;
        View viewEmojiRow;
        ViewGroup viewGroupActionBar = actionBar(view);
        if (viewGroupActionBar == null || (frameLayoutFrame = frame(view)) == null || frameLayoutFrame.getWidth() <= 0 || frameLayoutFrame.getHeight() <= 0 || (viewEmojiRow = emojiRow(view, viewGroupActionBar, (rectApply = bounds.apply(frameLayoutFrame)))) == null) {
            return null;
        }
        List<View> listButtons = buttons(viewGroupActionBar);
        if (listButtons.size() < 2 || listButtons.size() > MAX_ACTIONS) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<View> it = listButtons.iterator();
        while (it.hasNext()) {
            String strLabel = label(it.next());
            if (strLabel == null) {
                return null;
            }
            arrayList.add(strLabel);
        }
        Context context = view.getContext();
        float fDensity = density(context);
        LinearLayout linearLayoutCard = card(context, listButtons, arrayList, fDensity);
        int i = (int) (232.0f * fDensity);
        int iHeight = height(listButtons.size(), fDensity);
        Rect rectResting = resting(viewEmojiRow);
        View viewPressed = pressed(view2, view, rectResting, fDensity);
        Rect rectApply2 = viewPressed != null ? bounds.apply(viewPressed) : null;
        int i2 = (int) (10.0f * fDensity);
        int i3 = (int) (fDensity * 12.0f);
        int iRise = intConsumer == null ? 0 : rise(rectResting, rectApply2, rectApply, iHeight, i2, i3);
        if (iRise > 0) {
            int i4 = -iRise;
            rectResting.offset(0, i4);
            if (rectApply2 != null) {
                rectApply2.offset(0, i4);
            }
            viewEmojiRow.setTranslationY(i4);
            intConsumer.accept(iRise);
        }
        Rect rectPlace = place(rectResting, rectApply2, rectApply, i, iHeight, i2, i3);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, iHeight);
        layoutParams.gravity = 8388659;
        layoutParams.leftMargin = rectPlace.left - rectApply.left;
        layoutParams.topMargin = rectPlace.top - rectApply.top;
        viewGroupActionBar.setVisibility(MAX_ACTIONS);
        frameLayoutFrame.addView(linearLayoutCard, layoutParams);
        return linearLayoutCard;
    }

    static Rect place(Rect rect, Rect rect2, Rect rect3, int i, int i2, int i3, int i4) {
        Rect rectUnder = under(rect, rect2);
        int i5 = rectUnder.bottom + i3;
        int iMax = Math.max(rect3.left + i4, Math.min(rectUnder.centerX() > rect3.centerX() ? rectUnder.right - i : rectUnder.left, (rect3.right - i4) - i));
        int iMin = (Math.min(rect.top, rectUnder.top) - i3) - i2;
        if (i5 + i2 > rect3.bottom - i4 && iMin >= rect3.top + i4) {
            i5 = iMin;
        }
        int iMax2 = Math.max(rect3.top + i4, Math.min(i5, (rect3.bottom - i4) - i2));
        return new Rect(iMax, iMax2, i + iMax, i2 + iMax2);
    }

    private static Rect under(Rect rect, Rect rect2) {
        if (rect2 == null || rect2.isEmpty()) {
            return rect;
        }
        return rect2.top >= rect.centerY() ? rect2 : new Rect(rect2.left, rect.top, rect2.right, rect.bottom);
    }

    static int rise(Rect rect, Rect rect2, Rect rect3, int i, int i2, int i3) {
        Rect rectUnder = under(rect, rect2);
        int i4 = ((rectUnder.bottom + i2) + i) - (rect3.bottom - i3);
        if (i4 <= 0) {
            return 0;
        }
        return Math.max(0, Math.min(i4, Math.min(rect.top, rectUnder.top) - (rect3.top + i3)));
    }

    static int height(int i, float f) {
        return (((int) (50.0f * f)) * i) + ((i - 1) * Math.max(1, (int) f)) + (((int) (f * 6.0f)) * 2);
    }

    static LinearLayout card(Context context, List<View> list, List<String> list2, float f) {
        boolean zChatIsLight = MaterialYouTheme.chatIsLight();
        int iGlass = ChatDialogs.blur.enabled(context) ? ChatDialogs.glass(ChatDialogs.surface(zChatIsLight)) : ChatDialogs.surface(zChatIsLight);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(LABEL_SP * f);
        gradientDrawable.setColor(iGlass);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setClipToOutline(true);
        linearLayout.setElevation(12.0f * f);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(ChatDialogs.outline(zChatIsLight));
        gradientDrawable2.setSize(0, Math.max(1, (int) f));
        linearLayout.setDividerDrawable(gradientDrawable2);
        linearLayout.setShowDividers(2);
        int i = (int) (6.0f * f);
        linearLayout.setPadding(0, i, 0, i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            linearLayout.addView(row(context, list.get(i2), list2.get(i2), zChatIsLight, f));
        }
        return linearLayout;
    }

    private static TextView row(Context context, final View view, String str, boolean z, float f) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTag(str);
        textView.setTextSize(LABEL_SP);
        textView.setTextColor(onSurface(z));
        textView.setGravity(CORNER_DP);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = (int) (18.0f * f);
        textView.setPadding(i, 0, i, 0);
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setBackground(new RippleDrawable(ColorStateList.valueOf(ChatDialogs.outline(z)), null, null));
        textView.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.FloatingMenu$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                view.performClick();
            }
        });
        Drawable drawableIcon = icon(view, (int) (20.0f * f));
        if (drawableIcon != null) {
            textView.setCompoundDrawablesRelative(drawableIcon, null, null, null);
            textView.setCompoundDrawablePadding(i / 2);
        }
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) (f * 50.0f)));
        return textView;
    }

    static ViewGroup actionBar(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        Rect rectApply = bounds.apply(view);
        for (View view2 : tree(view, MENU_SEARCH_LIMIT)) {
            if ((view2 instanceof ViewGroup) && view2 != view) {
                Rect rectApply2 = bounds.apply(view2);
                if (rectApply2.width() >= ((double) rectApply.width()) * 0.6d && rectApply2.height() > 0 && rectApply.bottom - rectApply2.bottom <= rectApply2.height()) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    if (buttons(viewGroup).size() >= 2) {
                        return viewGroup;
                    }
                }
            }
        }
        return null;
    }

    static List<View> buttons(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0 && childAt.getWidth() > 0) {
                if (!childAt.isClickable()) {
                    return Collections.emptyList();
                }
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    static View emojiRow(View view, ViewGroup viewGroup, Rect rect) {
        View view2 = null;
        Rect rect2 = null;
        for (View view3 : tree(view, MENU_SEARCH_LIMIT)) {
            if (view3 != view && view3 != viewGroup && !within(view3, viewGroup) && view3.getVisibility() == 0) {
                Rect rectApply = bounds.apply(view3);
                if (rectApply.width() > 0 && rectApply.height() > 0 && rectApply.height() <= rect.height() / 3 && rectApply.top < bounds.apply(viewGroup).top && (rect2 == null || rectApply.bottom > rect2.bottom)) {
                    view2 = view3;
                    rect2 = rectApply;
                }
            }
        }
        return view2;
    }

    static Rect bubble(View view, Rect rect, float f) {
        View viewPressed = pressed(view, null, rect, f);
        if (viewPressed == null) {
            return null;
        }
        return bounds.apply(viewPressed);
    }

    static View pressed(View view, View view2, Rect rect, float f) {
        View view3 = null;
        if (view == null) {
            return null;
        }
        int i = (int) (f * 24.0f);
        int iWidth = bounds.apply(view).width();
        int i2 = Integer.MAX_VALUE;
        Rect rect2 = null;
        int i3 = 0;
        View view4 = null;
        for (View view5 : tree(view, view2, CHAT_SEARCH_LIMIT)) {
            if (view5.isLongClickable() || view5.isClickable()) {
                if (view5.getVisibility() == 0) {
                    Rect rectApply = bounds.apply(view5);
                    if (rectApply.width() > 0 && rectApply.height() > 0) {
                        int iAbs = Math.abs(rectApply.top - rect.bottom);
                        if (iAbs > i) {
                            int iWidth2 = rectApply.width() * rectApply.height();
                            if (rectApply.top < rect.bottom && rectApply.bottom > rect.bottom && rectApply.width() < iWidth && rectApply.height() >= rect.height() * 2 && iWidth2 > i3) {
                                view4 = view5;
                                i3 = iWidth2;
                            }
                        } else if (iAbs < i2 || (iAbs == i2 && rect2 != null && rectApply.height() < rect2.height())) {
                            view3 = view5;
                            rect2 = rectApply;
                            i2 = iAbs;
                        }
                    }
                }
            }
        }
        if (view3 != null && view4 != null) {
            Rect rectApply2 = bounds.apply(view4);
            if (rect2.top >= rectApply2.top && rect2.bottom <= rectApply2.bottom) {
                return view4;
            }
        }
        return view3 != null ? view3 : view4;
    }

    static String label(View view) {
        CharSequence text;
        CharSequence text2;
        CharSequence contentDescription = view.getContentDescription();
        if (contentDescription != null && contentDescription.toString().trim().length() > 0) {
            return contentDescription.toString().trim();
        }
        if ((view instanceof TextView) && (text2 = ((TextView) view).getText()) != null && text2.toString().trim().length() > 0) {
            return text2.toString().trim();
        }
        for (View view2 : tree(view, CORNER_DP)) {
            if ((view2 instanceof TextView) && (text = ((TextView) view2).getText()) != null && text.toString().trim().length() > 0) {
                return text.toString().trim();
            }
        }
        return null;
    }

    static Drawable icon(View view, int i) {
        Drawable drawable;
        for (View view2 : tree(view, CORNER_DP)) {
            if ((view2 instanceof ImageView) && (drawable = ((ImageView) view2).getDrawable()) != null && drawable.getConstantState() != null) {
                Drawable drawableMutate = drawable.getConstantState().newDrawable(view.getResources()).mutate();
                drawableMutate.setBounds(0, 0, i, i);
                return drawableMutate;
            }
        }
        return null;
    }

    static FrameLayout frame(View view) {
        ViewGroup viewGroup = view.getParent() instanceof ViewGroup ? (ViewGroup) view.getParent() : null;
        for (int i = 0; viewGroup != null && i < MAX_ACTIONS; i++) {
            if ((viewGroup instanceof FrameLayout) && viewGroup.getWidth() >= view.getWidth()) {
                return (FrameLayout) viewGroup;
            }
            viewGroup = viewGroup.getParent() instanceof ViewGroup ? (ViewGroup) viewGroup.getParent() : null;
        }
        return null;
    }

    private static List<View> tree(View view, int i) {
        return tree(view, null, i);
    }

    private static List<View> tree(View view, View view2, int i) {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(view);
        while (!arrayDeque.isEmpty() && arrayList.size() < i) {
            View view3 = (View) arrayDeque.poll();
            if (view3 != view2) {
                arrayList.add(view3);
                if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                        arrayDeque.add(viewGroup.getChildAt(i2));
                    }
                }
            }
        }
        return arrayList;
    }

    private static boolean within(View view, View view2) {
        for (int i = 0; view != null && i < CORNER_DP; i++) {
            if (view == view2) {
                return true;
            }
            view = view.getParent() instanceof View ? (View) view.getParent() : null;
        }
        return false;
    }

    static Rect resting(View view) {
        Rect rect = new Rect(bounds.apply(view));
        rect.offset(-Math.round(view.getTranslationX()), -Math.round(view.getTranslationY()));
        return rect;
    }

    static Rect on(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new Rect(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
    }

    static int onSurface(boolean z) {
        return z ? -16448251 : -1775893;
    }

    private static float density(Context context) {
        if (context == null) {
            return 1.0f;
        }
        float f = context.getResources().getDisplayMetrics().density;
        if (f <= 0.0f) {
            return 1.0f;
        }
        return f;
    }

    static void resetForTests() {
        dressed.clear();
        bounds = new FloatingMenu$$ExternalSyntheticLambda0();
    }
}
