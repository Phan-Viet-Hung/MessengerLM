package app.hushmessenger.extension;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class LocalChatSearch {
    static final String KEY = "local_chat_search";
    private static volatile Object chat;
    private static volatile String words;

    private LocalChatSearch() {
    }

    public static void query(Object obj, String str) {
        chat = obj;
        words = str;
    }

    public static void attach(View view) throws PackageManager.NameNotFoundException {
        if (view != null) {
            try {
                if (Settings.enabled(KEY) && Settings.available(KEY)) {
                    SavedBar savedBar = new SavedBar(view);
                    view.addOnAttachStateChangeListener(savedBar);
                    if (view.isAttachedToWindow()) {
                        savedBar.onViewAttachedToWindow(view);
                    }
                }
            } catch (RuntimeException e) {
                Settings.hookFailedPrivately(KEY, "Couldn't add the saved messages button", e);
            }
        }
    }

    static Intent screen(Context context) {
        Object obj = chat;
        if (obj instanceof Parcelable) {
            return new Intent(context, (Class<?>) LocalSearchActivity.class).putExtra("hush_chat", (Parcelable) obj).putExtra("hush_chat_key", obj.toString()).putExtra("hush_words", words);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class SavedBar implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {
        private LinearLayout bar;
        private ViewGroup content;
        private final View list;
        private ViewTreeObserver observer;
        private final Rect visible = new Rect();
        private final int[] where = new int[2];

        SavedBar(View view) {
            this.list = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) throws PackageManager.NameNotFoundException {
            try {
                if (this.bar != null) {
                    return;
                }
                View viewFindViewById = view.getRootView().findViewById(R.id.content);
                if (viewFindViewById instanceof FrameLayout) {
                    this.content = (ViewGroup) viewFindViewById;
                    this.bar = bar(view.getContext());
                    this.content.addView(this.bar, new FrameLayout.LayoutParams(-1, -2, 80));
                    this.observer = this.content.getViewTreeObserver();
                    this.observer.addOnGlobalLayoutListener(this);
                }
            } catch (RuntimeException e) {
                Settings.hookFailedPrivately(LocalChatSearch.KEY, "Couldn't show the saved messages button", e);
            }
        }

        private static LinearLayout bar(final Context context) {
            SettingsUi settingsUi = new SettingsUi(context, MaterialYouTheme.chatIsLight());
            LinearLayout linearLayoutColumn = settingsUi.column();
            linearLayoutColumn.setBackgroundColor(settingsUi.background);
            linearLayoutColumn.setPadding(settingsUi.dp(16), settingsUi.dp(8), settingsUi.dp(16), settingsUi.dp(8));
            Button button = settingsUi.button(new SettingsText(context).get("local_search_open", new Object[0]));
            button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.LocalChatSearch$SavedBar$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws PackageManager.NameNotFoundException {
                    LocalChatSearch.SavedBar.lambda$0(context, view);
                }
            });
            linearLayoutColumn.addView(button);
            return linearLayoutColumn;
        }

        static /* synthetic */ void lambda$0(Context context, View view) throws PackageManager.NameNotFoundException {
            try {
                Intent intentScreen = LocalChatSearch.screen(context);
                if (intentScreen != null) {
                    context.startActivity(intentScreen);
                }
            } catch (RuntimeException e) {
                Settings.hookFailedPrivately(LocalChatSearch.KEY, "Couldn't open the saved messages search", e);
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.bar == null || this.content == null) {
                return;
            }
            this.bar.setVisibility(this.list.isShown() ? 0 : 8);
            this.content.getWindowVisibleDisplayFrame(this.visible);
            this.content.getLocationOnScreen(this.where);
            int iMax = Math.max(0, (this.where[1] + this.content.getHeight()) - this.visible.bottom);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.bar.getLayoutParams();
            if (layoutParams.bottomMargin == iMax) {
                return;
            }
            layoutParams.bottomMargin = iMax;
            this.bar.setLayoutParams(layoutParams);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (this.observer != null && this.observer.isAlive()) {
                this.observer.removeOnGlobalLayoutListener(this);
            } else if (this.content != null) {
                this.content.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
            if (this.content != null && this.bar != null) {
                this.content.removeView(this.bar);
            }
            this.observer = null;
            this.content = null;
            this.bar = null;
        }
    }
}
