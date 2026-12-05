package app.hushmessenger.extension;

import android.content.DialogInterface;
import android.os.Build;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class CallCaptionsRow {
    private static final String OTHER = "other";
    private Button heard;
    private SettingsDialog open;
    private final SettingsActivity page;
    private Button shown;

    CallCaptionsRow(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void addTo(LinearLayout linearLayout) {
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        this.heard = this.page.ui.button("");
        this.heard.setTag("call_captions_heard");
        this.heard.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m14lambda$0$apphushmessengerextensionCallCaptionsRow(view);
            }
        });
        this.page.ui.add(linearLayout, this.heard, 8);
        this.shown = this.page.ui.button("");
        this.shown.setTag("call_captions_shown");
        this.shown.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m15lambda$1$apphushmessengerextensionCallCaptionsRow(view);
            }
        });
        this.page.ui.add(linearLayout, this.shown, 8);
        fill();
    }

    /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-CallCaptionsRow, reason: not valid java name */
    /* synthetic */ void m14lambda$0$apphushmessengerextensionCallCaptionsRow(View view) {
        pickHeard();
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-CallCaptionsRow, reason: not valid java name */
    /* synthetic */ void m15lambda$1$apphushmessengerextensionCallCaptionsRow(View view) {
        pickShown();
    }

    void fill() {
        if (this.heard == null) {
            return;
        }
        this.heard.setText(this.page.text.get("call_captions_heard", CallCaptions.name(CallCaptions.heardLanguage())));
        this.shown.setText(this.page.text.get("call_captions_shown", CallCaptions.untranslated() ? this.page.text.get("call_captions_untranslated_choice", new Object[0]) : CallCaptions.name(CallCaptions.shownLanguage())));
    }

    private void pickHeard() {
        final SettingsDialog settingsDialogSheet = sheet("call_captions_heard_title", "call_captions_heard_hint");
        if (settingsDialogSheet == null) {
            return;
        }
        CallCaptions.parts().heardLanguages(this.page, new BiConsumer() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda6
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.f$0.m20lambda$2$apphushmessengerextensionCallCaptionsRow(settingsDialogSheet, (List) obj, (List) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-CallCaptionsRow, reason: not valid java name */
    /* synthetic */ void m20lambda$2$apphushmessengerextensionCallCaptionsRow(final SettingsDialog settingsDialog, List list, List list2) {
        if (this.open != settingsDialog) {
            return;
        }
        settingsDialog.body.removeAllViews();
        if (list == null) {
            say(settingsDialog, "call_captions_no_recognizer");
            return;
        }
        String strSaved = saved("call_captions_heard_language");
        RadioGroup radioGroupGroup = group("call_captions_heard_choices");
        CallCaptionsRow callCaptionsRow = this;
        callCaptionsRow.choice(radioGroupGroup, "", this.page.text.get("call_captions_phone_language", CallCaptions.name(Locale.getDefault().toLanguageTag())), strSaved.isEmpty(), new Runnable() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m21lambda$3$apphushmessengerextensionCallCaptionsRow();
            }
        });
        final ArrayList arrayList = new ArrayList(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final String str = (String) it.next();
            callCaptionsRow.choice(radioGroupGroup, str, CallCaptions.name(str), str.equalsIgnoreCase(strSaved), new Runnable() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m22lambda$4$apphushmessengerextensionCallCaptionsRow(str);
                }
            });
            callCaptionsRow = this;
        }
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                final String str2 = (String) it2.next();
                arrayList.add(str2);
                callCaptionsRow.choice(radioGroupGroup, str2, callCaptionsRow.page.text.get("call_captions_download", CallCaptions.name(str2)), str2.equalsIgnoreCase(strSaved), new Runnable() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda14
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m23lambda$5$apphushmessengerextensionCallCaptionsRow(str2);
                    }
                });
            }
        }
        callCaptionsRow.choice(radioGroupGroup, OTHER, callCaptionsRow.page.text.get("call_captions_other", new Object[0]), false, new Runnable() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m24lambda$6$apphushmessengerextensionCallCaptionsRow(settingsDialog, arrayList);
            }
        });
        callCaptionsRow.page.ui.add(settingsDialog.body, radioGroupGroup, 0);
    }

    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-CallCaptionsRow, reason: not valid java name */
    /* synthetic */ void m21lambda$3$apphushmessengerextensionCallCaptionsRow() {
        picked("call_captions_heard_language", "", null);
    }

    /* JADX INFO: renamed from: lambda$4$app-hushmessenger-extension-CallCaptionsRow, reason: not valid java name */
    /* synthetic */ void m22lambda$4$apphushmessengerextensionCallCaptionsRow(String str) {
        picked("call_captions_heard_language", str, null);
    }

    /* JADX INFO: renamed from: lambda$5$app-hushmessenger-extension-CallCaptionsRow, reason: not valid java name */
    /* synthetic */ void m23lambda$5$apphushmessengerextensionCallCaptionsRow(String str) {
        picked("call_captions_heard_language", str, str);
    }

    /* JADX INFO: renamed from: lambda$6$app-hushmessenger-extension-CallCaptionsRow, reason: not valid java name */
    /* synthetic */ void m24lambda$6$apphushmessengerextensionCallCaptionsRow(SettingsDialog settingsDialog, List list) {
        pickOther(settingsDialog, "call_captions_heard_language", list, true);
    }

    private void pickShown() {
        final SettingsDialog settingsDialogSheet = sheet("call_captions_shown_title", "call_captions_shown_hint");
        if (settingsDialogSheet == null) {
            return;
        }
        CallCaptions.parts().shownLanguages(this.page, CallCaptions.heardLanguage(), new Consumer() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda10
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.m25lambda$7$apphushmessengerextensionCallCaptionsRow(settingsDialogSheet, (List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$7$app-hushmessenger-extension-CallCaptionsRow, reason: not valid java name */
    /* synthetic */ void m25lambda$7$apphushmessengerextensionCallCaptionsRow(final SettingsDialog settingsDialog, final List list) {
        if (this.open != settingsDialog) {
            return;
        }
        settingsDialog.body.removeAllViews();
        if (list.isEmpty()) {
            say(settingsDialog, "call_captions_no_translator");
        }
        String strSaved = saved("call_captions_shown_language");
        RadioGroup radioGroupGroup = group("call_captions_shown_choices");
        CallCaptionsRow callCaptionsRow = this;
        callCaptionsRow.choice(radioGroupGroup, "untranslated", this.page.text.get("call_captions_untranslated_choice", new Object[0]), "untranslated".equals(strSaved), new Runnable() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m26lambda$8$apphushmessengerextensionCallCaptionsRow();
            }
        });
        callCaptionsRow.choice(radioGroupGroup, "", callCaptionsRow.page.text.get("call_captions_phone_language", CallCaptions.name(Locale.getDefault().toLanguageTag())), strSaved.isEmpty(), new Runnable() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m27lambda$9$apphushmessengerextensionCallCaptionsRow();
            }
        });
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final String str = (String) it.next();
            callCaptionsRow.choice(radioGroupGroup, str, CallCaptions.name(str), str.equalsIgnoreCase(strSaved), new Runnable() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m16lambda$10$apphushmessengerextensionCallCaptionsRow(str);
                }
            });
            callCaptionsRow = this;
        }
        callCaptionsRow.choice(radioGroupGroup, OTHER, callCaptionsRow.page.text.get("call_captions_other", new Object[0]), false, new Runnable() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m17lambda$11$apphushmessengerextensionCallCaptionsRow(settingsDialog, list);
            }
        });
        callCaptionsRow.page.ui.add(settingsDialog.body, radioGroupGroup, list.isEmpty() ? 12 : 0);
    }

    /* JADX INFO: renamed from: lambda$8$app-hushmessenger-extension-CallCaptionsRow, reason: not valid java name */
    /* synthetic */ void m26lambda$8$apphushmessengerextensionCallCaptionsRow() {
        picked("call_captions_shown_language", "untranslated", null);
    }

    /* JADX INFO: renamed from: lambda$9$app-hushmessenger-extension-CallCaptionsRow, reason: not valid java name */
    /* synthetic */ void m27lambda$9$apphushmessengerextensionCallCaptionsRow() {
        picked("call_captions_shown_language", "", null);
    }

    /* JADX INFO: renamed from: lambda$10$app-hushmessenger-extension-CallCaptionsRow, reason: not valid java name */
    /* synthetic */ void m16lambda$10$apphushmessengerextensionCallCaptionsRow(String str) {
        picked("call_captions_shown_language", str, null);
    }

    /* JADX INFO: renamed from: lambda$11$app-hushmessenger-extension-CallCaptionsRow, reason: not valid java name */
    /* synthetic */ void m17lambda$11$apphushmessengerextensionCallCaptionsRow(SettingsDialog settingsDialog, List list) {
        pickOther(settingsDialog, "call_captions_shown_language", list, false);
    }

    private void pickOther(SettingsDialog settingsDialog, final String str, List<String> list, final boolean z) {
        if (this.open != settingsDialog) {
            return;
        }
        settingsDialog.body.removeAllViews();
        String strSaved = saved(str);
        RadioGroup radioGroupGroup = group("call_captions_other_choices");
        for (final String str2 : CallCaptions.others(list)) {
            choice(radioGroupGroup, str2, CallCaptions.name(str2), str2.equalsIgnoreCase(strSaved), new Runnable() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m18lambda$12$apphushmessengerextensionCallCaptionsRow(str, str2, z);
                }
            });
        }
        this.page.ui.add(settingsDialog.body, radioGroupGroup, 0);
    }

    /* JADX INFO: renamed from: lambda$12$app-hushmessenger-extension-CallCaptionsRow, reason: not valid java name */
    /* synthetic */ void m18lambda$12$apphushmessengerextensionCallCaptionsRow(String str, String str2, boolean z) {
        picked(str, str2, z ? str2 : null);
    }

    private SettingsDialog sheet(String str, String str2) {
        if (this.open != null || this.page.isFinishing() || this.page.isDestroyed()) {
            return null;
        }
        final SettingsDialog settingsDialog = new SettingsDialog(this.page, this.page.ui, this.page.text, this.page.text.get(str, new Object[0]), this.page.text.get(str2, new Object[0]));
        settingsDialog.setTag("call_captions_sheet");
        say(settingsDialog, "call_captions_loading");
        Button button = this.page.ui.button(this.page.text.get("call_captions_cancel", new Object[0]));
        button.setTag("call_captions_cancel");
        button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                settingsDialog.dialog.dismiss();
            }
        });
        settingsDialog.action(button);
        settingsDialog.dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f$0.m19lambda$14$apphushmessengerextensionCallCaptionsRow(settingsDialog, dialogInterface);
            }
        });
        this.open = settingsDialog;
        settingsDialog.show();
        return settingsDialog;
    }

    /* JADX INFO: renamed from: lambda$14$app-hushmessenger-extension-CallCaptionsRow, reason: not valid java name */
    /* synthetic */ void m19lambda$14$apphushmessengerextensionCallCaptionsRow(SettingsDialog settingsDialog, DialogInterface dialogInterface) {
        if (this.open == settingsDialog) {
            this.open = null;
        }
    }

    private void say(SettingsDialog settingsDialog, String str) {
        TextView textViewText = this.page.ui.text(this.page.text.get(str, new Object[0]), 15, this.page.ui.muted, false);
        textViewText.setTag(str);
        this.page.ui.add(settingsDialog.body, textViewText, 0);
    }

    private RadioGroup group(String str) {
        RadioGroup radioGroup = new RadioGroup(this.page);
        radioGroup.setTag(str);
        radioGroup.setOrientation(1);
        return radioGroup;
    }

    private void choice(RadioGroup radioGroup, String str, String str2, boolean z, final Runnable runnable) {
        SettingsActivity settingsActivity = this.page;
        if (str.isEmpty()) {
            str = "phone";
        }
        RadioButton radioButtonRadio = settingsActivity.radio("call_captions_language_" + str, str2);
        radioButtonRadio.setChecked(z);
        radioButtonRadio.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.CallCaptionsRow$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                runnable.run();
            }
        });
        radioGroup.addView(radioButtonRadio, new RadioGroup.LayoutParams(-1, -2));
    }

    private static String saved(String str) {
        return Settings.preferences == null ? "" : Settings.preferences.getString(str, "");
    }

    private void picked(String str, String str2, String str3) {
        String strName;
        if (Settings.preferences != null) {
            Settings.preferences.edit().putString(str, str2).apply();
        }
        if (str3 != null) {
            CallCaptions.parts().download(this.page, str3);
        }
        if (this.open != null) {
            this.open.dialog.dismiss();
        }
        fill();
        if ("untranslated".equals(str2)) {
            strName = this.page.text.get("call_captions_untranslated_choice", new Object[0]);
        } else {
            if (str2.isEmpty()) {
                str2 = Locale.getDefault().toLanguageTag();
            }
            strName = CallCaptions.name(str2);
        }
        this.page.feedback(this.page.text.get(str3 != null ? "call_captions_downloading_now" : "call_captions_picked", strName), 0);
    }

    SettingsDialog openSheet() {
        return this.open;
    }
}
