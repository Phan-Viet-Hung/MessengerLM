package app.hushmessenger.extension;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.format.DateFormat;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.function.BiConsumer;
import java.util.function.Function;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class MessageLogSheet {
    private static final int ENTRY_FACE = 32;
    private static final int ENTRY_GAP = 8;
    private static final int MESSAGE_LOG_FACES = 64;
    static final int MESSAGE_LOG_PAGE = 20;
    static final String OPEN_EXTRA = "hush_open_message_log";
    static final String THREAD_EXTRA = "hush_message_log_thread";
    private boolean messageLogByChat;
    private Button messageLogClear;
    private boolean messageLogClearFailed;
    private MessageLogClearJob messageLogClearJob;
    private Dialog messageLogDialog;
    private long messageLogFaceGeneration;
    private long messageLogGeneration;
    private MessageLogSearch.Index messageLogIndex;
    private LinearLayout messageLogKinds;
    private LinearLayout messageLogList;
    private MessageLogLook messageLogLook;
    private Runnable messageLogMore;
    private LinearLayout messageLogResults;
    private Button messageLogSaveCsv;
    private Button messageLogSaveText;
    private int messageLogSaving;
    private ScrollView messageLogScroll;
    private boolean messageLogSecured;
    private String messageLogThread;
    private SettingsUi messageLogUi;
    private boolean messageLogUndo;
    private boolean messageLogUnsentOnly;
    private Dialog messageLogVideoDialog;
    private final SettingsActivity page;
    private static final String[] KINDS = {"message_log_kind_all", "message_log_kind_direct", "message_log_kind_groups"};
    private static final ExecutorService MESSAGE_LOG_PICTURES = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda14
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return MessageLogSheet.lambda$1(runnable);
        }
    });
    private static final ExecutorService MESSAGE_LOG_WORK = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda15
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return MessageLogSheet.lambda$0(runnable);
        }
    });
    private String messageLogQuery = "";
    private int messageLogKind = 0;
    private final Map<String, Bitmap> messageLogFaces = new LinkedHashMap<String, Bitmap>(16, 0.75f, true) { // from class: app.hushmessenger.extension.MessageLogSheet.1
        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<String, Bitmap> entry) {
            return size() > MessageLogSheet.MESSAGE_LOG_FACES;
        }
    };
    private final Map<String, List<MessageLogFace>> messageLogFacesWaiting = new HashMap();
    private final Set<String> messageLogNoFace = new HashSet();

    static /* synthetic */ Thread lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMMessageLogPictures");
        thread.setDaemon(true);
        return thread;
    }

    static /* synthetic */ Thread lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMMessageLogWork");
        thread.setDaemon(true);
        return thread;
    }

    MessageLogSheet(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void restoreState(Bundle bundle) {
        this.messageLogClearFailed = bundle.getBoolean("message_log_clear_failed");
        this.messageLogSaving = bundle.getInt("message_log_saving");
        this.messageLogQuery = bundle.getString("message_log_query", "");
        this.messageLogThread = bundle.getString("message_log_thread");
        this.messageLogUnsentOnly = bundle.getBoolean("message_log_unsent");
        this.messageLogByChat = bundle.getBoolean("message_log_by_chat");
        this.messageLogKind = bundle.getInt("message_log_kind", 0);
    }

    void saveState(Bundle bundle) {
        bundle.putBoolean("message_log_open", this.messageLogDialog != null && this.messageLogDialog.isShowing());
        bundle.putBoolean("message_log_clear_failed", this.messageLogClearFailed);
        bundle.putInt("message_log_saving", this.messageLogSaving);
        bundle.putString("message_log_query", this.messageLogQuery);
        bundle.putString("message_log_thread", this.messageLogThread);
        bundle.putBoolean("message_log_unsent", this.messageLogUnsentOnly);
        bundle.putBoolean("message_log_by_chat", this.messageLogByChat);
        bundle.putInt("message_log_kind", this.messageLogKind);
    }

    void adopt(Object obj, View view) {
        if (obj instanceof MessageLogClearJob) {
            this.messageLogClearJob = (MessageLogClearJob) obj;
            this.messageLogClearJob.owner = new WeakReference<>(this);
            if (this.messageLogClearJob.finished) {
                this.messageLogClearFailed = !this.messageLogClearJob.cleared;
                view.post(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m185lambda$2$apphushmessengerextensionMessageLogSheet();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m185lambda$2$apphushmessengerextensionMessageLogSheet() {
        messageLogCleared(this.messageLogClearJob);
    }

    Object retained() {
        return this.messageLogClearJob;
    }

    void stop() {
        if (this.messageLogClearJob != null) {
            this.messageLogClearJob.undoable = false;
        }
    }

    void destroy() {
        if (this.messageLogVideoDialog != null) {
            this.messageLogVideoDialog.dismiss();
        }
        if (this.messageLogDialog != null) {
            this.messageLogDialog.dismiss();
        }
        if (this.messageLogClearJob == null || this.messageLogClearJob.owner.get() != this) {
            return;
        }
        this.messageLogClearJob.owner.clear();
    }

    void undoTaken() {
        this.messageLogUndo = false;
        View viewFindViewWithTag = this.messageLogList == null ? null : this.messageLogList.findViewWithTag("message_log_undo");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setEnabled(false);
        }
    }

    void undoEnded() {
        if (this.messageLogUndo) {
            this.messageLogUndo = false;
            if (this.messageLogList != null) {
                loadMessageLog();
            }
        }
    }

    void addMessageLogActions(LinearLayout linearLayout) {
        LinearLayout linearLayoutRow = this.page.ui.row();
        Button button = this.page.ui.button(this.page.text.get("message_log_view", new Object[0]));
        button.setTag("message_log_view");
        button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m194lambda$3$apphushmessengerextensionMessageLogSheet(view);
            }
        });
        linearLayoutRow.addView(button);
        Button buttonDestructiveButton = this.page.ui.destructiveButton(this.page.text.get("message_log_clear", new Object[0]));
        buttonDestructiveButton.setTag("message_log_clear");
        buttonDestructiveButton.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m205lambda$4$apphushmessengerextensionMessageLogSheet(view);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(this.page.ui.dp(ENTRY_GAP));
        linearLayoutRow.addView(buttonDestructiveButton, layoutParams);
        this.page.ui.add(linearLayout, linearLayoutRow, ENTRY_GAP);
        this.page.ui.add(linearLayout, this.page.ui.text(this.page.text.get("message_log_keep", new Object[0]), 14, this.page.ui.text, true), 12);
        RadioGroup radioGroup = new RadioGroup(this.page);
        radioGroup.setTag("message_log_keep");
        radioGroup.setOrientation(1);
        int iKeepDays = MessageLog.keepDays();
        int[] iArr = MessageLog.KEEP_CHOICES;
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            final int i2 = iArr[i];
            RadioButton radioButtonRadio = this.page.radio("message_log_keep_" + i2, this.page.text.get("message_log_keep_" + i2, new Object[0]));
            radioButtonRadio.setChecked(i2 == iKeepDays);
            radioButtonRadio.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda13
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m215lambda$5$apphushmessengerextensionMessageLogSheet(i2, view);
                }
            });
            radioGroup.addView(radioButtonRadio, new RadioGroup.LayoutParams(-1, -2));
        }
        this.page.ui.add(linearLayout, radioGroup, 4);
    }

    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m194lambda$3$apphushmessengerextensionMessageLogSheet(View view) {
        showMessageLog();
    }

    /* JADX INFO: renamed from: lambda$4$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m205lambda$4$apphushmessengerextensionMessageLogSheet(View view) {
        clearMessageLog();
    }

    /* JADX INFO: renamed from: lambda$5$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m215lambda$5$apphushmessengerextensionMessageLogSheet(int i, View view) {
        keepMessagesFor(i);
    }

    private void keepMessagesFor(int i) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jKeepMs = MessageLog.keepMs(jCurrentTimeMillis);
        MessageLog.keepFor(i, jCurrentTimeMillis);
        if (i != 0) {
            str = this.page.text.get((jKeepMs > 0L ? 1 : (jKeepMs == 0L ? 0 : -1)) == 0 || ((((long) i) * 86400000) > jKeepMs ? 1 : ((((long) i) * 86400000) == jKeepMs ? 0 : -1)) < 0 ? "message_log_keep_shorter" : "message_log_keep_changed", this.page.text.format("message_log_keep_" + i, new Object[0]));
        } else {
            str = this.page.text.get("message_log_keep_forever", new Object[0]);
        }
        this.page.feedback(str, 1);
    }

    void showMessageLog(String str) {
        if (this.messageLogDialog != null) {
            return;
        }
        if (str == null || str.isEmpty()) {
            str = null;
        }
        this.messageLogThread = str;
        showMessageLog();
    }

    void showMessageLog() {
        if (this.page.isFinishing() || this.page.isDestroyed() || this.messageLogDialog != null) {
            return;
        }
        this.messageLogLook = MessageLogLook.current();
        this.messageLogUi = new SettingsUi(this.page, this.messageLogLook);
        SettingsDialog settingsDialog = new SettingsDialog(this.page, this.messageLogUi, this.page.text, this.page.text.get("message_log_title", new Object[0]), this.page.text.get(messageLogHint(), new Object[0]));
        final Dialog dialog = settingsDialog.dialog;
        this.messageLogDialog = dialog;
        hideFromRecents(dialog);
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda23
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f$0.m223lambda$6$apphushmessengerextensionMessageLogSheet(dialogInterface);
            }
        });
        this.messageLogList = settingsDialog.body;
        this.messageLogScroll = settingsDialog.scroll;
        settingsDialog.scroll.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda24
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                this.f$0.m224lambda$7$apphushmessengerextensionMessageLogSheet(view, i, i2, i3, i4);
            }
        });
        settingsDialog.scroll.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda25
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f$0.moreMessageLogIfNear();
            }
        });
        this.messageLogClear = this.messageLogUi.destructiveButton(this.page.text.get("message_log_clear", new Object[0]));
        this.messageLogClear.setTag("message_log_dialog_clear");
        this.messageLogClear.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda26
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m225lambda$9$apphushmessengerextensionMessageLogSheet(view);
            }
        });
        settingsDialog.action(this.messageLogClear);
        Button buttonPrimaryButton = this.messageLogUi.primaryButton(this.page.text.get("message_log_close", new Object[0]));
        buttonPrimaryButton.setTag("message_log_dialog_close");
        buttonPrimaryButton.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda27
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        settingsDialog.action(buttonPrimaryButton);
        settingsDialog.show();
        loadMessageLog();
    }

    /* JADX INFO: renamed from: lambda$6$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m223lambda$6$apphushmessengerextensionMessageLogSheet(DialogInterface dialogInterface) {
        showInRecents();
        if (this.messageLogVideoDialog != null) {
            this.messageLogVideoDialog.dismiss();
        }
        MessageLogClip.stop();
        if (this.messageLogDialog == dialogInterface) {
            forgetMessageLogFaces();
            this.messageLogDialog = null;
            this.messageLogList = null;
            this.messageLogScroll = null;
            this.messageLogMore = null;
            this.messageLogClear = null;
            this.messageLogUnsentOnly = false;
            this.messageLogQuery = "";
            this.messageLogThread = null;
            this.messageLogByChat = false;
            this.messageLogKind = 0;
            this.messageLogKinds = null;
            this.messageLogIndex = null;
            this.messageLogResults = null;
            this.messageLogSaveText = null;
            this.messageLogSaveCsv = null;
            this.messageLogGeneration++;
        }
    }

    /* JADX INFO: renamed from: lambda$7$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m224lambda$7$apphushmessengerextensionMessageLogSheet(View view, int i, int i2, int i3, int i4) {
        moreMessageLogIfNear();
    }

    /* JADX INFO: renamed from: lambda$9$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m225lambda$9$apphushmessengerextensionMessageLogSheet(View view) {
        clearMessageLog();
    }

    private void hideFromRecents(Dialog dialog) {
        if (Build.VERSION.SDK_INT >= 33) {
            this.page.setRecentsScreenshotEnabled(false);
            return;
        }
        Window window = this.page.getWindow();
        this.messageLogSecured = (window.getAttributes().flags & 8192) == 0;
        if (this.messageLogSecured) {
            window.addFlags(8192);
        }
        if (dialog.getWindow() != null) {
            dialog.getWindow().addFlags(8192);
        }
    }

    private void showInRecents() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.page.setRecentsScreenshotEnabled(true);
        } else if (this.messageLogSecured) {
            this.messageLogSecured = false;
            this.page.getWindow().clearFlags(8192);
        }
    }

    private SettingsUi ui() {
        SettingsUi settingsUi = this.messageLogUi;
        return settingsUi != null ? settingsUi : this.page.ui;
    }

    private MessageLogLook look() {
        MessageLogLook messageLogLook = this.messageLogLook;
        return messageLogLook != null ? messageLogLook : MessageLogLook.current();
    }

    private void loadMessageLog() {
        final LinearLayout linearLayout = this.messageLogList;
        if (linearLayout == null) {
            return;
        }
        final long j = 1 + this.messageLogGeneration;
        this.messageLogGeneration = j;
        this.messageLogMore = null;
        this.messageLogResults = null;
        this.messageLogIndex = null;
        forgetMessageLogFaces();
        linearLayout.removeAllViews();
        final SettingsUi settingsUiUi = ui();
        final SettingsText settingsText = this.page.text;
        TextView textViewText = settingsUiUi.text(settingsText.get("message_log_loading", new Object[0]), 14, settingsUiUi.muted, false);
        textViewText.setAccessibilityLiveRegion(1);
        linearLayout.addView(textViewText);
        if (this.messageLogClear != null) {
            this.messageLogClear.setEnabled(false);
        }
        if (this.messageLogClearJob == null || this.messageLogClearJob.finished) {
            new Thread(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda29
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m176lambda$11$apphushmessengerextensionMessageLogSheet(linearLayout, j, settingsUiUi, settingsText);
                }
            }, "MessengerLMMessageLogView").start();
        }
    }

    /* JADX INFO: renamed from: lambda$11$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m176lambda$11$apphushmessengerextensionMessageLogSheet(final LinearLayout linearLayout, final long j, final SettingsUi settingsUi, final SettingsText settingsText) {
        final MessageLog.LoadResult loadResult = MessageLog.loadResult();
        final MessageLogSearch.Index index = new MessageLogSearch.Index(loadResult.entries, loadResult.names);
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda31
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m177lambda$12$apphushmessengerextensionMessageLogSheet(linearLayout, j, loadResult, settingsUi, settingsText, index);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$12$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m177lambda$12$apphushmessengerextensionMessageLogSheet(LinearLayout linearLayout, long j, MessageLog.LoadResult loadResult, SettingsUi settingsUi, SettingsText settingsText, MessageLogSearch.Index index) {
        if (this.messageLogList != linearLayout || j != this.messageLogGeneration) {
            return;
        }
        linearLayout.removeAllViews();
        if (this.messageLogClear != null) {
            this.messageLogClear.setEnabled(loadResult.failed || loadResult.setAside || this.messageLogClearFailed || !loadResult.entries.isEmpty());
        }
        if (loadResult.failed || this.messageLogClearFailed) {
            LinearLayout linearLayoutMessageLogPanel = messageLogPanel(settingsUi);
            linearLayoutMessageLogPanel.setAccessibilityLiveRegion(1);
            linearLayoutMessageLogPanel.addView(settingsUi.text(settingsText.get(this.messageLogClearFailed ? "message_log_clear_failed" : "message_log_load_failed", new Object[0]), 18, settingsUi.error, true));
            settingsUi.add(linearLayoutMessageLogPanel, settingsUi.text(settingsText.get(this.messageLogClearFailed ? "message_log_clear_help" : "message_log_load_help", new Object[0]), 14, settingsUi.muted, false), ENTRY_GAP);
            Button button = settingsUi.button(settingsText.get(this.messageLogClearFailed ? "message_log_clear" : "retry", new Object[0]));
            button.setTag("message_log_retry");
            button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda39
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m178lambda$13$apphushmessengerextensionMessageLogSheet(view);
                }
            });
            settingsUi.add(linearLayoutMessageLogPanel, button, 16);
            settingsUi.add(linearLayout, linearLayoutMessageLogPanel, 0);
        } else {
            if (loadResult.setAside) {
                LinearLayout linearLayoutMessageLogPanel2 = messageLogPanel(settingsUi);
                linearLayoutMessageLogPanel2.setAccessibilityLiveRegion(1);
                linearLayoutMessageLogPanel2.addView(settingsUi.title(settingsText.get("message_log_set_aside", new Object[0]), 18));
                settingsUi.add(linearLayoutMessageLogPanel2, settingsUi.text(settingsText.get("message_log_set_aside_help", new Object[0]), 14, settingsUi.muted, false), ENTRY_GAP);
                Button buttonDestructiveButton = settingsUi.destructiveButton(settingsText.get("message_log_set_aside_remove", new Object[0]));
                buttonDestructiveButton.setTag("message_log_set_aside_remove");
                buttonDestructiveButton.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda40
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m179lambda$14$apphushmessengerextensionMessageLogSheet(view);
                    }
                });
                settingsUi.add(linearLayoutMessageLogPanel2, buttonDestructiveButton, 16);
                settingsUi.add(linearLayout, linearLayoutMessageLogPanel2, 0);
            }
            if (loadResult.entries.isEmpty()) {
                LinearLayout linearLayoutMessageLogPanel3 = messageLogPanel(settingsUi);
                linearLayoutMessageLogPanel3.setPadding(settingsUi.dp(MESSAGE_LOG_PAGE), settingsUi.dp(MESSAGE_LOG_PAGE), settingsUi.dp(MESSAGE_LOG_PAGE), settingsUi.dp(MESSAGE_LOG_PAGE));
                linearLayoutMessageLogPanel3.setAccessibilityLiveRegion(1);
                View view = new View(this.page);
                view.setBackground(settingsUi.shape(settingsUi.accent, 0, 0));
                linearLayoutMessageLogPanel3.addView(view, new LinearLayout.LayoutParams(settingsUi.dp(36), settingsUi.dp(4)));
                TextView textViewTitle = settingsUi.title(settingsText.get("message_log_empty", new Object[0]), 18);
                textViewTitle.setTag("message_log_empty_title");
                settingsUi.add(linearLayoutMessageLogPanel3, textViewTitle, 16);
                settingsUi.add(linearLayoutMessageLogPanel3, settingsUi.text(settingsText.get(Settings.wouldUse("message_log") ? "message_log_empty_on" : "message_log_empty_off", new Object[0]), 14, settingsUi.muted, false), ENTRY_GAP);
                if (this.messageLogUndo) {
                    Button button2 = settingsUi.button(settingsText.get("undo", new Object[0]));
                    button2.setTag("message_log_undo");
                    button2.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda41
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            this.f$0.m180lambda$15$apphushmessengerextensionMessageLogSheet(view2);
                        }
                    });
                    settingsUi.add(linearLayoutMessageLogPanel3, button2, 16);
                }
                settingsUi.add(linearLayout, linearLayoutMessageLogPanel3, loadResult.setAside ? 12 : 0);
            }
        }
        if (!loadResult.entries.isEmpty()) {
            settingsUi.add(linearLayout, settingsUi.text(settingsText.get("message_log_retention", new Object[0]), 13, settingsUi.muted, false), linearLayout.getChildCount() > 0 ? 12 : 0);
            addMessageLogTools(linearLayout, index);
            showMessageLogResults();
        }
    }

    /* JADX INFO: renamed from: lambda$13$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m178lambda$13$apphushmessengerextensionMessageLogSheet(View view) {
        if (this.messageLogClearFailed) {
            clearMessageLog();
        } else {
            loadMessageLog();
        }
    }

    /* JADX INFO: renamed from: lambda$14$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m179lambda$14$apphushmessengerextensionMessageLogSheet(View view) {
        view.setEnabled(false);
        removeSetAsideLog();
    }

    /* JADX INFO: renamed from: lambda$15$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m180lambda$15$apphushmessengerextensionMessageLogSheet(View view) {
        this.page.undo();
    }

    private static LinearLayout messageLogPanel(SettingsUi settingsUi) {
        LinearLayout linearLayoutPanel = settingsUi.panel();
        linearLayoutPanel.setBackground(settingsUi.shape(settingsUi.dialog, settingsUi.card, 18, 1));
        return linearLayoutPanel;
    }

    private void addMessageLogTools(LinearLayout linearLayout, MessageLogSearch.Index index) {
        SettingsUi settingsUiUi = ui();
        MessageLogLook messageLogLookLook = look();
        final SettingsText settingsText = this.page.text;
        this.messageLogIndex = index;
        EditText editTextField = settingsUiUi.field(settingsText.get("message_log_search", new Object[0]), 200, true);
        editTextField.setTag("message_log_search");
        editTextField.setImeOptions(16777222);
        editTextField.setBackground(messageLogLookLook.pill(settingsUiUi, messageLogLookLook.raised, 2));
        Drawable drawableIcon = SettingsIcons.icon(this.page, "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAACuklEQVR4AezcAUTdQRgA8B+hYQMAMNjbNvDQkMAjmBqAgIgoBADYVgC0IMoGEIACAC0oIigAoEUI6gGiVfoPAmbuevXevf/r+/EBxXf3cfd/d3cn9EgIIYQQQgghhBBCaGAea9jGCc5Q3ccZTrCNNcyjITxKEys4RdVhnGIFTdnCJPZRPXHsY9J/hREcoOpyHGAEgDCMVdyi6lHcYhXDxOR6hKpQHKHhmRpDG1XhaGPMM/MJl6j6JC7xyTMx1mHnt7GBGbTwBi/v4w1amMEG2h0WYcyAa3TQOZtoYUi+IbSw2UGRGwbU8AMn3F2MerxR7D5wYh42gFYzO+AGC57eAm4yc1g1YEZwmzkEjOue8cwh8BYjBshBZue/033vMotwYEBMZA4743pnPHM4mlB3mQtrC3pvIXMBr9aaWV87hWR+HTXV2EqicXcYVc4o7hI5rqit9GbKlvK20ps69dRAlYiW8loZeTbU0FyiURcYUt4QLhK5zqmh9USjNvSPjUSu62poJ9Goaf1jOpHrjho6rsH4nzsPHKuh80Sj3uofbxO5nquhq0SjXukfrxK5XikqCvBHUTEEtWMSjkk4PkPLiR9iPxUVSxGziorFuPeKieXok9iQiQ2Z2JIsIzbldxUVx1I+KyYOZu0pKo4mflRMHM5dVkwcTz/EC8XEBY3XiogrShWuMQVxSa9/YknXxTXV68TfLOqKuKh9iNeYQtW7IsRTBTdYxguAzP/75tHisY49fPSvqrtFiOdqdhPP1VTy46ss8WDTCb6jKW2p8yLEk2Xn+I1f+IFZfPBwi6jywxd/26MDEwBhGACCWdq2qu7uDBEhEu5G+Cfv/xO4kxOO6MgEruSEPTChozM5YQUmdHQkJ8zAhI725IQRHZnASk7Y4nOs+gHM+vjM+viM+viM+vhsb+IDAAAAAPAAAZhSG5SrhtMAAAAASUVORK5CYII=", messageLogLookLook.muted);
        drawableIcon.setBounds(0, 0, settingsUiUi.dp(MESSAGE_LOG_PAGE), settingsUiUi.dp(MESSAGE_LOG_PAGE));
        editTextField.setCompoundDrawablesRelative(drawableIcon, null, null, null);
        editTextField.setCompoundDrawablePadding(settingsUiUi.dp(ENTRY_GAP));
        editTextField.setPaddingRelative(settingsUiUi.dp(14), settingsUiUi.dp(12), settingsUiUi.dp(16), settingsUiUi.dp(12));
        editTextField.setText(this.messageLogQuery);
        editTextField.addTextChangedListener(new TextWatcher() { // from class: app.hushmessenger.extension.MessageLogSheet.2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                MessageLogSheet.this.messageLogQuery = editable.toString();
                MessageLogSheet.this.showMessageLogResults();
            }
        });
        settingsUiUi.add(linearLayout, editTextField, 12);
        LinearLayout linearLayoutRow = settingsUiUi.row();
        linearLayoutRow.setGravity(16);
        this.messageLogKinds = settingsUiUi.row();
        this.messageLogKinds.setTag("message_log_kinds");
        linearLayoutRow.addView(this.messageLogKinds, new LinearLayout.LayoutParams(-2, -2));
        showMessageLogKinds();
        final Button buttonMessageLogChip = messageLogChip(settingsText.get(this.messageLogByChat ? "message_log_by_date" : "message_log_by_chat", new Object[0]), false);
        buttonMessageLogChip.setTag("message_log_by_chat");
        buttonMessageLogChip.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m181lambda$16$apphushmessengerextensionMessageLogSheet(buttonMessageLogChip, settingsText, view);
            }
        });
        linearLayoutRow.addView(buttonMessageLogChip, chipParams(settingsUiUi, true));
        if (index.hasUnsent) {
            final Button buttonMessageLogChip2 = messageLogChip(settingsText.get(this.messageLogUnsentOnly ? "message_log_show_all" : "message_log_unsent_only", new Object[0]), false);
            buttonMessageLogChip2.setTag("message_log_unsent_only");
            buttonMessageLogChip2.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda51
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m182lambda$17$apphushmessengerextensionMessageLogSheet(buttonMessageLogChip2, settingsText, view);
                }
            });
            linearLayoutRow.addView(buttonMessageLogChip2, chipParams(settingsUiUi, true));
        }
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this.page);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.addView(linearLayoutRow, new FrameLayout.LayoutParams(-2, -2));
        settingsUiUi.add(linearLayout, horizontalScrollView, 4);
        LinearLayout linearLayoutRow2 = settingsUiUi.row();
        this.messageLogSaveText = messageLogChip(settingsText.get("message_log_save_text", new Object[0]), false);
        this.messageLogSaveText.setTag("message_log_save_text");
        this.messageLogSaveText.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda52
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m183lambda$18$apphushmessengerextensionMessageLogSheet(view);
            }
        });
        linearLayoutRow2.addView(this.messageLogSaveText, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.messageLogSaveCsv = messageLogChip(settingsText.get("message_log_save_csv", new Object[0]), false);
        this.messageLogSaveCsv.setTag("message_log_save_csv");
        this.messageLogSaveCsv.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda53
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m184lambda$19$apphushmessengerextensionMessageLogSheet(view);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(settingsUiUi.dp(ENTRY_GAP));
        linearLayoutRow2.addView(this.messageLogSaveCsv, layoutParams);
        settingsUiUi.add(linearLayout, linearLayoutRow2, 0);
        settingsUiUi.add(linearLayout, settingsUiUi.text(settingsText.get("message_log_save_help", new Object[0]), 13, settingsUiUi.muted, false), 2);
        this.messageLogResults = settingsUiUi.column();
        this.messageLogResults.setTag("message_log_results");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = settingsUiUi.dp(ENTRY_GAP);
        linearLayout.addView(this.messageLogResults, layoutParams2);
    }

    /* JADX INFO: renamed from: lambda$16$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m181lambda$16$apphushmessengerextensionMessageLogSheet(Button button, SettingsText settingsText, View view) {
        this.messageLogByChat = !this.messageLogByChat;
        this.messageLogThread = null;
        button.setText(settingsText.get(this.messageLogByChat ? "message_log_by_date" : "message_log_by_chat", new Object[0]));
        showMessageLogResults();
    }

    /* JADX INFO: renamed from: lambda$17$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m182lambda$17$apphushmessengerextensionMessageLogSheet(Button button, SettingsText settingsText, View view) {
        this.messageLogUnsentOnly = !this.messageLogUnsentOnly;
        button.setText(settingsText.get(this.messageLogUnsentOnly ? "message_log_show_all" : "message_log_unsent_only", new Object[0]));
        showMessageLogResults();
    }

    /* JADX INFO: renamed from: lambda$18$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m183lambda$18$apphushmessengerextensionMessageLogSheet(View view) {
        pickSaveFile(1);
    }

    /* JADX INFO: renamed from: lambda$19$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m184lambda$19$apphushmessengerextensionMessageLogSheet(View view) {
        pickSaveFile(2);
    }

    private Button messageLogChip(String str, boolean z) {
        SettingsUi settingsUiUi = ui();
        MessageLogLook messageLogLookLook = look();
        Button button = settingsUiUi.button(str);
        button.setTextSize(14.0f);
        button.setSingleLine(true);
        button.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{(messageLogLookLook.muted & 16777215) | (-1728053248), z ? messageLogLookLook.pickedText : messageLogLookLook.text}));
        button.setBackground(messageLogLookLook.pill(settingsUiUi, z ? messageLogLookLook.picked : messageLogLookLook.raised, 6));
        button.setPadding(settingsUiUi.dp(16), 0, settingsUiUi.dp(16), 0);
        button.setMinWidth(settingsUiUi.dp(48));
        button.setMinimumWidth(settingsUiUi.dp(48));
        button.setSelected(z);
        return button;
    }

    private static LinearLayout.LayoutParams chipParams(SettingsUi settingsUi, boolean z) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (z) {
            layoutParams.setMarginStart(settingsUi.dp(ENTRY_GAP));
        }
        return layoutParams;
    }

    private void showMessageLogKinds() {
        LinearLayout linearLayout = this.messageLogKinds;
        if (linearLayout == null) {
            return;
        }
        SettingsUi settingsUiUi = ui();
        linearLayout.removeAllViews();
        final int i = 0;
        while (i < KINDS.length) {
            boolean z = true;
            Button buttonMessageLogChip = messageLogChip(this.page.text.get(KINDS[i], new Object[0]), i == this.messageLogKind);
            buttonMessageLogChip.setTag(KINDS[i]);
            buttonMessageLogChip.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m186lambda$20$apphushmessengerextensionMessageLogSheet(i, view);
                }
            });
            if (i <= 0) {
                z = false;
            }
            linearLayout.addView(buttonMessageLogChip, chipParams(settingsUiUi, z));
            i++;
        }
    }

    /* JADX INFO: renamed from: lambda$20$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m186lambda$20$apphushmessengerextensionMessageLogSheet(int i, View view) {
        if (this.messageLogKind == i) {
            return;
        }
        this.messageLogKind = i;
        this.messageLogThread = null;
        showMessageLogKinds();
        showMessageLogResults();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMessageLogResults() {
        LinearLayout linearLayout = this.messageLogResults;
        MessageLogSearch.Index index = this.messageLogIndex;
        if (linearLayout == null || index == null) {
            return;
        }
        SettingsUi settingsUiUi = ui();
        SettingsText settingsText = this.page.text;
        long j = this.messageLogGeneration + 1;
        this.messageLogGeneration = j;
        this.messageLogMore = null;
        View viewFindViewWithTag = linearLayout.getRootView().findViewWithTag("dialog_hint");
        if (viewFindViewWithTag instanceof TextView) {
            ((TextView) viewFindViewWithTag).setText(settingsText.get(messageLogHint(), new Object[0]));
        }
        linearLayout.removeAllViews();
        List<MessageLog.Entry> listFind = index.find(this.messageLogQuery, this.messageLogThread, this.messageLogUnsentOnly && index.hasUnsent, this.messageLogKind);
        this.messageLogSaveText.setEnabled(!listFind.isEmpty());
        this.messageLogSaveCsv.setEnabled(!listFind.isEmpty());
        if (this.messageLogThread != null) {
            Button buttonMessageLogChip = messageLogChip(settingsText.get("message_log_all_chats", new Object[0]), false);
            buttonMessageLogChip.setTag("message_log_all_chats");
            buttonMessageLogChip.setTextColor(look().link);
            Drawable drawableIcon = SettingsIcons.icon(this.page, "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAAAuUlEQVR42u3VSw7BYBhG4W+MNRrbRUWEVbnbV7UMxFhJ3+Y57wbOSf5LFQAAAAD8hqbW2fptt022fr9ttn6/XbZ+v322fr9Vtv69FvTp06dPnz59+vTp06dPnz59+gPp/2Ph+m26fpuuL2ACR2gCl3gCz+gEPjIJ4064SRhBwrXmEiR8n3CRIEHCc2cJI0g41UyCBAndjhIkDJFwyE9YViUnNBVGk63/mRCp/06I1X8lROsDAAAAGDMP5dIlT2gEqj8AAAAASUVORK5CYII=", look().link);
            drawableIcon.setBounds(0, 0, settingsUiUi.dp(18), settingsUiUi.dp(18));
            drawableIcon.setAutoMirrored(true);
            buttonMessageLogChip.setCompoundDrawablesRelative(drawableIcon, null, null, null);
            buttonMessageLogChip.setCompoundDrawablePadding(settingsUiUi.dp(4));
            buttonMessageLogChip.setPaddingRelative(settingsUiUi.dp(10), 0, settingsUiUi.dp(16), 0);
            buttonMessageLogChip.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda42
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m187lambda$21$apphushmessengerextensionMessageLogSheet(view);
                }
            });
            linearLayout.addView(buttonMessageLogChip, new LinearLayout.LayoutParams(-2, -2));
            if (!this.messageLogThread.isEmpty()) {
                addMessageLogChatTop(linearLayout, index, this.messageLogThread, listFind.size());
                addMessageLogRename(linearLayout, index, this.messageLogThread);
            }
        }
        if (listFind.isEmpty()) {
            TextView textViewText = settingsUiUi.text(settingsText.get("message_log_no_match", new Object[0]), 14, settingsUiUi.muted, false);
            textViewText.setTag("message_log_no_match");
            textViewText.setAccessibilityLiveRegion(1);
            settingsUiUi.add(linearLayout, textViewText, 12);
            return;
        }
        if (!this.messageLogByChat || this.messageLogThread != null) {
            m192lambda$28$apphushmessengerextensionMessageLogSheet(linearLayout, j, listFind, 0, new Function() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda44
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.f$0.messageLogEntry((MessageLog.Entry) obj);
                }
            });
        } else {
            m192lambda$28$apphushmessengerextensionMessageLogSheet(linearLayout, j, MessageLogSearch.chats(listFind, index.names()), 0, new Function() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda43
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.f$0.messageLogChat((MessageLogSearch.Chat) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$21$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m187lambda$21$apphushmessengerextensionMessageLogSheet(View view) {
        openMessageLogChat(null);
    }

    private void addMessageLogRename(LinearLayout linearLayout, MessageLogSearch.Index index, final String str) {
        SettingsUi settingsUiUi = ui();
        MessageLogLook messageLogLookLook = look();
        SettingsText settingsText = this.page.text;
        LinearLayout linearLayoutRow = settingsUiUi.row();
        linearLayoutRow.setGravity(16);
        final EditText editTextField = settingsUiUi.field(settingsText.get("message_log_rename_hint", new Object[0]), 200, true);
        editTextField.setTag("message_log_rename");
        editTextField.setImeOptions(16777222);
        editTextField.setBackground(messageLogLookLook.pill(settingsUiUi, messageLogLookLook.raised, 2));
        editTextField.setPaddingRelative(settingsUiUi.dp(16), settingsUiUi.dp(12), settingsUiUi.dp(16), settingsUiUi.dp(12));
        editTextField.setText(index.picked(str));
        linearLayoutRow.addView(editTextField, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final Button buttonMessageLogChip = messageLogChip(settingsText.get("message_log_rename_save", new Object[0]), false);
        buttonMessageLogChip.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{(messageLogLookLook.muted & 16777215) | (-1728053248), messageLogLookLook.link}));
        buttonMessageLogChip.setTag("message_log_rename_save");
        buttonMessageLogChip.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda54
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m188lambda$24$apphushmessengerextensionMessageLogSheet(str, editTextField, buttonMessageLogChip, view);
            }
        });
        editTextField.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda55
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.f$0.m189lambda$25$apphushmessengerextensionMessageLogSheet(str, editTextField, buttonMessageLogChip, textView, i, keyEvent);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(settingsUiUi.dp(ENTRY_GAP));
        linearLayoutRow.addView(buttonMessageLogChip, layoutParams);
        settingsUiUi.add(linearLayout, linearLayoutRow, ENTRY_GAP);
    }

    /* JADX INFO: renamed from: lambda$24$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m188lambda$24$apphushmessengerextensionMessageLogSheet(String str, EditText editText, Button button, View view) {
        renameMessageLogChat(str, editText, button);
    }

    /* JADX INFO: renamed from: lambda$25$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ boolean m189lambda$25$apphushmessengerextensionMessageLogSheet(String str, EditText editText, Button button, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        renameMessageLogChat(str, editText, button);
        return true;
    }

    private void addMessageLogChatTop(LinearLayout linearLayout, MessageLogSearch.Index index, String str, int i) {
        SettingsUi settingsUiUi = ui();
        MessageLogLook messageLogLookLook = look();
        SettingsText settingsText = this.page.text;
        LinearLayout linearLayoutColumn = settingsUiUi.column();
        linearLayoutColumn.setGravity(1);
        linearLayoutColumn.setTag("message_log_chat_top");
        linearLayoutColumn.addView(messageLogFaceView(MessageLogFaces.chatName(str), !ChatNotifications.oneToOne(str), MESSAGE_LOG_FACES));
        String strChatName = index.chatName(str);
        if (strChatName.isEmpty()) {
            strChatName = settingsText.get("message_log_unknown_thread", new Object[0]);
        }
        TextView textViewText = settingsUiUi.text(strChatName, 18, messageLogLookLook.text, true);
        textViewText.setGravity(1);
        textViewText.setTextDirection(1);
        textViewText.setAccessibilityHeading(true);
        settingsUiUi.add(linearLayoutColumn, textViewText, ENTRY_GAP);
        TextView textViewText2 = settingsUiUi.text(settingsText.get("message_log_chat_count", String.valueOf(i)), 13, messageLogLookLook.muted, false);
        textViewText2.setGravity(1);
        settingsUiUi.add(linearLayoutColumn, textViewText2, 4);
        settingsUiUi.add(linearLayout, linearLayoutColumn, ENTRY_GAP);
    }

    private void renameMessageLogChat(final String str, EditText editText, final Button button) {
        if (button.isEnabled()) {
            final String strCleanName = MessageLog.cleanName(editText.getText().toString());
            button.setEnabled(false);
            InputMethodManager inputMethodManager = (InputMethodManager) this.page.getSystemService(InputMethodManager.class);
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
            }
            MESSAGE_LOG_WORK.execute(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m190lambda$26$apphushmessengerextensionMessageLogSheet(str, strCleanName, button);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$26$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m190lambda$26$apphushmessengerextensionMessageLogSheet(final String str, final String str2, final Button button) {
        final boolean zRename = MessageLog.rename(str, str2);
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m191lambda$27$apphushmessengerextensionMessageLogSheet(zRename, str2, str, button);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$27$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m191lambda$27$apphushmessengerextensionMessageLogSheet(boolean z, String str, String str2, Button button) {
        String str3;
        if (this.page.isFinishing() || this.page.isDestroyed()) {
            return;
        }
        SettingsActivity settingsActivity = this.page;
        SettingsText settingsText = this.page.text;
        if (z) {
            str3 = str.isEmpty() ? "message_log_rename_removed" : "message_log_renamed";
        } else {
            str3 = "message_log_rename_failed";
        }
        settingsActivity.feedback(settingsText.get(str3, new Object[0]), 0);
        MessageLogSearch.Index index = this.messageLogIndex;
        if (!z || index == null || !str2.equals(this.messageLogThread)) {
            button.setEnabled(true);
        } else {
            index.rename(str2, str);
            showMessageLogResults();
        }
    }

    private String messageLogHint() {
        return (this.messageLogByChat && this.messageLogThread == null) ? "message_log_hint_by_chat" : "message_log_hint";
    }

    private void openMessageLogChat(String str) {
        this.messageLogThread = str;
        showMessageLogResults();
        if (this.messageLogScroll != null) {
            this.messageLogScroll.scrollTo(0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showMessageLogPage, reason: merged with bridge method [inline-methods] */
    public <T> void m192lambda$28$apphushmessengerextensionMessageLogSheet(final LinearLayout linearLayout, final long j, final List<T> list, int i, final Function<T, View> function) {
        this.messageLogMore = null;
        if (this.messageLogResults != linearLayout || j != this.messageLogGeneration) {
            return;
        }
        final int iMin = Math.min(list.size(), i + MESSAGE_LOG_PAGE);
        for (int i2 = i; i2 < iMin; i2++) {
            linearLayout.addView(function.apply(list.get(i2)));
        }
        if (iMin < list.size()) {
            this.messageLogMore = new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda49
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m192lambda$28$apphushmessengerextensionMessageLogSheet(linearLayout, j, list, iMin, function);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moreMessageLogIfNear() {
        final ScrollView scrollView = this.messageLogScroll;
        final Runnable runnable = this.messageLogMore;
        if (scrollView == null || runnable == null || scrollView.getChildCount() == 0) {
            return;
        }
        View childAt = scrollView.getChildAt(0);
        int height = scrollView.getHeight();
        if (height == 0 || childAt.isLayoutRequested() || childAt.getBottom() - (scrollView.getScrollY() + height) >= height) {
            return;
        }
        scrollView.post(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m193lambda$29$apphushmessengerextensionMessageLogSheet(runnable, scrollView);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$29$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m193lambda$29$apphushmessengerextensionMessageLogSheet(Runnable runnable, ScrollView scrollView) {
        if (this.messageLogMore == runnable && scrollView.isAttachedToWindow()) {
            runnable.run();
        }
    }

    private void removeSetAsideLog() {
        new Thread(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m195lambda$30$apphushmessengerextensionMessageLogSheet();
            }
        }, "MessengerLMMessageLogView").start();
    }

    /* JADX INFO: renamed from: lambda$30$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m195lambda$30$apphushmessengerextensionMessageLogSheet() {
        final boolean zRemoveSetAside = MessageLog.removeSetAside();
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda36
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m196lambda$31$apphushmessengerextensionMessageLogSheet(zRemoveSetAside);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$31$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m196lambda$31$apphushmessengerextensionMessageLogSheet(boolean z) {
        if (this.page.isFinishing() || this.page.isDestroyed()) {
            return;
        }
        if (!z) {
            this.page.feedback(this.page.text.get("message_log_set_aside_failed", new Object[0]), 1);
        }
        loadMessageLog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View messageLogEntry(final MessageLog.Entry entry) {
        boolean z;
        String str;
        SettingsUi settingsUiUi = ui();
        MessageLogLook messageLogLookLook = look();
        SettingsText settingsText = this.page.text;
        LinearLayout linearLayoutColumn = settingsUiUi.column();
        boolean z2 = this.messageLogThread == null && !entry.thread.isEmpty();
        int iDp = settingsUiUi.dp(40);
        String strMessageLogWho = messageLogWho(entry);
        TextView textViewText = settingsUiUi.text(strMessageLogWho + "  ·  " + this.page.formatSince(entry.time, "message_log_now", "message_log_ago"), 12, messageLogLookLook.muted, true);
        textViewText.setContentDescription(strMessageLogWho + ". " + DateFormat.getDateFormat(this.page).format(new Date(entry.time)) + ", " + DateFormat.getTimeFormat(this.page).format(new Date(entry.time)));
        textViewText.setPaddingRelative(settingsUiUi.dp(12), 0, settingsUiUi.dp(12), 0);
        if (z2) {
            textViewText.setTag("message_log_open_chat");
            textViewText.setTextColor(messageLogLookLook.link);
            textViewText.setMinHeight(settingsUiUi.dp(48));
            textViewText.setGravity(16);
            textViewText.setBackground(settingsUiUi.interactive(0, 0, ENTRY_GAP));
            textViewText.setFocusable(true);
            textViewText.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m197lambda$32$apphushmessengerextensionMessageLogSheet(entry, view);
                }
            });
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(iDp);
        linearLayoutColumn.addView(textViewText, layoutParams);
        if (entry.unsent) {
            TextView textViewText2 = settingsUiUi.text(settingsText.get("message_log_unsent", new Object[0]), 12, messageLogLookLook.link, true);
            textViewText2.setTag("message_log_unsent_badge");
            textViewText2.setPaddingRelative(settingsUiUi.dp(12), 0, 0, 0);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMarginStart(iDp);
            layoutParams2.topMargin = settingsUiUi.dp(2);
            linearLayoutColumn.addView(textViewText2, layoutParams2);
        }
        LinearLayout linearLayoutRow = settingsUiUi.row();
        linearLayoutRow.setGravity(80);
        boolean zDirect = MessageLogSearch.direct(entry);
        String strSenderName = null;
        if (!entry.thread.isEmpty()) {
            if (zDirect) {
                strSenderName = MessageLogFaces.chatName(entry.thread);
            } else if (!entry.sender.isEmpty()) {
                strSenderName = MessageLogFaces.senderName(entry.thread, entry.sender);
            }
        }
        linearLayoutRow.addView(messageLogFaceView(strSenderName, false, ENTRY_FACE));
        LinearLayout linearLayoutColumn2 = settingsUiUi.column();
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams3.setMarginStart(settingsUiUi.dp(ENTRY_GAP));
        layoutParams3.setMarginEnd(settingsUiUi.dp(24));
        linearLayoutRow.addView(linearLayoutColumn2, layoutParams3);
        if (entry.text == null || entry.text.isEmpty()) {
            z = false;
            str = settingsText.get(entry.attachment ? "message_log_attachment" : "message_log_no_text", new Object[0]);
        } else {
            str = entry.text;
            z = false;
        }
        TextView textViewText3 = settingsUiUi.text(str, 15, messageLogLookLook.text, z);
        textViewText3.setTextDirection(1);
        textViewText3.setTextIsSelectable(true);
        textViewText3.setBackground(messageLogLookLook.bubble(settingsUiUi));
        textViewText3.setPadding(settingsUiUi.dp(12), settingsUiUi.dp(ENTRY_GAP), settingsUiUi.dp(12), settingsUiUi.dp(9));
        linearLayoutColumn2.addView(textViewText3, new LinearLayout.LayoutParams(-2, -2));
        if ("audio".equals(entry.mediaType)) {
            if (!entry.media.isEmpty()) {
                messageLogClipRow(linearLayoutColumn2, entry.media);
            }
        } else if ("video".equals(entry.mediaType)) {
            if (!entry.media.isEmpty()) {
                messageLogVideoRow(linearLayoutColumn2, entry.media);
            }
        } else if (!entry.media.isEmpty()) {
            ImageView imageView = new ImageView(this.page);
            imageView.setTag("message_log_photo");
            imageView.setContentDescription(settingsText.get("message_log_photo", new Object[0]));
            imageView.setAdjustViewBounds(true);
            imageView.setScaleType(ImageView.ScaleType.FIT_START);
            imageView.setMaxHeight(settingsUiUi.dp(280));
            imageView.setVisibility(ENTRY_GAP);
            final int iDp2 = settingsUiUi.dp(18);
            imageView.setOutlineProvider(new ViewOutlineProvider() { // from class: app.hushmessenger.extension.MessageLogSheet.3
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), iDp2);
                }
            });
            imageView.setClipToOutline(true);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.topMargin = settingsUiUi.dp(4);
            linearLayoutColumn2.addView(imageView, layoutParams4);
            TextView textViewText4 = settingsUiUi.text(settingsText.get("message_log_photo_missing", new Object[0]), 13, messageLogLookLook.muted, false);
            textViewText4.setTag("message_log_photo_missing");
            textViewText4.setVisibility(ENTRY_GAP);
            settingsUiUi.add(linearLayoutColumn2, textViewText4, 4);
            showMessageLogPicture(imageView, textViewText4, entry.media);
        }
        settingsUiUi.add(linearLayoutColumn, linearLayoutRow, 2);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = settingsUiUi.dp(12);
        linearLayoutColumn.setLayoutParams(layoutParams5);
        return linearLayoutColumn;
    }

    /* JADX INFO: renamed from: lambda$32$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m197lambda$32$apphushmessengerextensionMessageLogSheet(MessageLog.Entry entry, View view) {
        openMessageLogChat(entry.thread);
    }

    private String messageLogWho(MessageLog.Entry entry) {
        SettingsText settingsText = this.page.text;
        MessageLogSearch.Index index = this.messageLogIndex;
        String strGroupName = "";
        String strPicked = index == null ? "" : index.picked(entry.thread);
        if (MessageLogSearch.direct(entry)) {
            if (!strPicked.isEmpty()) {
                strGroupName = strPicked;
            } else if (!entry.sender.isEmpty()) {
                strGroupName = entry.sender;
            } else if (index != null) {
                strGroupName = index.chatName(entry.thread);
            }
            return strGroupName.isEmpty() ? settingsText.get("message_log_unknown_thread", new Object[0]) : strGroupName;
        }
        if (!strPicked.isEmpty()) {
            strGroupName = strPicked;
        } else if (!entry.chat.isEmpty()) {
            strGroupName = entry.chat;
        } else if (index != null) {
            strGroupName = index.groupName(entry.thread);
        }
        if (entry.sender.isEmpty()) {
            return strGroupName.isEmpty() ? settingsText.get("message_log_unknown_thread", new Object[0]) : strGroupName;
        }
        boolean zIsEmpty = strGroupName.isEmpty();
        String str = entry.sender;
        return zIsEmpty ? str : settingsText.get("message_log_in_group", str, strGroupName);
    }

    private void messageLogClipRow(LinearLayout linearLayout, final String str) {
        SettingsUi settingsUiUi = ui();
        final SettingsText settingsText = this.page.text;
        final Button buttonMessageLogPlay = messageLogPlay(settingsText.get(MessageLogClip.playing(str) ? "message_log_clip_stop" : "message_log_clip_play", new Object[0]));
        buttonMessageLogPlay.setTag("message_log_clip");
        linearLayout.addView(buttonMessageLogPlay, messageLogPlayParams(settingsUiUi));
        final TextView textViewText = settingsUiUi.text(settingsText.get("message_log_clip_missing", new Object[0]), 13, settingsUiUi.muted, false);
        textViewText.setTag("message_log_clip_missing");
        textViewText.setVisibility(ENTRY_GAP);
        settingsUiUi.add(linearLayout, textViewText, 4);
        final Context applicationContext = this.page.getApplicationContext();
        final LinearLayout linearLayout2 = this.messageLogResults;
        buttonMessageLogPlay.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m198lambda$33$apphushmessengerextensionMessageLogSheet(str, buttonMessageLogPlay, applicationContext, linearLayout2, settingsText, textViewText, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$33$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m198lambda$33$apphushmessengerextensionMessageLogSheet(final String str, final Button button, final Context context, final LinearLayout linearLayout, final SettingsText settingsText, final TextView textView, View view) {
        if (MessageLogClip.playing(str)) {
            MessageLogClip.stop();
        } else {
            button.setEnabled(false);
            MESSAGE_LOG_PICTURES.execute(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda56
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m199lambda$34$apphushmessengerextensionMessageLogSheet(context, str, linearLayout, button, settingsText, textView);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$34$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m199lambda$34$apphushmessengerextensionMessageLogSheet(Context context, String str, final LinearLayout linearLayout, final Button button, final SettingsText settingsText, final TextView textView) {
        final boolean zPlay = MessageLogClip.play(context, str, new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m200lambda$35$apphushmessengerextensionMessageLogSheet(linearLayout, button, settingsText);
            }
        });
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m202lambda$37$apphushmessengerextensionMessageLogSheet(linearLayout, button, settingsText, zPlay, textView);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$35$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m200lambda$35$apphushmessengerextensionMessageLogSheet(final LinearLayout linearLayout, final Button button, final SettingsText settingsText) {
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m201lambda$36$apphushmessengerextensionMessageLogSheet(linearLayout, button, settingsText);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$36$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m201lambda$36$apphushmessengerextensionMessageLogSheet(LinearLayout linearLayout, Button button, SettingsText settingsText) {
        if (this.messageLogResults != linearLayout || this.page.isFinishing() || this.page.isDestroyed()) {
            return;
        }
        button.setText(settingsText.get("message_log_clip_play", new Object[0]));
    }

    /* JADX INFO: renamed from: lambda$37$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m202lambda$37$apphushmessengerextensionMessageLogSheet(LinearLayout linearLayout, Button button, SettingsText settingsText, boolean z, TextView textView) {
        if (this.messageLogResults != linearLayout || this.page.isFinishing() || this.page.isDestroyed()) {
            return;
        }
        button.setEnabled(true);
        button.setText(settingsText.get(z ? "message_log_clip_stop" : "message_log_clip_play", new Object[0]));
        if (!z) {
            textView.setVisibility(0);
        }
    }

    private void messageLogVideoRow(LinearLayout linearLayout, final String str) {
        Button buttonMessageLogPlay = messageLogPlay(this.page.text.get("message_log_video_play", new Object[0]));
        buttonMessageLogPlay.setTag("message_log_video");
        linearLayout.addView(buttonMessageLogPlay, messageLogPlayParams(ui()));
        buttonMessageLogPlay.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m203lambda$38$apphushmessengerextensionMessageLogSheet(str, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$38$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m203lambda$38$apphushmessengerextensionMessageLogSheet(String str, View view) {
        showMessageLogVideo(str);
    }

    private Button messageLogPlay(String str) {
        Button buttonMessageLogChip = messageLogChip(str, false);
        buttonMessageLogChip.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{(look().muted & 16777215) | (-1728053248), look().link}));
        return buttonMessageLogChip;
    }

    private static LinearLayout.LayoutParams messageLogPlayParams(SettingsUi settingsUi) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = settingsUi.dp(2);
        return layoutParams;
    }

    private void showMessageLogVideo(final String str) {
        if (this.page.isFinishing() || this.page.isDestroyed() || this.messageLogVideoDialog != null) {
            return;
        }
        SettingsUi settingsUiUi = ui();
        SettingsText settingsText = this.page.text;
        SettingsDialog settingsDialog = new SettingsDialog(this.page, settingsUiUi, settingsText, settingsText.get("message_log_video_title", new Object[0]), settingsText.get("message_log_video_hint", new Object[0]));
        final Dialog dialog = settingsDialog.dialog;
        this.messageLogVideoDialog = dialog;
        if (Build.VERSION.SDK_INT < 33 && dialog.getWindow() != null) {
            dialog.getWindow().addFlags(8192);
        }
        final SurfaceView surfaceView = new SurfaceView(this.page);
        surfaceView.setTag("message_log_video_screen");
        settingsDialog.body.addView(surfaceView, new LinearLayout.LayoutParams(-1, settingsUiUi.dp(220)));
        final TextView textViewText = settingsUiUi.text(settingsText.get("message_log_video_missing", new Object[0]), 13, settingsUiUi.muted, false);
        textViewText.setTag("message_log_video_missing");
        textViewText.setVisibility(ENTRY_GAP);
        settingsUiUi.add(settingsDialog.body, textViewText, ENTRY_GAP);
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda32
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f$0.m204lambda$39$apphushmessengerextensionMessageLogSheet(dialogInterface);
            }
        });
        Button buttonPrimaryButton = settingsUiUi.primaryButton(settingsText.get("message_log_close", new Object[0]));
        buttonPrimaryButton.setTag("message_log_video_close");
        buttonPrimaryButton.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        settingsDialog.action(buttonPrimaryButton);
        surfaceView.getHolder().addCallback(new SurfaceHolder.Callback() { // from class: app.hushmessenger.extension.MessageLogSheet.4
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                MessageLogSheet.this.playMessageLogVideo(str, surfaceHolder.getSurface(), surfaceView, textViewText, dialog);
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                MessageLogClip.stop();
            }
        });
        settingsDialog.show();
    }

    /* JADX INFO: renamed from: lambda$39$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m204lambda$39$apphushmessengerextensionMessageLogSheet(DialogInterface dialogInterface) {
        MessageLogClip.stop();
        if (this.messageLogVideoDialog == dialogInterface) {
            this.messageLogVideoDialog = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playMessageLogVideo(final String str, final Surface surface, final SurfaceView surfaceView, final TextView textView, final Dialog dialog) {
        final Context applicationContext = this.page.getApplicationContext();
        MESSAGE_LOG_PICTURES.execute(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda34
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m206lambda$41$apphushmessengerextensionMessageLogSheet(applicationContext, str, surface, surfaceView, dialog, textView);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$41$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m206lambda$41$apphushmessengerextensionMessageLogSheet(Context context, String str, Surface surface, final SurfaceView surfaceView, final Dialog dialog, final TextView textView) {
        if (MessageLogClip.play(context, str, surface, new BiConsumer() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda46
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.f$0.m207lambda$42$apphushmessengerextensionMessageLogSheet(surfaceView, dialog, (Integer) obj, (Integer) obj2);
            }
        }, new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda47
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m208lambda$43$apphushmessengerextensionMessageLogSheet(dialog);
            }
        })) {
            return;
        }
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda48
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m211lambda$46$apphushmessengerextensionMessageLogSheet(dialog, surfaceView, textView);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$42$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m207lambda$42$apphushmessengerextensionMessageLogSheet(final SurfaceView surfaceView, final Dialog dialog, final Integer num, final Integer num2) {
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m209lambda$44$apphushmessengerextensionMessageLogSheet(surfaceView, dialog, num, num2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$44$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m209lambda$44$apphushmessengerextensionMessageLogSheet(SurfaceView surfaceView, Dialog dialog, Integer num, Integer num2) {
        fitMessageLogVideo(surfaceView, dialog, num.intValue(), num2.intValue());
    }

    /* JADX INFO: renamed from: lambda$43$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m208lambda$43$apphushmessengerextensionMessageLogSheet(final Dialog dialog) {
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m210lambda$45$apphushmessengerextensionMessageLogSheet(dialog);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$45$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m210lambda$45$apphushmessengerextensionMessageLogSheet(Dialog dialog) {
        if (this.messageLogVideoDialog == dialog) {
            dialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: lambda$46$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m211lambda$46$apphushmessengerextensionMessageLogSheet(Dialog dialog, SurfaceView surfaceView, TextView textView) {
        if (this.page.isFinishing() || this.page.isDestroyed() || this.messageLogVideoDialog != dialog) {
            return;
        }
        surfaceView.setVisibility(ENTRY_GAP);
        textView.setVisibility(0);
    }

    private void fitMessageLogVideo(SurfaceView surfaceView, Dialog dialog, int i, int i2) {
        int width;
        if (this.messageLogVideoDialog != dialog || i <= 0 || i2 <= 0 || (width = surfaceView.getWidth()) <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = surfaceView.getLayoutParams();
        layoutParams.height = Math.max(1, (int) ((((long) width) * ((long) i2)) / ((long) i)));
        surfaceView.setLayoutParams(layoutParams);
    }

    private void showMessageLogPicture(final ImageView imageView, final TextView textView, final String str) {
        final Context applicationContext = this.page.getApplicationContext();
        final int i = this.page.getResources().getDisplayMetrics().widthPixels;
        final LinearLayout linearLayout = this.messageLogResults;
        MESSAGE_LOG_PICTURES.execute(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda45
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                this.f$0.m212lambda$47$apphushmessengerextensionMessageLogSheet(applicationContext, str, i, linearLayout, textView, imageView);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$47$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m212lambda$47$apphushmessengerextensionMessageLogSheet(Context context, String str, int i, final LinearLayout linearLayout, final TextView textView, final ImageView imageView) throws Exception {
        final Bitmap bitmapPicture;
        try {
            bitmapPicture = MessageLogMedia.picture(context, str, i);
        } catch (Exception e) {
            Settings.hookFailedPrivately("message_log", "Can't open a photo in the message log", e);
            bitmapPicture = null;
        }
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m213lambda$48$apphushmessengerextensionMessageLogSheet(linearLayout, bitmapPicture, textView, imageView);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$48$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m213lambda$48$apphushmessengerextensionMessageLogSheet(LinearLayout linearLayout, Bitmap bitmap, TextView textView, ImageView imageView) {
        if (this.messageLogResults != linearLayout || this.page.isFinishing() || this.page.isDestroyed()) {
            return;
        }
        if (bitmap == null) {
            textView.setVisibility(0);
        } else {
            imageView.setImageBitmap(bitmap);
            imageView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View messageLogChat(final MessageLogSearch.Chat chat) {
        String str;
        LinearLayout linearLayout;
        String str2;
        SettingsUi settingsUiUi = ui();
        MessageLogLook messageLogLookLook = look();
        SettingsText settingsText = this.page.text;
        LinearLayout linearLayoutRow = settingsUiUi.row();
        linearLayoutRow.setTag("message_log_chat");
        linearLayoutRow.setGravity(16);
        linearLayoutRow.setBackground(settingsUiUi.interactive(0, 0, 12));
        linearLayoutRow.setPadding(settingsUiUi.dp(ENTRY_GAP), settingsUiUi.dp(ENTRY_GAP), settingsUiUi.dp(ENTRY_GAP), settingsUiUi.dp(ENTRY_GAP));
        linearLayoutRow.setMinimumHeight(settingsUiUi.dp(72));
        boolean z = (chat.thread.isEmpty() || ChatNotifications.oneToOne(chat.thread)) ? false : true;
        linearLayoutRow.addView(messageLogFaceView(chat.thread.isEmpty() ? null : MessageLogFaces.chatName(chat.thread), z, 56));
        LinearLayout linearLayoutColumn = settingsUiUi.column();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(settingsUiUi.dp(12));
        linearLayoutRow.addView(linearLayoutColumn, layoutParams);
        LinearLayout linearLayoutRow2 = settingsUiUi.row();
        linearLayoutRow2.setGravity(16);
        String str3 = chat.name.isEmpty() ? settingsText.get("message_log_unknown_thread", new Object[0]) : chat.name;
        TextView textViewText = settingsUiUi.text(str3, 16, messageLogLookLook.text, true);
        textViewText.setSingleLine(true);
        textViewText.setEllipsize(TextUtils.TruncateAt.END);
        textViewText.setTextDirection(1);
        linearLayoutRow2.addView(textViewText, new LinearLayout.LayoutParams(0, -2, 1.0f));
        String since = this.page.formatSince(chat.latest, "message_log_now", "message_log_ago");
        TextView textViewText2 = settingsUiUi.text(since, 13, messageLogLookLook.muted, false);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginStart(settingsUiUi.dp(ENTRY_GAP));
        linearLayoutRow2.addView(textViewText2, layoutParams2);
        linearLayoutColumn.addView(linearLayoutRow2, new LinearLayout.LayoutParams(-1, -2));
        MessageLog.Entry entry = chat.newest;
        if (entry.text == null || entry.text.isEmpty()) {
            str = settingsText.get(entry.attachment ? "message_log_attachment" : "message_log_no_text", new Object[0]);
        } else {
            str = entry.text;
        }
        boolean z2 = (!z || entry.sender.isEmpty() || entry.sender.equals(chat.name)) ? false : true;
        LinearLayout linearLayoutRow3 = settingsUiUi.row();
        if (z2) {
            TextView textViewText3 = settingsUiUi.text(entry.sender + ": ", 14, messageLogLookLook.muted, false);
            textViewText3.setSingleLine(true);
            linearLayout = linearLayoutRow3;
            textViewText3.setEllipsize(TextUtils.TruncateAt.END);
            textViewText3.setMaxWidth(settingsUiUi.dp(120));
            linearLayout.addView(textViewText3, new LinearLayout.LayoutParams(-2, -2));
        } else {
            linearLayout = linearLayoutRow3;
        }
        TextView textViewText4 = settingsUiUi.text(str, 14, messageLogLookLook.muted, false);
        textViewText4.setSingleLine(true);
        textViewText4.setEllipsize(TextUtils.TruncateAt.END);
        textViewText4.setTextDirection(1);
        linearLayout.addView(textViewText4, new LinearLayout.LayoutParams(0, -2, 1.0f));
        settingsUiUi.add(linearLayoutColumn, linearLayout, 4);
        String str4 = settingsText.get("message_log_chat_count", String.valueOf(chat.count));
        if (z2) {
            str2 = entry.sender + ": ";
        } else {
            str2 = "";
        }
        linearLayoutRow.setContentDescription(str3 + ". " + str4 + ", " + since + ". " + str2 + str);
        linearLayoutRow.setFocusable(true);
        linearLayoutRow.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m214lambda$49$apphushmessengerextensionMessageLogSheet(chat, view);
            }
        });
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = settingsUiUi.dp(2);
        linearLayoutRow.setLayoutParams(layoutParams3);
        return linearLayoutRow;
    }

    /* JADX INFO: renamed from: lambda$49$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m214lambda$49$apphushmessengerextensionMessageLogSheet(MessageLogSearch.Chat chat, View view) {
        openMessageLogChat(chat.thread);
    }

    private View messageLogFaceView(String str, boolean z, int i) {
        SettingsUi settingsUiUi = ui();
        MessageLogFace messageLogFaceFace = look().face(z);
        View view = new View(this.page);
        view.setTag("message_log_face");
        view.setBackground(messageLogFaceFace);
        view.setImportantForAccessibility(2);
        view.setLayoutParams(new LinearLayout.LayoutParams(settingsUiUi.dp(i), settingsUiUi.dp(i)));
        if (str != null) {
            showMessageLogFace(messageLogFaceFace, str);
        }
        return view;
    }

    private void showMessageLogFace(MessageLogFace messageLogFace, final String str) {
        Bitmap bitmap = this.messageLogFaces.get(str);
        if (bitmap != null) {
            messageLogFace.setPicture(bitmap);
            return;
        }
        if (this.messageLogNoFace.contains(str)) {
            return;
        }
        List<MessageLogFace> list = this.messageLogFacesWaiting.get(str);
        if (list != null) {
            list.add(messageLogFace);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(messageLogFace);
        this.messageLogFacesWaiting.put(str, arrayList);
        final Context applicationContext = this.page.getApplicationContext();
        final long j = this.messageLogFaceGeneration;
        MESSAGE_LOG_PICTURES.execute(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda37
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                this.f$0.m216lambda$50$apphushmessengerextensionMessageLogSheet(applicationContext, str, j);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$50$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m216lambda$50$apphushmessengerextensionMessageLogSheet(Context context, final String str, final long j) throws Exception {
        final Bitmap bitmapPicture;
        try {
            bitmapPicture = MessageLogFaces.picture(context, str);
        } catch (MessageLog.Damaged e) {
            bitmapPicture = null;
        } catch (Exception e2) {
            e = e2;
            Settings.hookFailedPrivately("message_log", "Can't open a face in the message log", e);
            bitmapPicture = null;
        } catch (OutOfMemoryError e3) {
            e = e3;
            Settings.hookFailedPrivately("message_log", "Can't open a face in the message log", e);
            bitmapPicture = null;
        }
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m217lambda$51$apphushmessengerextensionMessageLogSheet(j, str, bitmapPicture);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$51$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m217lambda$51$apphushmessengerextensionMessageLogSheet(long j, String str, Bitmap bitmap) {
        if (j != this.messageLogFaceGeneration || this.page.isFinishing() || this.page.isDestroyed()) {
            return;
        }
        List<MessageLogFace> listRemove = this.messageLogFacesWaiting.remove(str);
        if (bitmap == null) {
            this.messageLogNoFace.add(str);
            return;
        }
        this.messageLogFaces.put(str, bitmap);
        if (listRemove != null) {
            Iterator<MessageLogFace> it = listRemove.iterator();
            while (it.hasNext()) {
                it.next().setPicture(bitmap);
            }
        }
    }

    private void forgetMessageLogFaces() {
        this.messageLogFaceGeneration++;
        this.messageLogFaces.clear();
        this.messageLogFacesWaiting.clear();
        this.messageLogNoFace.clear();
    }

    private void pickSaveFile(int i) {
        if (this.messageLogSaving != 0) {
            return;
        }
        this.messageLogSaving = i;
        try {
            this.page.startActivityForResult(new Intent("android.intent.action.CREATE_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType(MessageLogExport.mime(i)).putExtra("android.intent.extra.TITLE", MessageLogExport.fileName(i, System.currentTimeMillis())), 7105);
        } catch (ActivityNotFoundException | SecurityException e) {
            this.messageLogSaving = 0;
            this.page.feedback(this.page.text.get("message_log_save_failed", new Object[0]), 1);
        }
    }

    void saveResult(int i, Intent intent) {
        final int i2 = this.messageLogSaving;
        this.messageLogSaving = 0;
        if (i != -1 || i2 == 0 || intent == null || intent.getData() == null) {
            return;
        }
        final Uri data = intent.getData();
        if (!"content".equals(data.getScheme())) {
            this.page.feedback(this.page.text.get("message_log_save_failed", new Object[0]), 1);
            return;
        }
        final String str = this.messageLogQuery;
        final String str2 = this.messageLogThread;
        final boolean z = this.messageLogUnsentOnly;
        final int i3 = this.messageLogKind;
        final Context applicationContext = this.page.getApplicationContext();
        final MessageLogExport.Labels labels = new MessageLogExport.Labels(this.page.text);
        MESSAGE_LOG_WORK.execute(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda35
            @Override // java.lang.Runnable
            public final void run() throws PackageManager.NameNotFoundException {
                this.f$0.m218lambda$52$apphushmessengerextensionMessageLogSheet(applicationContext, data, i2, str, str2, z, i3, labels);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$52$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m218lambda$52$apphushmessengerextensionMessageLogSheet(Context context, Uri uri, int i, String str, String str2, boolean z, int i2, MessageLogExport.Labels labels) throws PackageManager.NameNotFoundException {
        final int iSave;
        try {
            iSave = MessageLogExport.save(context, uri, i, str, str2, z, i2, labels);
        } catch (IOException | RuntimeException e) {
            Settings.hookFailedPrivately("message_log", "Can't save the message log", e);
            iSave = -1;
        }
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m219lambda$53$apphushmessengerextensionMessageLogSheet(iSave);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$53$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m219lambda$53$apphushmessengerextensionMessageLogSheet(int i) {
        if (this.page.isFinishing() || this.page.isDestroyed()) {
            return;
        }
        this.page.feedback(i < 0 ? this.page.text.get("message_log_save_failed", new Object[0]) : this.page.text.get("message_log_saved", String.valueOf(i)), 1);
    }

    private void clearMessageLog() {
        if (this.messageLogClearJob == null || this.messageLogClearJob.finished) {
            this.messageLogClearJob = new MessageLogClearJob(this);
            loadMessageLog();
            this.messageLogClearJob.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void messageLogCleared(MessageLogClearJob messageLogClearJob) {
        if (messageLogClearJob != this.messageLogClearJob || this.page.isFinishing() || this.page.isDestroyed()) {
            return;
        }
        this.messageLogClearFailed = !messageLogClearJob.cleared;
        if (!messageLogClearJob.notified) {
            messageLogClearJob.notified = true;
            this.page.feedback(this.page.text.get(messageLogClearJob.cleared ? "message_log_cleared" : "message_log_clear_failed", new Object[0]), 1);
            final MessageLog.Cleared cleared = messageLogClearJob.removed;
            messageLogClearJob.removed = null;
            if (this.page.started && messageLogClearJob.undoable && messageLogClearJob.cleared && cleared != null && !cleared.removed.isEmpty()) {
                this.page.offerUndo(this.page.text.format("message_log_clear", new Object[0]), new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda21
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m220lambda$54$apphushmessengerextensionMessageLogSheet(cleared);
                    }
                });
                this.messageLogUndo = true;
            }
        }
        if (this.messageLogList != null) {
            loadMessageLog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: restoreMessageLog, reason: merged with bridge method [inline-methods] */
    public void m220lambda$54$apphushmessengerextensionMessageLogSheet(final MessageLog.Cleared cleared) {
        MESSAGE_LOG_WORK.execute(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda38
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m221lambda$55$apphushmessengerextensionMessageLogSheet(cleared);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$55$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m221lambda$55$apphushmessengerextensionMessageLogSheet(MessageLog.Cleared cleared) {
        final boolean zRestore = MessageLog.restore(cleared);
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m222lambda$56$apphushmessengerextensionMessageLogSheet(zRestore);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$56$app-hushmessenger-extension-MessageLogSheet, reason: not valid java name */
    /* synthetic */ void m222lambda$56$apphushmessengerextensionMessageLogSheet(boolean z) {
        if (this.page.isFinishing() || this.page.isDestroyed()) {
            return;
        }
        this.page.feedback(this.page.text.get(z ? "message_log_restored" : "message_log_restore_failed", new Object[0]), 1);
        if (this.messageLogList != null) {
            loadMessageLog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class MessageLogClearJob {
        boolean cleared;
        boolean finished;
        boolean notified;
        WeakReference<MessageLogSheet> owner;
        MessageLog.Cleared removed;
        boolean undoable = true;

        MessageLogClearJob(MessageLogSheet messageLogSheet) {
            this.owner = new WeakReference<>(messageLogSheet);
        }

        void start() {
            MessageLogSheet.MESSAGE_LOG_WORK.execute(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$MessageLogClearJob$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m226x347c7856();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-MessageLogSheet$MessageLogClearJob, reason: not valid java name */
        /* synthetic */ void m226x347c7856() {
            final MessageLog.Cleared clearedClearForUndo = MessageLog.clearForUndo();
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: app.hushmessenger.extension.MessageLogSheet$MessageLogClearJob$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m227xb2dd7c35(clearedClearForUndo);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-MessageLogSheet$MessageLogClearJob, reason: not valid java name */
        /* synthetic */ void m227xb2dd7c35(MessageLog.Cleared cleared) {
            this.cleared = cleared.cleared;
            this.removed = cleared;
            this.finished = true;
            MessageLogSheet messageLogSheet = this.owner.get();
            if (messageLogSheet != null) {
                messageLogSheet.messageLogCleared(this);
            }
        }
    }
}
