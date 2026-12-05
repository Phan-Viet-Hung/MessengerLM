package app.hushmessenger.extension;

import android.R;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class AutoReplySheet {
    private Button autoReplyAdd;
    private TextView autoReplyCount;
    private Dialog autoReplyDialog;
    private CheckBox autoReplyGroups;
    private LinearLayout autoReplyList;
    private String autoReplyPictureId;
    private Button autoReplySave;
    private ScrollView autoReplyScroll;
    private final SettingsActivity page;
    private Uri pendingAutoReplyPicture;
    private String pendingAutoReplyPictureId;
    private final WeakHashMap<View, String> autoReplyPictures = new WeakHashMap<>();
    private final WeakHashMap<View, String> autoReplyCardIds = new WeakHashMap<>();
    private final Map<View, AutoReplyPicture.Import> autoReplyPictureOps = new HashMap();
    private final Handler autoReplyDeadlines = new Handler(Looper.getMainLooper());
    private int autoReplyPictureFor = -1;
    private int pendingAutoReplyPictureFor = -1;

    AutoReplySheet(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void restorePick(Bundle bundle) {
        this.autoReplyPictureFor = bundle.getInt("picture_for", -1);
        this.autoReplyPictureId = bundle.getString("picture_for_id");
    }

    void destroy() {
        invalidateAutoReplyImports();
        if (this.autoReplyDialog != null) {
            this.autoReplyDialog.dismiss();
        }
    }

    void pictureResult(int i, Intent intent) {
        int i2 = this.autoReplyPictureFor;
        String str = this.autoReplyPictureId;
        this.autoReplyPictureFor = -1;
        this.autoReplyPictureId = null;
        if ((i2 < 0 && str == null) || i != -1 || intent == null || intent.getData() == null) {
            return;
        }
        Uri data = intent.getData();
        if (!"content".equals(data.getScheme())) {
            this.page.feedback(this.page.text.get("auto_reply_picture_failed", new Object[0]), 1);
        } else {
            if (this.autoReplyList == null) {
                this.pendingAutoReplyPicture = data;
                this.pendingAutoReplyPictureFor = i2;
                this.pendingAutoReplyPictureId = str;
                return;
            }
            copyAutoReplyPicture(data, i2, str);
        }
    }

    void addAutoReplyActions(LinearLayout linearLayout) {
        SettingsUi settingsUi = this.page.ui;
        SettingsText settingsText = this.page.text;
        LinearLayout linearLayoutRow = settingsUi.row();
        Button button = settingsUi.button(settingsText.get("auto_reply_edit", new Object[0]));
        button.setTag("auto_reply_edit");
        button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.AutoReplySheet$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m2lambda$0$apphushmessengerextensionAutoReplySheet(view);
            }
        });
        linearLayoutRow.addView(button);
        settingsUi.add(linearLayout, linearLayoutRow, 8);
    }

    /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-AutoReplySheet, reason: not valid java name */
    /* synthetic */ void m2lambda$0$apphushmessengerextensionAutoReplySheet(View view) {
        showAutoReplies();
    }

    private void showAutoReplies() {
        showAutoReplies(null);
    }

    void showAutoReplies(final Bundle bundle) {
        final SettingsUi settingsUi = this.page.ui;
        SettingsText settingsText = this.page.text;
        final SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences == null || this.page.isFinishing() || this.page.isDestroyed() || this.autoReplyDialog != null) {
            return;
        }
        final SettingsDialog settingsDialog = new SettingsDialog(this.page, settingsUi, settingsText, settingsText.get("auto_reply_title", new Object[0]), settingsText.get("auto_reply_hint", new Object[0]));
        final SettingsText settingsText2 = settingsText;
        final Dialog dialog = settingsDialog.dialog;
        this.autoReplyDialog = dialog;
        this.autoReplyScroll = settingsDialog.scroll;
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: app.hushmessenger.extension.AutoReplySheet$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f$0.m3lambda$1$apphushmessengerextensionAutoReplySheet(dialogInterface);
            }
        });
        if (!Settings.wouldUse("auto_reply")) {
            TextView textViewNotice = settingsUi.notice(settingsText2.get("auto_reply_off", new Object[0]), false);
            textViewNotice.setTag("auto_reply_off");
            settingsUi.add(settingsDialog.body, textViewNotice, 0);
        }
        LinearLayout linearLayoutRow = settingsUi.row();
        if (settingsUi.largeText) {
            linearLayoutRow.setOrientation(1);
        }
        this.autoReplyCount = settingsUi.text("", 13, settingsUi.muted, true);
        this.autoReplyCount.setTag("auto_reply_count");
        this.autoReplyCount.setAccessibilityLiveRegion(1);
        linearLayoutRow.addView(this.autoReplyCount, new LinearLayout.LayoutParams(settingsUi.largeText ? -1 : 0, -2, 1 ^ (settingsUi.largeText ? 1 : 0)));
        this.autoReplyAdd = settingsUi.button(settingsText2.get("auto_reply_add", new Object[0]));
        this.autoReplyAdd.setTag("auto_reply_add");
        linearLayoutRow.addView(this.autoReplyAdd, new LinearLayout.LayoutParams(settingsUi.largeText ? -1 : -2, -2));
        settingsUi.add(settingsDialog.body, linearLayoutRow, 12);
        final LinearLayout linearLayoutColumn = settingsUi.column();
        this.autoReplyList = linearLayoutColumn;
        settingsUi.add(settingsDialog.body, linearLayoutColumn, 0);
        ArrayList<String> stringArrayList = bundle == null ? null : bundle.getStringArrayList("words");
        ArrayList<String> stringArrayList2 = bundle == null ? null : bundle.getStringArrayList("replies");
        if (stringArrayList != null && stringArrayList2 != null) {
            ArrayList<String> stringArrayList3 = bundle.getStringArrayList("pictures");
            ArrayList<String> stringArrayList4 = bundle.getStringArrayList("card_ids");
            int i = 0;
            while (i < Math.min(20, Math.min(stringArrayList.size(), stringArrayList2.size()))) {
                View viewAutoReplyCard = autoReplyCard(linearLayoutColumn, new AutoReply.Rule("", "", (stringArrayList3 == null || i >= stringArrayList3.size()) ? null : stringArrayList3.get(i)));
                if (stringArrayList4 != null && i < stringArrayList4.size() && stringArrayList4.get(i) != null) {
                    this.autoReplyCardIds.put(viewAutoReplyCard, stringArrayList4.get(i));
                }
                ((EditText) viewAutoReplyCard.findViewWithTag("auto_reply_when")).setText(stringArrayList.get(i));
                ((EditText) viewAutoReplyCard.findViewWithTag("auto_reply_reply")).setText(stringArrayList2.get(i));
                linearLayoutColumn.addView(viewAutoReplyCard);
                i++;
                stringArrayList3 = stringArrayList3;
            }
        } else {
            Iterator<AutoReply.Rule> it = AutoReply.rules(sharedPreferences).iterator();
            while (it.hasNext()) {
                linearLayoutColumn.addView(autoReplyCard(linearLayoutColumn, it.next()));
                settingsText2 = settingsText2;
                sharedPreferences = sharedPreferences;
            }
            if (linearLayoutColumn.getChildCount() == 0) {
                linearLayoutColumn.addView(autoReplyCard(linearLayoutColumn, new AutoReply.Rule("", "")));
            }
        }
        final CheckBox checkBox = new CheckBox(this.page);
        this.autoReplyGroups = checkBox;
        checkBox.setTag("auto_reply_groups");
        checkBox.setText(settingsText2.get("auto_reply_groups", new Object[0]));
        checkBox.setTextSize(15.0f);
        checkBox.setTextColor(settingsUi.text);
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{settingsUi.accent, settingsUi.outline}));
        checkBox.setMinHeight(settingsUi.dp(48));
        checkBox.setPadding(settingsUi.dp(4), settingsUi.dp(8), settingsUi.dp(4), settingsUi.dp(8));
        checkBox.setBackground(settingsUi.interactive(0, 0, 8));
        checkBox.setChecked(bundle == null ? sharedPreferences.getBoolean("auto_reply_groups", false) : bundle.getBoolean("groups"));
        settingsUi.add(settingsDialog.body, checkBox, 12);
        this.autoReplyAdd.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.AutoReplySheet$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m8lambda$2$apphushmessengerextensionAutoReplySheet(linearLayoutColumn, view);
            }
        });
        Button button = settingsUi.button(settingsText2.get("auto_reply_cancel", new Object[0]));
        button.setTag("auto_reply_cancel");
        button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.AutoReplySheet$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m9lambda$4$apphushmessengerextensionAutoReplySheet(sharedPreferences, dialog, view);
            }
        });
        dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: app.hushmessenger.extension.AutoReplySheet$$ExternalSyntheticLambda11
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f$0.m10lambda$5$apphushmessengerextensionAutoReplySheet(sharedPreferences, dialogInterface);
            }
        });
        settingsDialog.action(button);
        Button buttonPrimaryButton = settingsUi.primaryButton(settingsText2.get("auto_reply_save", new Object[0]));
        this.autoReplySave = buttonPrimaryButton;
        buttonPrimaryButton.setTag("auto_reply_save");
        final SharedPreferences sharedPreferences2 = sharedPreferences;
        buttonPrimaryButton.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.AutoReplySheet$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m11lambda$6$apphushmessengerextensionAutoReplySheet(settingsText2, linearLayoutColumn, settingsUi, sharedPreferences2, checkBox, dialog, view);
            }
        });
        settingsDialog.action(buttonPrimaryButton);
        refreshReplyCount();
        settingsDialog.show();
        if (bundle != null) {
            settingsDialog.post(new Runnable() { // from class: app.hushmessenger.extension.AutoReplySheet$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    AutoReplySheet.lambda$7(bundle, linearLayoutColumn, settingsDialog);
                }
            });
        }
        if (this.pendingAutoReplyPicture != null) {
            Uri uri = this.pendingAutoReplyPicture;
            this.pendingAutoReplyPicture = null;
            copyAutoReplyPicture(uri, this.pendingAutoReplyPictureFor, this.pendingAutoReplyPictureId);
            this.pendingAutoReplyPictureId = null;
        }
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-AutoReplySheet, reason: not valid java name */
    /* synthetic */ void m3lambda$1$apphushmessengerextensionAutoReplySheet(DialogInterface dialogInterface) {
        if (this.autoReplyDialog != dialogInterface) {
            return;
        }
        invalidateAutoReplyImports();
        this.autoReplyDialog = null;
        this.autoReplyList = null;
        this.autoReplyGroups = null;
        this.autoReplyCount = null;
        this.autoReplyAdd = null;
        this.autoReplyScroll = null;
        this.autoReplySave = null;
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-AutoReplySheet, reason: not valid java name */
    /* synthetic */ void m8lambda$2$apphushmessengerextensionAutoReplySheet(LinearLayout linearLayout, View view) {
        if (linearLayout.getChildCount() >= 20) {
            return;
        }
        View viewAutoReplyCard = autoReplyCard(linearLayout, new AutoReply.Rule("", ""));
        linearLayout.addView(viewAutoReplyCard);
        refreshReplyCount();
        final View viewFindViewWithTag = viewAutoReplyCard.findViewWithTag("auto_reply_when");
        viewFindViewWithTag.requestFocus();
        viewFindViewWithTag.post(new Runnable() { // from class: app.hushmessenger.extension.AutoReplySheet$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                View view2 = viewFindViewWithTag;
                view2.requestRectangleOnScreen(new Rect(0, 0, view2.getWidth(), view2.getHeight()), false);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$4$app-hushmessenger-extension-AutoReplySheet, reason: not valid java name */
    /* synthetic */ void m9lambda$4$apphushmessengerextensionAutoReplySheet(SharedPreferences sharedPreferences, Dialog dialog, View view) {
        invalidateAutoReplyImports();
        pruneAutoReplyPictures(sharedPreferences);
        dialog.dismiss();
    }

    /* JADX INFO: renamed from: lambda$5$app-hushmessenger-extension-AutoReplySheet, reason: not valid java name */
    /* synthetic */ void m10lambda$5$apphushmessengerextensionAutoReplySheet(SharedPreferences sharedPreferences, DialogInterface dialogInterface) {
        invalidateAutoReplyImports();
        pruneAutoReplyPictures(sharedPreferences);
    }

    /* JADX INFO: renamed from: lambda$6$app-hushmessenger-extension-AutoReplySheet, reason: not valid java name */
    /* synthetic */ void m11lambda$6$apphushmessengerextensionAutoReplySheet(SettingsText settingsText, LinearLayout linearLayout, SettingsUi settingsUi, SharedPreferences sharedPreferences, CheckBox checkBox, Dialog dialog, View view) {
        if (!this.autoReplyPictureOps.isEmpty()) {
            this.page.feedback(settingsText.get("auto_reply_picture_copying", new Object[0]), 0);
            return;
        }
        ArrayList arrayList = new ArrayList();
        EditText editText = null;
        for (int i = 0; i < linearLayout.getChildCount(); i++) {
            View childAt = linearLayout.getChildAt(i);
            EditText editText2 = (EditText) childAt.findViewWithTag("auto_reply_when");
            EditText editText3 = (EditText) childAt.findViewWithTag("auto_reply_reply");
            AutoReply.Rule rule = new AutoReply.Rule(editText2.getText().toString(), editText3.getText().toString(), this.autoReplyPictures.get(childAt));
            boolean z = (rule.picture == null || childAt.findViewWithTag("auto_reply_picture_thumb") == null) ? false : true;
            if ((!rule.when.isEmpty() || z) && rule.reply.isEmpty()) {
                ((TextView) childAt.findViewWithTag("auto_reply_error")).setVisibility(0);
                editText3.setBackground(settingsUi.fieldBackground(true));
                if (Build.VERSION.SDK_INT >= 30) {
                    editText3.setStateDescription(settingsText.get("auto_reply_required", new Object[0]));
                }
                if (editText == null) {
                    editText = editText3;
                }
            }
            arrayList.add(rule);
        }
        if (editText != null) {
            editText.requestFocus();
            editText.requestRectangleOnScreen(new Rect(0, 0, editText.getWidth(), editText.getHeight()), false);
            editText.announceForAccessibility(settingsText.get("auto_reply_required", new Object[0]));
        } else {
            invalidateAutoReplyImports();
            int iSave = AutoReply.save(sharedPreferences, arrayList, checkBox.isChecked());
            pruneAutoReplyPictures(sharedPreferences);
            this.page.feedback(iSave == 0 ? settingsText.get("auto_reply_saved_none", new Object[0]) : settingsText.get("auto_reply_saved", Integer.valueOf(iSave)), 0);
            dialog.dismiss();
        }
    }

    static /* synthetic */ void lambda$7(Bundle bundle, LinearLayout linearLayout, SettingsDialog settingsDialog) {
        EditText editText;
        int i = bundle.getInt("focus_index", -1);
        String string = bundle.getString("focus_tag");
        if (i >= 0 && i < linearLayout.getChildCount() && string != null && (editText = (EditText) linearLayout.getChildAt(i).findViewWithTag(string)) != null) {
            editText.requestFocus();
            int length = editText.length();
            editText.setSelection(Math.max(0, Math.min(length, bundle.getInt("selection_start", length))), Math.max(0, Math.min(length, bundle.getInt("selection_end", length))));
        }
        settingsDialog.scroll.scrollTo(0, bundle.getInt("scroll"));
    }

    private void pruneAutoReplyPictures(SharedPreferences sharedPreferences) {
        HashSet hashSet = new HashSet();
        for (AutoReply.Rule rule : AutoReply.rules(sharedPreferences)) {
            if (rule.picture != null) {
                hashSet.add(rule.picture);
            }
        }
        try {
            AutoReplyPicture.prune(this.page.getApplicationContext(), hashSet);
        } catch (RuntimeException e) {
            Log.w("MessengerLM", "auto_reply: unused pictures weren't cleared", e);
        }
    }

    private void autoReplyPictureRow(final LinearLayout linearLayout, String str) {
        SettingsUi settingsUi = this.page.ui;
        SettingsText settingsText = this.page.text;
        settingsUi.add(linearLayout, settingsUi.text(settingsText.get("auto_reply_picture", new Object[0]), 14, settingsUi.text, true), 16);
        LinearLayout linearLayoutRow = settingsUi.row();
        linearLayoutRow.setGravity(16);
        ImageView imageView = new ImageView(this.page);
        imageView.setTag("auto_reply_picture_thumb");
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setContentDescription(settingsText.get("auto_reply_picture_thumb", new Object[0]));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(settingsUi.dp(56), settingsUi.dp(56));
        layoutParams.setMarginEnd(settingsUi.dp(12));
        linearLayoutRow.addView(imageView, layoutParams);
        TextView textViewText = settingsUi.text("", 13, settingsUi.muted, false);
        textViewText.setTag("auto_reply_picture_status");
        textViewText.setAccessibilityLiveRegion(1);
        linearLayoutRow.addView(textViewText, new LinearLayout.LayoutParams(0, -2, 1.0f));
        settingsUi.add(linearLayout, linearLayoutRow, 8);
        LinearLayout linearLayoutRow2 = settingsUi.row();
        if (settingsUi.largeText) {
            linearLayoutRow2.setOrientation(1);
        }
        linearLayoutRow2.setGravity(8388613);
        final Button button = settingsUi.button(settingsText.get("auto_reply_picture_pick", new Object[0]));
        button.setTag("auto_reply_picture_pick");
        button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.AutoReplySheet$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m12lambda$8$apphushmessengerextensionAutoReplySheet(linearLayout, view);
            }
        });
        linearLayoutRow2.addView(button);
        Button buttonDestructiveButton = settingsUi.destructiveButton(settingsText.get("auto_reply_picture_clear", new Object[0]));
        buttonDestructiveButton.setTag("auto_reply_picture_clear");
        buttonDestructiveButton.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.AutoReplySheet$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m13lambda$9$apphushmessengerextensionAutoReplySheet(linearLayout, button, view);
            }
        });
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        if (settingsUi.largeText) {
            layoutParams2.topMargin = settingsUi.dp(8);
        } else {
            layoutParams2.setMarginStart(settingsUi.dp(8));
        }
        linearLayoutRow2.addView(buttonDestructiveButton, layoutParams2);
        settingsUi.add(linearLayout, linearLayoutRow2, 8);
        setAutoReplyPicture(linearLayout, str);
    }

    /* JADX INFO: renamed from: lambda$8$app-hushmessenger-extension-AutoReplySheet, reason: not valid java name */
    /* synthetic */ void m12lambda$8$apphushmessengerextensionAutoReplySheet(LinearLayout linearLayout, View view) {
        pickAutoReplyPicture(linearLayout);
    }

    /* JADX INFO: renamed from: lambda$9$app-hushmessenger-extension-AutoReplySheet, reason: not valid java name */
    /* synthetic */ void m13lambda$9$apphushmessengerextensionAutoReplySheet(LinearLayout linearLayout, Button button, View view) {
        invalidateAutoReplyImport(linearLayout);
        setAutoReplyPicture(linearLayout, null);
        button.requestFocus();
    }

    private void setAutoReplyPicture(View view, String str) {
        String str2;
        SettingsUi settingsUi = this.page.ui;
        SettingsText settingsText = this.page.text;
        if (!AutoReplyPicture.validName(str)) {
            str = null;
        }
        this.autoReplyPictures.put(view, str);
        ImageView imageView = (ImageView) view.findViewWithTag("auto_reply_picture_thumb");
        if (imageView == null) {
            return;
        }
        Bitmap bitmapThumbnail = str != null ? AutoReplyPicture.thumbnail(this.page, str, settingsUi.dp(56)) : null;
        imageView.setImageBitmap(bitmapThumbnail);
        imageView.setVisibility(bitmapThumbnail == null ? 8 : 0);
        TextView textView = (TextView) view.findViewWithTag("auto_reply_picture_status");
        if (str == null) {
            str2 = "auto_reply_picture_none";
        } else {
            str2 = bitmapThumbnail == null ? "auto_reply_picture_missing" : "auto_reply_picture_set";
        }
        textView.setText(settingsText.get(str2, new Object[0]));
        ((Button) view.findViewWithTag("auto_reply_picture_pick")).setText(settingsText.get(str != null ? "auto_reply_picture_change" : "auto_reply_picture_pick", new Object[0]));
        view.findViewWithTag("auto_reply_picture_clear").setVisibility(str != null ? 0 : 8);
    }

    private void pickAutoReplyPicture(View view) {
        SettingsText settingsText = this.page.text;
        if (this.autoReplyList == null) {
            return;
        }
        invalidateAutoReplyImport(view);
        setAutoReplyPicture(view, this.autoReplyPictures.get(view));
        this.autoReplyPictureFor = this.autoReplyList.indexOfChild(view);
        this.autoReplyPictureId = this.autoReplyCardIds.get(view);
        try {
            this.page.startActivityForResult(new Intent("android.intent.action.OPEN_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType("image/*"), 7104);
        } catch (ActivityNotFoundException e) {
            this.autoReplyPictureFor = -1;
            this.autoReplyPictureId = null;
            this.page.feedback(settingsText.get("auto_reply_picture_no_picker", new Object[0]), 1);
        } catch (RuntimeException e2) {
            this.autoReplyPictureFor = -1;
            this.autoReplyPictureId = null;
            this.page.feedback(settingsText.get("auto_reply_picture_failed", new Object[0]), 1);
        }
    }

    private void copyAutoReplyPicture(final Uri uri, int i, String str) {
        SettingsText settingsText = this.page.text;
        if (str != null && this.autoReplyList != null) {
            i = 0;
            while (true) {
                if (i >= this.autoReplyList.getChildCount()) {
                    i = -1;
                    break;
                } else if (str.equals(this.autoReplyCardIds.get(this.autoReplyList.getChildAt(i)))) {
                    break;
                } else {
                    i++;
                }
            }
        }
        if (this.autoReplyList == null || i < 0) {
            return;
        }
        if (i >= this.autoReplyList.getChildCount()) {
            return;
        }
        final View childAt = this.autoReplyList.getChildAt(i);
        final AutoReplyPicture.Import r6 = new AutoReplyPicture.Import();
        cancelAutoReplyImport(this.autoReplyPictureOps.put(childAt, r6));
        updateAutoReplySave();
        TextView textView = (TextView) childAt.findViewWithTag("auto_reply_picture_status");
        if (textView != null) {
            textView.setText(settingsText.get("auto_reply_picture_copying", new Object[0]));
        }
        View viewFindViewWithTag = childAt.findViewWithTag("auto_reply_picture_clear");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setVisibility(0);
        }
        final Context applicationContext = this.page.getApplicationContext();
        Runnable runnable = new Runnable() { // from class: app.hushmessenger.extension.AutoReplySheet$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.m4lambda$10$apphushmessengerextensionAutoReplySheet(applicationContext, uri, r6, childAt);
            }
        };
        this.autoReplyDeadlines.postAtTime(new Runnable() { // from class: app.hushmessenger.extension.AutoReplySheet$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m6lambda$12$apphushmessengerextensionAutoReplySheet(childAt, r6);
            }
        }, r6, SystemClock.uptimeMillis() + 30000);
        try {
            AutoReplyPicture.submit(r6, runnable);
        } catch (RejectedExecutionException e) {
            m5lambda$11$apphushmessengerextensionAutoReplySheet(childAt, r6, null, AutoReplyPicture.Failure.Kind.TOO_SLOW);
        }
    }

    /* JADX INFO: renamed from: lambda$10$app-hushmessenger-extension-AutoReplySheet, reason: not valid java name */
    /* synthetic */ void m4lambda$10$apphushmessengerextensionAutoReplySheet(Context context, Uri uri, final AutoReplyPicture.Import r12, final View view) throws Throwable {
        final AutoReplyPicture.Failure.Kind kind;
        final String strCopy;
        try {
            strCopy = AutoReplyPicture.copy(context, uri, r12);
            kind = null;
        } catch (AutoReplyPicture.Failure e) {
            Log.w("MessengerLM", "auto_reply: the picked picture wasn't copied, " + e.getMessage());
            kind = e.kind;
            strCopy = null;
        } catch (IOException e2) {
            e = e2;
            Log.w("MessengerLM", "auto_reply: the picked picture couldn't be copied, " + e.getClass().getName());
            kind = AutoReplyPicture.Failure.Kind.UNREADABLE;
            strCopy = null;
        } catch (OutOfMemoryError e3) {
            e = e3;
            Log.w("MessengerLM", "auto_reply: the picked picture couldn't be copied, " + e.getClass().getName());
            kind = AutoReplyPicture.Failure.Kind.UNREADABLE;
            strCopy = null;
        } catch (RuntimeException e4) {
            e = e4;
            Log.w("MessengerLM", "auto_reply: the picked picture couldn't be copied, " + e.getClass().getName());
            kind = AutoReplyPicture.Failure.Kind.UNREADABLE;
            strCopy = null;
        }
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.AutoReplySheet$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m5lambda$11$apphushmessengerextensionAutoReplySheet(view, r12, strCopy, kind);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$12$app-hushmessenger-extension-AutoReplySheet, reason: not valid java name */
    /* synthetic */ void m6lambda$12$apphushmessengerextensionAutoReplySheet(View view, AutoReplyPicture.Import r4) {
        if (this.autoReplyPictureOps.get(view) != r4) {
            return;
        }
        r4.cancel();
        m5lambda$11$apphushmessengerextensionAutoReplySheet(view, r4, null, AutoReplyPicture.Failure.Kind.TOO_SLOW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: placeAutoReplyPicture, reason: merged with bridge method [inline-methods] */
    public void m5lambda$11$apphushmessengerextensionAutoReplySheet(View view, AutoReplyPicture.Import r4, String str, AutoReplyPicture.Failure.Kind kind) {
        String str2;
        SettingsText settingsText = this.page.text;
        this.autoReplyDeadlines.removeCallbacksAndMessages(r4);
        if (this.page.isFinishing() || this.page.isDestroyed() || this.autoReplyList == null || this.autoReplyList.indexOfChild(view) < 0 || this.autoReplyPictureOps.get(view) != r4) {
            discardAutoReplyPicture(str);
            return;
        }
        this.autoReplyPictureOps.remove(view);
        updateAutoReplySave();
        if (str == null) {
            SettingsActivity settingsActivity = this.page;
            if (kind == AutoReplyPicture.Failure.Kind.TOO_BIG) {
                str2 = "auto_reply_picture_too_big";
            } else {
                str2 = kind == AutoReplyPicture.Failure.Kind.TOO_SLOW ? "auto_reply_picture_too_slow" : "auto_reply_picture_failed";
            }
            settingsActivity.feedback(settingsText.get(str2, new Object[0]), 1);
        }
        if (str == null) {
            str = this.autoReplyPictures.get(view);
        }
        setAutoReplyPicture(view, str);
    }

    private void cancelAutoReplyImport(AutoReplyPicture.Import r2) {
        if (r2 == null) {
            return;
        }
        this.autoReplyDeadlines.removeCallbacksAndMessages(r2);
        r2.cancel();
    }

    private void updateAutoReplySave() {
        if (this.autoReplySave != null) {
            this.autoReplySave.setEnabled(this.autoReplyPictureOps.isEmpty());
        }
    }

    private void invalidateAutoReplyImport(View view) {
        cancelAutoReplyImport(this.autoReplyPictureOps.remove(view));
        if (this.autoReplyPictureId != null && this.autoReplyPictureId.equals(this.autoReplyCardIds.get(view))) {
            this.autoReplyPictureId = null;
            this.autoReplyPictureFor = -1;
        }
        updateAutoReplySave();
    }

    void invalidateAutoReplyImports() {
        Iterator<AutoReplyPicture.Import> it = this.autoReplyPictureOps.values().iterator();
        while (it.hasNext()) {
            cancelAutoReplyImport(it.next());
        }
        this.autoReplyPictureOps.clear();
        this.autoReplyPictureFor = -1;
        this.autoReplyPictureId = null;
        this.pendingAutoReplyPicture = null;
        this.pendingAutoReplyPictureId = null;
        updateAutoReplySave();
    }

    private void discardAutoReplyPicture(String str) {
        if (str == null || this.autoReplyPictures.containsValue(str)) {
            return;
        }
        if (Settings.preferences != null) {
            Iterator<AutoReply.Rule> it = AutoReply.rules(Settings.preferences).iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().picture)) {
                    return;
                }
            }
        }
        File fileFileFor = AutoReplyPicture.fileFor(this.page.getApplicationContext(), str);
        if (fileFileFor != null && fileFileFor.exists() && !fileFileFor.delete()) {
            Log.w("MessengerLM", "auto_reply: an unused picture couldn't be deleted");
        }
    }

    private void refreshReplyCount() {
        SettingsText settingsText = this.page.text;
        if (this.autoReplyList == null) {
            return;
        }
        int childCount = this.autoReplyList.getChildCount();
        this.autoReplyCount.setText(settingsText.get("auto_reply_count", settingsText.number(childCount), settingsText.number(20)));
        int i = 0;
        this.autoReplyAdd.setEnabled(childCount < 20);
        while (i < childCount) {
            View childAt = this.autoReplyList.getChildAt(i);
            i++;
            ((TextView) childAt.findViewWithTag("auto_reply_number")).setText(settingsText.get("auto_reply_number", settingsText.number(i)));
            childAt.findViewWithTag("auto_reply_remove").setContentDescription(settingsText.get("auto_reply_remove_number", settingsText.number(i)));
        }
    }

    private View autoReplyCard(final LinearLayout linearLayout, AutoReply.Rule rule) {
        final SettingsUi settingsUi = this.page.ui;
        SettingsText settingsText = this.page.text;
        final LinearLayout linearLayoutColumn = settingsUi.column();
        this.autoReplyCardIds.put(linearLayoutColumn, UUID.randomUUID().toString());
        linearLayoutColumn.setBackground(settingsUi.cardShape());
        linearLayoutColumn.setPadding(settingsUi.dp(16), settingsUi.dp(16), settingsUi.dp(16), settingsUi.dp(12));
        TextView textViewText = settingsUi.text("", 13, settingsUi.accent, true);
        textViewText.setTag("auto_reply_number");
        textViewText.setAccessibilityHeading(true);
        linearLayoutColumn.addView(textViewText);
        EditText editTextReplyField = replyField(linearLayoutColumn, "auto_reply_when", settingsText.get("auto_reply_when", new Object[0]), settingsText.get("auto_reply_when_hint", new Object[0]), rule.when, 200, true);
        settingsUi.add(linearLayoutColumn, settingsUi.text(settingsText.get("auto_reply_any", new Object[0]), 13, settingsUi.muted, false), 6);
        final EditText editTextReplyField2 = replyField(linearLayoutColumn, "auto_reply_reply", settingsText.get("auto_reply_reply", new Object[0]), settingsText.get("auto_reply_reply_hint", new Object[0]), rule.reply, 1000, false);
        final TextView textViewText2 = settingsUi.text(settingsText.get("auto_reply_required", new Object[0]), 13, settingsUi.error, false);
        textViewText2.setTag("auto_reply_error");
        textViewText2.setAccessibilityLiveRegion(1);
        textViewText2.setVisibility(8);
        settingsUi.add(linearLayoutColumn, textViewText2, 6);
        TextWatcher textWatcher = new TextWatcher() { // from class: app.hushmessenger.extension.AutoReplySheet.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (textViewText2.getVisibility() != 0) {
                    return;
                }
                textViewText2.setVisibility(8);
                editTextReplyField2.setBackground(settingsUi.fieldBackground(false));
                if (Build.VERSION.SDK_INT >= 30) {
                    editTextReplyField2.setStateDescription(null);
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }
        };
        editTextReplyField.addTextChangedListener(textWatcher);
        editTextReplyField2.addTextChangedListener(textWatcher);
        if (AutoReplyPicture.supported()) {
            autoReplyPictureRow(linearLayoutColumn, rule.picture);
        } else {
            setAutoReplyPicture(linearLayoutColumn, rule.picture);
        }
        LinearLayout linearLayoutRow = settingsUi.row();
        linearLayoutRow.setGravity(8388613);
        Button buttonDestructiveButton = settingsUi.destructiveButton(settingsText.get("auto_reply_remove", new Object[0]));
        buttonDestructiveButton.setTag("auto_reply_remove");
        buttonDestructiveButton.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.AutoReplySheet$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m7lambda$13$apphushmessengerextensionAutoReplySheet(linearLayout, linearLayoutColumn, view);
            }
        });
        linearLayoutRow.addView(buttonDestructiveButton);
        settingsUi.add(linearLayoutColumn, linearLayoutRow, 12);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = settingsUi.dp(12);
        linearLayoutColumn.setLayoutParams(layoutParams);
        return linearLayoutColumn;
    }

    /* JADX INFO: renamed from: lambda$13$app-hushmessenger-extension-AutoReplySheet, reason: not valid java name */
    /* synthetic */ void m7lambda$13$apphushmessengerextensionAutoReplySheet(LinearLayout linearLayout, LinearLayout linearLayout2, View view) {
        int iIndexOfChild = linearLayout.indexOfChild(linearLayout2);
        invalidateAutoReplyImport(linearLayout2);
        this.autoReplyPictures.remove(linearLayout2);
        this.autoReplyCardIds.remove(linearLayout2);
        linearLayout.removeView(linearLayout2);
        refreshReplyCount();
        if (linearLayout.getChildCount() != 0) {
            linearLayout.getChildAt(Math.min(iIndexOfChild, linearLayout.getChildCount() - 1)).findViewWithTag("auto_reply_when").requestFocus();
        } else {
            this.autoReplyAdd.requestFocus();
        }
    }

    private EditText replyField(LinearLayout linearLayout, String str, String str2, String str3, String str4, int i, boolean z) {
        SettingsUi settingsUi = this.page.ui;
        EditText editTextField = settingsUi.field(str3, i, z);
        editTextField.setTag(str);
        editTextField.setText(str4);
        if (!z) {
            editTextField.setInputType(147457);
            editTextField.setMinLines(2);
            editTextField.setGravity(8388659);
        }
        TextView textViewText = settingsUi.text(str2, 14, settingsUi.text, true);
        textViewText.setLabelFor(editTextField.getId());
        settingsUi.add(linearLayout, textViewText, 16);
        settingsUi.add(linearLayout, editTextField, 8);
        return editTextField;
    }

    Bundle autoReplyDraft() {
        if (this.autoReplyDialog == null || this.autoReplyList == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        ArrayList<String> arrayList4 = new ArrayList<>();
        for (int i = 0; i < this.autoReplyList.getChildCount(); i++) {
            View childAt = this.autoReplyList.getChildAt(i);
            EditText editText = (EditText) childAt.findViewWithTag("auto_reply_when");
            EditText editText2 = (EditText) childAt.findViewWithTag("auto_reply_reply");
            arrayList.add(editText.getText().toString());
            arrayList2.add(editText2.getText().toString());
            String str = this.autoReplyPictures.get(childAt);
            if (str == null) {
                str = "";
            }
            arrayList3.add(str);
            arrayList4.add(this.autoReplyCardIds.get(childAt));
            if (!editText.hasFocus()) {
                editText = editText2.hasFocus() ? editText2 : null;
            }
            if (editText != null) {
                bundle.putInt("focus_index", i);
                bundle.putString("focus_tag", (String) editText.getTag());
                bundle.putInt("selection_start", editText.getSelectionStart());
                bundle.putInt("selection_end", editText.getSelectionEnd());
            }
        }
        bundle.putStringArrayList("words", arrayList);
        bundle.putStringArrayList("replies", arrayList2);
        bundle.putStringArrayList("pictures", arrayList3);
        bundle.putStringArrayList("card_ids", arrayList4);
        bundle.putInt("picture_for", this.autoReplyPictureFor);
        bundle.putString("picture_for_id", this.autoReplyPictureId);
        bundle.putBoolean("groups", this.autoReplyGroups.isChecked());
        bundle.putInt("scroll", this.autoReplyScroll.getScrollY());
        return bundle;
    }
}
