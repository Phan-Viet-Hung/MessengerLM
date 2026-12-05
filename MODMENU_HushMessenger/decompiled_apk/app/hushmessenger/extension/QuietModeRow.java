package app.hushmessenger.extension;

import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.text.format.DateFormat;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TimePicker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class QuietModeRow {
    private Button ends;
    private SettingsDialog open;
    private final SettingsActivity page;
    private Button starts;
    private Button taking;

    QuietModeRow(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void addTo(LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.taking = this.page.ui.button("");
        this.taking.setTag("quiet_mode_break");
        this.taking.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.QuietModeRow$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m238lambda$0$apphushmessengerextensionQuietModeRow(view);
            }
        });
        this.page.ui.add(linearLayout, this.taking, 8);
        this.page.ui.add(linearLayout, linearLayout2, 8);
        this.starts = this.page.ui.button("");
        this.starts.setTag("quiet_mode_start");
        this.starts.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.QuietModeRow$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m239lambda$1$apphushmessengerextensionQuietModeRow(view);
            }
        });
        this.page.ui.add(linearLayout, this.starts, 8);
        this.ends = this.page.ui.button("");
        this.ends.setTag("quiet_mode_stop");
        this.ends.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.QuietModeRow$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m240lambda$2$apphushmessengerextensionQuietModeRow(view);
            }
        });
        this.page.ui.add(linearLayout, this.ends, 8);
        fill();
    }

    /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-QuietModeRow, reason: not valid java name */
    /* synthetic */ void m238lambda$0$apphushmessengerextensionQuietModeRow(View view) {
        pickBreak();
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-QuietModeRow, reason: not valid java name */
    /* synthetic */ void m239lambda$1$apphushmessengerextensionQuietModeRow(View view) {
        pickTime(true);
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-QuietModeRow, reason: not valid java name */
    /* synthetic */ void m240lambda$2$apphushmessengerextensionQuietModeRow(View view) {
        pickTime(false);
    }

    void fill() {
        if (this.taking == null) {
            return;
        }
        this.taking.setText(QuietMode.breakLabel(this.page, this.page.text));
        this.starts.setText(this.page.text.get("quiet_mode_start", QuietMode.minuteLabel(this.page, QuietMode.from())));
        this.ends.setText(this.page.text.get("quiet_mode_stop", QuietMode.minuteLabel(this.page, QuietMode.to())));
    }

    private void pickBreak() {
        if (this.open != null || this.page.isFinishing() || this.page.isDestroyed()) {
            return;
        }
        final SettingsDialog settingsDialog = new SettingsDialog(this.page, this.page.ui, this.page.text, this.page.text.get("quiet_mode_how_long", new Object[0]), this.page.text.get("quiet_mode_how_long_hint", new Object[0]));
        settingsDialog.setTag("quiet_mode_sheet");
        RadioGroup radioGroup = new RadioGroup(this.page);
        radioGroup.setTag("quiet_mode_choices");
        radioGroup.setOrientation(1);
        long jUntil = QuietMode.until();
        int[] iArr = QuietMode.BREAKS;
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            final int i2 = iArr[i];
            RadioButton radioButtonRadio = this.page.radio("quiet_mode_break_" + i2, QuietMode.breakChoice(this.page.text, i2));
            radioButtonRadio.setChecked(i2 == 0 && jUntil <= 0 && QuietMode.breakRunning());
            radioButtonRadio.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.QuietModeRow$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m241lambda$3$apphushmessengerextensionQuietModeRow(i2, view);
                }
            });
            radioGroup.addView(radioButtonRadio, new RadioGroup.LayoutParams(-1, -2));
        }
        this.page.ui.add(settingsDialog.body, radioGroup, 0);
        if (QuietMode.breakRunning()) {
            Button button = this.page.ui.button(this.page.text.get("quiet_mode_end", new Object[0]));
            button.setTag("quiet_mode_end");
            button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.QuietModeRow$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m242lambda$4$apphushmessengerextensionQuietModeRow(settingsDialog, view);
                }
            });
            settingsDialog.action(button);
        }
        settingsDialog.dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: app.hushmessenger.extension.QuietModeRow$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f$0.m243lambda$5$apphushmessengerextensionQuietModeRow(settingsDialog, dialogInterface);
            }
        });
        this.open = settingsDialog;
        settingsDialog.show();
    }

    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-QuietModeRow, reason: not valid java name */
    /* synthetic */ void m241lambda$3$apphushmessengerextensionQuietModeRow(int i, View view) {
        took(i);
    }

    /* JADX INFO: renamed from: lambda$4$app-hushmessenger-extension-QuietModeRow, reason: not valid java name */
    /* synthetic */ void m242lambda$4$apphushmessengerextensionQuietModeRow(SettingsDialog settingsDialog, View view) {
        QuietMode.endBreak();
        settingsDialog.dialog.dismiss();
        fill();
    }

    /* JADX INFO: renamed from: lambda$5$app-hushmessenger-extension-QuietModeRow, reason: not valid java name */
    /* synthetic */ void m243lambda$5$apphushmessengerextensionQuietModeRow(SettingsDialog settingsDialog, DialogInterface dialogInterface) {
        if (this.open == settingsDialog) {
            this.open = null;
        }
    }

    private void took(int i) {
        QuietMode.startBreak(i);
        this.page.turnOn("quiet_mode");
        if (this.open != null) {
            this.open.dialog.dismiss();
        }
        fill();
        this.page.feedback(QuietMode.breakLabel(this.page, this.page.text), 0);
    }

    private void pickTime(final boolean z) {
        int iFrom = z ? QuietMode.from() : QuietMode.to();
        new TimePickerDialog(this.page, new TimePickerDialog.OnTimeSetListener() { // from class: app.hushmessenger.extension.QuietModeRow$$ExternalSyntheticLambda6
            @Override // android.app.TimePickerDialog.OnTimeSetListener
            public final void onTimeSet(TimePicker timePicker, int i, int i2) {
                this.f$0.m244lambda$6$apphushmessengerextensionQuietModeRow(z, timePicker, i, i2);
            }
        }, iFrom / 60, iFrom % 60, DateFormat.is24HourFormat(this.page)).show();
    }

    /* JADX INFO: renamed from: lambda$6$app-hushmessenger-extension-QuietModeRow, reason: not valid java name */
    /* synthetic */ void m244lambda$6$apphushmessengerextensionQuietModeRow(boolean z, TimePicker timePicker, int i, int i2) {
        int i3 = (i * 60) + i2;
        if (z) {
            QuietMode.setWindow(i3, QuietMode.to());
        } else {
            QuietMode.setWindow(QuietMode.from(), i3);
        }
        fill();
    }

    SettingsDialog openSheet() {
        return this.open;
    }
}
