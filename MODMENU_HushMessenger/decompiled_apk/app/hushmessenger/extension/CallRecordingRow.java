package app.hushmessenger.extension;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class CallRecordingRow {
    private TextView folder;
    private final SettingsActivity page;
    private Button useDefault;
    private final List<RadioButton> choices = new ArrayList();
    private final List<RadioButton> scopes = new ArrayList();
    private final List<RadioButton> formats = new ArrayList();
    private final List<RadioButton> trackChoices = new ArrayList();

    CallRecordingRow(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void addScopeTo(LinearLayout linearLayout) {
        this.page.ui.add(linearLayout, this.page.ui.text(this.page.text.get("call_recording_scope", new Object[0]), 15, this.page.ui.text, true), 8);
        RadioGroup radioGroup = new RadioGroup(this.page);
        radioGroup.setTag("call_recording_scope_choices");
        radioGroup.setOrientation(1);
        for (final String str : CallRecordings.SCOPES) {
            RadioButton radioButtonRadio = this.page.radio("call_recording_scope_" + str, this.page.text.get("call_recording_scope_" + str, new Object[0]));
            radioButtonRadio.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.CallRecordingRow$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m40lambda$0$apphushmessengerextensionCallRecordingRow(str, view);
                }
            });
            radioGroup.addView(radioButtonRadio, new RadioGroup.LayoutParams(-1, -2));
            this.scopes.add(radioButtonRadio);
        }
        this.page.ui.add(linearLayout, radioGroup, 4);
        this.page.ui.add(linearLayout, this.page.ui.text(this.page.text.get("call_recording_scope_help", new Object[0]), 13, this.page.ui.muted, false), 8);
        fill();
    }

    /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-CallRecordingRow, reason: not valid java name */
    /* synthetic */ void m40lambda$0$apphushmessengerextensionCallRecordingRow(String str, View view) {
        pickScope(str);
    }

    void addFolderTo(LinearLayout linearLayout) {
        this.page.ui.add(linearLayout, this.page.ui.text(this.page.text.get("call_recording_folder", new Object[0]), 15, this.page.ui.text, true), 8);
        this.folder = this.page.ui.text("", 13, this.page.ui.muted, false);
        this.folder.setTag("call_recording_folder_name");
        this.folder.setAccessibilityLiveRegion(1);
        this.page.ui.add(linearLayout, this.folder, 4);
        Button button = this.page.ui.button(this.page.text.get("call_recording_folder_choose", new Object[0]));
        button.setTag("call_recording_folder_choose");
        button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.CallRecordingRow$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m41lambda$1$apphushmessengerextensionCallRecordingRow(view);
            }
        });
        this.page.ui.add(linearLayout, button, 8);
        this.useDefault = this.page.ui.button(this.page.text.get("call_recording_folder_reset", new Object[0]));
        this.useDefault.setTag("call_recording_folder_reset");
        this.useDefault.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.CallRecordingRow$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m42lambda$2$apphushmessengerextensionCallRecordingRow(view);
            }
        });
        this.page.ui.add(linearLayout, this.useDefault, 8);
        this.page.ui.add(linearLayout, this.page.ui.text(this.page.text.get("call_recording_folder_help", new Object[0]), 13, this.page.ui.muted, false), 8);
        fill();
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-CallRecordingRow, reason: not valid java name */
    /* synthetic */ void m41lambda$1$apphushmessengerextensionCallRecordingRow(View view) {
        pickFolder();
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-CallRecordingRow, reason: not valid java name */
    /* synthetic */ void m42lambda$2$apphushmessengerextensionCallRecordingRow(View view) {
        folderChosen(null);
    }

    void addFormatTo(LinearLayout linearLayout) {
        this.page.ui.add(linearLayout, this.page.ui.text(this.page.text.get("call_recording_format", new Object[0]), 15, this.page.ui.text, true), 8);
        RadioGroup radioGroup = new RadioGroup(this.page);
        radioGroup.setTag("call_recording_format_choices");
        radioGroup.setOrientation(1);
        for (final String str : CallRecordings.FORMATS) {
            RadioButton radioButtonRadio = this.page.radio("call_recording_format_" + str, this.page.text.get("call_recording_format_" + str, new Object[0]));
            radioButtonRadio.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.CallRecordingRow$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m43lambda$3$apphushmessengerextensionCallRecordingRow(str, view);
                }
            });
            radioGroup.addView(radioButtonRadio, new RadioGroup.LayoutParams(-1, -2));
            this.formats.add(radioButtonRadio);
        }
        this.page.ui.add(linearLayout, radioGroup, 4);
        if (!CallOpus.available()) {
            TextView textViewText = this.page.ui.text(this.page.text.get("call_recording_format_unavailable", new Object[0]), 13, this.page.ui.muted, false);
            textViewText.setTag("call_recording_format_unavailable");
            this.page.ui.add(linearLayout, textViewText, 4);
        }
        this.page.ui.add(linearLayout, this.page.ui.text(this.page.text.get("call_recording_format_help", new Object[0]), 13, this.page.ui.muted, false), 8);
        fill();
    }

    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-CallRecordingRow, reason: not valid java name */
    /* synthetic */ void m43lambda$3$apphushmessengerextensionCallRecordingRow(String str, View view) {
        pickFormat(str);
    }

    void addTracksTo(LinearLayout linearLayout) {
        this.page.ui.add(linearLayout, this.page.ui.text(this.page.text.get("call_recording_tracks", new Object[0]), 15, this.page.ui.text, true), 8);
        RadioGroup radioGroup = new RadioGroup(this.page);
        radioGroup.setTag("call_recording_tracks_choices");
        radioGroup.setOrientation(1);
        for (final String str : CallRecordings.TRACK_CHOICES) {
            RadioButton radioButtonRadio = this.page.radio("call_recording_tracks_" + str, this.page.text.get("call_recording_tracks_" + str, new Object[0]));
            radioButtonRadio.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.CallRecordingRow$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m44lambda$4$apphushmessengerextensionCallRecordingRow(str, view);
                }
            });
            radioGroup.addView(radioButtonRadio, new RadioGroup.LayoutParams(-1, -2));
            this.trackChoices.add(radioButtonRadio);
        }
        this.page.ui.add(linearLayout, radioGroup, 4);
        this.page.ui.add(linearLayout, this.page.ui.text(this.page.text.get("call_recording_tracks_help", new Object[0]), 13, this.page.ui.muted, false), 8);
        fill();
    }

    /* JADX INFO: renamed from: lambda$4$app-hushmessenger-extension-CallRecordingRow, reason: not valid java name */
    /* synthetic */ void m44lambda$4$apphushmessengerextensionCallRecordingRow(String str, View view) {
        pickTracks(str);
    }

    private void pickTracks(String str) {
        if (Settings.preferences != null) {
            Settings.preferences.edit().putString("call_recording_tracks", str).apply();
        }
        fill();
        this.page.feedback(this.page.text.get("call_recording_tracks_picked", this.page.text.format("call_recording_tracks_" + str, new Object[0])), 0);
    }

    private void pickFormat(String str) {
        if (Settings.preferences != null) {
            Settings.preferences.edit().putString("call_recording_format", str).apply();
        }
        fill();
        this.page.feedback(this.page.text.get("call_recording_format_picked", this.page.text.format("call_recording_format_" + str, new Object[0])), 0);
    }

    private void pickFolder() {
        try {
            this.page.startActivityForResult(new Intent("android.intent.action.OPEN_DOCUMENT_TREE").addFlags(3), 7108);
        } catch (RuntimeException e) {
            this.page.feedback(this.page.text.get("call_recording_folder_refused", new Object[0]), 1);
        }
    }

    void folderChosen(Uri uri) {
        if (!CallRecordings.folderChosen(this.page, uri)) {
            this.page.feedback(this.page.text.get("call_recording_folder_refused", new Object[0]), 1);
        } else {
            fill();
            this.page.feedback(this.page.text.get("call_recording_folder_picked", folderLabel()), 0);
        }
    }

    private String folderLabel() {
        String strFolderName = CallRecordings.folderName(CallRecordings.folder());
        return strFolderName == null ? this.page.text.format("call_recording_folder_default", new Object[0]) : strFolderName;
    }

    void addKeepTo(LinearLayout linearLayout) {
        this.page.ui.add(linearLayout, this.page.ui.text(this.page.text.get("call_recording_keep", new Object[0]), 15, this.page.ui.text, true), 8);
        RadioGroup radioGroup = new RadioGroup(this.page);
        radioGroup.setTag("call_recording_keep_choices");
        radioGroup.setOrientation(1);
        for (final String str : CallRecordings.KEEP_CHOICES) {
            RadioButton radioButtonRadio = this.page.radio("call_recording_keep_" + str, label(str));
            radioButtonRadio.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.CallRecordingRow$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m45lambda$5$apphushmessengerextensionCallRecordingRow(str, view);
                }
            });
            radioGroup.addView(radioButtonRadio, new RadioGroup.LayoutParams(-1, -2));
            this.choices.add(radioButtonRadio);
        }
        this.page.ui.add(linearLayout, radioGroup, 4);
        this.page.ui.add(linearLayout, this.page.ui.text(this.page.text.get("call_recording_keep_help", new Object[0]), 13, this.page.ui.muted, false), 8);
        fill();
    }

    /* JADX INFO: renamed from: lambda$5$app-hushmessenger-extension-CallRecordingRow, reason: not valid java name */
    /* synthetic */ void m45lambda$5$apphushmessengerextensionCallRecordingRow(String str, View view) {
        pick(str);
    }

    void fill() {
        if (this.folder != null) {
            this.folder.setText(folderLabel());
            this.useDefault.setVisibility(CallRecordings.folder() == null ? 8 : 0);
        }
        String strValueOf = String.valueOf(CallRecordings.keepDays());
        for (RadioButton radioButton : this.choices) {
            radioButton.setChecked(radioButton.getTag().equals("call_recording_keep_" + strValueOf));
        }
        String strScope = CallRecordings.scope();
        for (RadioButton radioButton2 : this.scopes) {
            radioButton2.setChecked(radioButton2.getTag().equals("call_recording_scope_" + strScope));
        }
        String picked = CallRecordings.formatPicked();
        for (RadioButton radioButton3 : this.formats) {
            radioButton3.setChecked(radioButton3.getTag().equals("call_recording_format_" + picked));
        }
        String strTracksPicked = CallRecordings.tracksPicked();
        for (RadioButton radioButton4 : this.trackChoices) {
            radioButton4.setChecked(radioButton4.getTag().equals("call_recording_tracks_" + strTracksPicked));
        }
    }

    private String label(String str) {
        return this.page.text.get(id(str), str);
    }

    private static String id(String str) {
        return "0".equals(str) ? "call_recording_keep_all" : "call_recording_keep_days";
    }

    private void pick(String str) {
        if (Settings.preferences != null) {
            Settings.preferences.edit().putString("call_recording_keep", str).apply();
        }
        fill();
        this.page.feedback(this.page.text.get("call_recording_keep_picked", this.page.text.format(id(str), str)), 0);
    }

    private void pickScope(String str) {
        if (Settings.preferences != null) {
            Settings.preferences.edit().putString("call_recording_scope", str).apply();
        }
        fill();
        this.page.fillRecordCallers();
        this.page.feedback(this.page.text.get("call_recording_scope_picked", this.page.text.format("call_recording_scope_" + str, new Object[0])), 0);
    }
}
