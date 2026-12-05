package app.hushmessenger.extension;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class TabIconsRow {
    private static volatile /* synthetic */ int[] $SWITCH_TABLE$app$hushmessenger$extension$HomeHeaderPicture$Refusal;
    private static Job job;
    private static String picking;
    private LinearLayout list;
    private final SettingsActivity page;
    static int copyTimeoutMillis = 60000;
    private static WeakReference<TabIconsRow> shown = new WeakReference<>(null);

    static /* synthetic */ int[] $SWITCH_TABLE$app$hushmessenger$extension$HomeHeaderPicture$Refusal() {
        int[] iArr = $SWITCH_TABLE$app$hushmessenger$extension$HomeHeaderPicture$Refusal;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[HomeHeaderPicture.Refusal.valuesCustom().length];
        try {
            iArr2[HomeHeaderPicture.Refusal.NOT_A_PICTURE.ordinal()] = 2;
        } catch (NoSuchFieldError e) {
        }
        try {
            iArr2[HomeHeaderPicture.Refusal.NOT_SAVED.ordinal()] = 4;
        } catch (NoSuchFieldError e2) {
        }
        try {
            iArr2[HomeHeaderPicture.Refusal.TOO_LARGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
        }
        try {
            iArr2[HomeHeaderPicture.Refusal.UNREADABLE.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
        }
        $SWITCH_TABLE$app$hushmessenger$extension$HomeHeaderPicture$Refusal = iArr2;
        return iArr2;
    }

    TabIconsRow(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void addTo(LinearLayout linearLayout) {
        shown = new WeakReference<>(this);
        this.list = this.page.ui.column();
        this.list.setTag("tab_icons_list");
        this.page.ui.add(linearLayout, this.list, 0);
        this.page.ui.add(linearLayout, this.page.ui.text(this.page.text.get("tab_icons_help", 20), 13, this.page.ui.muted, false), 8);
        fill(null);
    }

    void fill(String str) {
        final View viewFindViewWithTag;
        this.page.updateRestartRow();
        if (this.list == null) {
            return;
        }
        this.list.removeAllViews();
        for (String str2 : TabIcons.SHOWN) {
            addRow(str2);
        }
        if (str != null && (viewFindViewWithTag = this.list.findViewWithTag(str)) != null && viewFindViewWithTag.isEnabled() && viewFindViewWithTag.getVisibility() == 0) {
            viewFindViewWithTag.post(new Runnable() { // from class: app.hushmessenger.extension.TabIconsRow$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    viewFindViewWithTag.performAccessibilityAction(64, null);
                }
            });
        }
    }

    private void addRow(final String str) {
        String str2;
        SettingsUi settingsUi = this.page.ui;
        SettingsText settingsText = this.page.text;
        String str3 = settingsText.get("tab_icons_tab_" + str, new Object[0]);
        boolean zIsFile = TabIcons.file(this.page, str).isFile();
        boolean z = job != null;
        LinearLayout linearLayoutRow = settingsUi.row();
        linearLayoutRow.setTag("tab_icons_row_" + str);
        if (settingsUi.largeText) {
            linearLayoutRow.setOrientation(1);
        }
        if (z && str.equals(job.key)) {
            str2 = settingsText.get("tab_icons_copying", new Object[0]);
        } else {
            str2 = settingsText.get(zIsFile ? "tab_icons_yours" : "tab_icons_plain", new Object[0]);
        }
        linearLayoutRow.addView(settingsUi.text(str3 + " · " + str2, 15, settingsUi.text, false), new LinearLayout.LayoutParams(settingsUi.largeText ? -1 : 0, -2, !settingsUi.largeText ? 1 : 0));
        Button button = settingsUi.button(settingsText.get("tab_icons_choose", new Object[0]));
        button.setTag("tab_icons_choose_" + str);
        button.setContentDescription(settingsText.get("tab_icons_choose", new Object[0]) + ", " + str3);
        button.setEnabled(!z);
        button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.TabIconsRow$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m261lambda$1$apphushmessengerextensionTabIconsRow(str, view);
            }
        });
        linearLayoutRow.addView(button, new LinearLayout.LayoutParams(-2, -2));
        if (zIsFile) {
            Button buttonDestructiveButton = settingsUi.destructiveButton(settingsText.get("tab_icons_remove", new Object[0]));
            buttonDestructiveButton.setTag("tab_icons_remove_" + str);
            buttonDestructiveButton.setContentDescription(settingsText.get("tab_icons_remove", new Object[0]) + ", " + str3);
            buttonDestructiveButton.setEnabled(!z);
            buttonDestructiveButton.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.TabIconsRow$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m262lambda$2$apphushmessengerextensionTabIconsRow(str, view);
                }
            });
            linearLayoutRow.addView(buttonDestructiveButton, new LinearLayout.LayoutParams(-2, -2));
        }
        settingsUi.add(this.list, linearLayoutRow, 8);
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-TabIconsRow, reason: not valid java name */
    /* synthetic */ void m261lambda$1$apphushmessengerextensionTabIconsRow(String str, View view) {
        pick(str);
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-TabIconsRow, reason: not valid java name */
    /* synthetic */ void m262lambda$2$apphushmessengerextensionTabIconsRow(String str, View view) {
        removePicture(str);
    }

    private void pick(String str) {
        if (job != null) {
            return;
        }
        picking = str;
        try {
            this.page.startActivityForResult(new Intent("android.intent.action.OPEN_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType("image/*"), 7107);
        } catch (ActivityNotFoundException e) {
            this.page.feedback(this.page.text.get("font_file_no_picker", new Object[0]), 1);
        } catch (RuntimeException e2) {
            this.page.feedback(this.page.text.get("font_file_picker_failed", new Object[0]), 1);
        }
    }

    void pictureResult(int i, Intent intent) {
        String str = picking;
        picking = null;
        if (i != -1 || intent == null || intent.getData() == null || str == null) {
            return;
        }
        if (!"content".equals(intent.getData().getScheme())) {
            this.page.feedback(this.page.text.get("tab_icons_unreadable", new Object[0]), 1);
            return;
        }
        if (job != null) {
            this.page.feedback(this.page.text.get("tab_icons_busy", new Object[0]), 1);
            return;
        }
        Job job2 = new Job(this.page.getApplicationContext(), intent.getData(), this.page.text, str);
        job = job2;
        fill(null);
        job2.handler.postDelayed(job2.deadline, Math.max(1, copyTimeoutMillis));
        try {
            job2.worker.start();
        } catch (OutOfMemoryError | RuntimeException e) {
            Log.w("MessengerLM", "Can't start the tab icon copy: " + e.getClass().getSimpleName());
            job2.handler.removeCallbacks(job2.deadline);
            job = null;
            fill(null);
            this.page.feedback(this.page.text.get("tab_icons_not_saved", new Object[0]), 1);
        }
    }

    private void removePicture(final String str) {
        if (job != null) {
            return;
        }
        File file = TabIcons.file(this.page, str);
        final byte[] bArrKeep = HomeHeaderPicture.keep(file);
        boolean zRemove = HomeHeaderPicture.remove(file, new ChoiceFiles$$ExternalSyntheticLambda2());
        fill("tab_icons_choose_" + str);
        this.page.feedback(this.page.text.get(zRemove ? "tab_icons_removed" : "tab_icons_remove_failed", new Object[0]), 0);
        if (!zRemove || bArrKeep == null) {
            return;
        }
        this.page.offerUndo(this.page.text.format("tab_icons_remove", new Object[0]), new Runnable() { // from class: app.hushmessenger.extension.TabIconsRow$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m263lambda$4$apphushmessengerextensionTabIconsRow(str, bArrKeep);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: putBack, reason: merged with bridge method [inline-methods] */
    public void m263lambda$4$apphushmessengerextensionTabIconsRow(String str, byte[] bArr) {
        File file = TabIcons.file(this.page, str);
        if (job != null || file.isFile()) {
            return;
        }
        boolean zRestore = HomeHeaderPicture.restore(bArr, file, new ChoiceFiles$$ExternalSyntheticLambda2());
        fill(null);
        if (!zRestore) {
            this.page.feedback(this.page.text.get("tab_icons_not_saved", new Object[0]), 1);
        }
    }

    static String refusal(SettingsText settingsText, HomeHeaderPicture.Refusal refusal) {
        switch ($SWITCH_TABLE$app$hushmessenger$extension$HomeHeaderPicture$Refusal()[refusal.ordinal()]) {
            case TonePalette.NEUTRAL /* 1 */:
                return settingsText.get("tab_icons_unreadable", new Object[0]);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return settingsText.get("tab_icons_not_picture", new Object[0]);
            case 3:
                return settingsText.get("tab_icons_too_large", 20);
            default:
                return settingsText.get("tab_icons_not_saved", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TabIconsRow shownRow() {
        TabIconsRow tabIconsRow = shown.get();
        if (tabIconsRow == null || !tabIconsRow.page.isDestroyed()) {
            return tabIconsRow;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void say(Context context, String str) {
        TabIconsRow tabIconsRowShownRow = shownRow();
        if (tabIconsRowShownRow != null) {
            tabIconsRowShownRow.fill(null);
            tabIconsRowShownRow.page.feedback(str, 1);
        } else {
            if (SettingsActivity.toast != null) {
                SettingsActivity.toast.cancel();
            }
            SettingsActivity.toast = Toast.makeText(context, str, 1);
            SettingsActivity.toast.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class Job implements Runnable {
        static final int GIVEN_UP = 2;
        static final int RUNNING = 0;
        static final int SAVING = 1;

        /* JADX INFO: renamed from: app, reason: collision with root package name */
        final Context f3app;
        final String key;
        final Uri uri;
        final SettingsText words;
        final AtomicInteger state = new AtomicInteger(0);
        final Handler handler = new Handler(Looper.getMainLooper());
        final Runnable deadline = new Runnable() { // from class: app.hushmessenger.extension.TabIconsRow$Job$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.giveUp();
            }
        };
        final Thread worker = new Thread(this, "MessengerLMTabIconCopy");

        Job(Context context, Uri uri, SettingsText settingsText, String str) {
            this.f3app = context;
            this.uri = uri;
            this.words = settingsText;
            this.key = str;
            this.worker.setDaemon(true);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0098  */
        @Override // java.lang.Runnable
        public void run() {
            final boolean z;
            Handler handler;
            Runnable runnable;
            final String str = this.words.get("tab_icons_not_saved", new Object[0]);
            try {
                try {
                    try {
                        try {
                            HomeHeaderPicture.copy(this.f3app.getContentResolver().openInputStream(this.uri), TabIcons.file(this.f3app, this.key), new BooleanSupplier() { // from class: app.hushmessenger.extension.TabIconsRow$Job$$ExternalSyntheticLambda1
                                @Override // java.util.function.BooleanSupplier
                                public final boolean getAsBoolean() {
                                    return this.f$0.m265lambda$2$apphushmessengerextensionTabIconsRow$Job();
                                }
                            }, 128, 128, new ChoiceFiles$$ExternalSyntheticLambda2());
                            final String str2 = this.words.get("tab_icons_saved", new Object[0]);
                            z = this.state.get() == 2;
                            handler = this.handler;
                            runnable = new Runnable() { // from class: app.hushmessenger.extension.TabIconsRow$Job$$ExternalSyntheticLambda2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.m264lambda$1$apphushmessengerextensionTabIconsRow$Job(z, str2);
                                }
                            };
                        } catch (RuntimeException e) {
                            e = e;
                            Log.e("MessengerLM", "Can't copy the tab icon: " + e.getClass().getSimpleName());
                            z = this.state.get() == 2;
                            this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.TabIconsRow$Job$$ExternalSyntheticLambda2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.m264lambda$1$apphushmessengerextensionTabIconsRow$Job(z, str);
                                }
                            });
                            return;
                        }
                    } catch (IOException | RuntimeException e2) {
                        throw new HomeHeaderPicture.Refused(HomeHeaderPicture.Refusal.UNREADABLE, e2.getClass().getSimpleName());
                    }
                } catch (HomeHeaderPicture.Refused e3) {
                    Log.w("MessengerLM", "Tab icon not taken: " + String.valueOf(e3.reason));
                    final String strRefusal = TabIconsRow.refusal(this.words, e3.reason);
                    z = this.state.get() == 2;
                    handler = this.handler;
                    runnable = new Runnable() { // from class: app.hushmessenger.extension.TabIconsRow$Job$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m264lambda$1$apphushmessengerextensionTabIconsRow$Job(z, strRefusal);
                        }
                    };
                } catch (LinkageError e4) {
                    e = e4;
                    Log.e("MessengerLM", "Can't copy the tab icon: " + e.getClass().getSimpleName());
                    if (this.state.get() == 2) {
                    }
                    this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.TabIconsRow$Job$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m264lambda$1$apphushmessengerextensionTabIconsRow$Job(z, str);
                        }
                    });
                    return;
                } catch (OutOfMemoryError e5) {
                    e = e5;
                    Log.e("MessengerLM", "Can't copy the tab icon: " + e.getClass().getSimpleName());
                    if (this.state.get() == 2) {
                    }
                    this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.TabIconsRow$Job$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m264lambda$1$apphushmessengerextensionTabIconsRow$Job(z, str);
                        }
                    });
                    return;
                }
                handler.post(runnable);
            } catch (Throwable th) {
                z = this.state.get() == 2;
                this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.TabIconsRow$Job$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m264lambda$1$apphushmessengerextensionTabIconsRow$Job(z, str);
                    }
                });
                throw th;
            }
        }

        /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-TabIconsRow$Job, reason: not valid java name */
        /* synthetic */ boolean m265lambda$2$apphushmessengerextensionTabIconsRow$Job() {
            return this.state.compareAndSet(0, 1);
        }

        /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-TabIconsRow$Job, reason: not valid java name */
        /* synthetic */ void m264lambda$1$apphushmessengerextensionTabIconsRow$Job(boolean z, String str) {
            this.handler.removeCallbacks(this.deadline);
            if (TabIconsRow.job == this) {
                TabIconsRow.job = null;
            }
            if (z) {
                TabIconsRow tabIconsRowShownRow = TabIconsRow.shownRow();
                if (tabIconsRowShownRow != null) {
                    tabIconsRowShownRow.fill(null);
                    return;
                }
                return;
            }
            TabIconsRow.say(this.f3app, str);
        }

        void giveUp() {
            if (this.state.compareAndSet(0, 2)) {
                if (TabIconsRow.job == this) {
                    TabIconsRow.job = null;
                }
                this.worker.interrupt();
                TabIconsRow.say(this.f3app, this.words.get("tab_icons_timeout", new Object[0]));
            }
        }
    }
}
