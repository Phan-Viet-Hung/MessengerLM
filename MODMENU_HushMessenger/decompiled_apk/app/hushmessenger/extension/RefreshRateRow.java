package app.hushmessenger.extension;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class RefreshRateRow {
    private final SettingsActivity page;
    private final List<RadioButton> choices = new ArrayList();
    private List<Integer> rates = new ArrayList();

    RefreshRateRow(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void addTo(LinearLayout linearLayout) {
        this.rates = RefreshRate.rates(RefreshRate.display(this.page));
        if (this.rates.size() < 2) {
            TextView textViewText = this.page.ui.text(this.page.text.get("refresh_rate_single", new Object[0]), 13, this.page.ui.muted, false);
            textViewText.setTag("refresh_rate_single");
            this.page.ui.add(linearLayout, textViewText, 8);
            return;
        }
        RadioGroup radioGroup = new RadioGroup(this.page);
        radioGroup.setTag("refresh_rate_choices");
        radioGroup.setOrientation(1);
        Iterator<Integer> it = this.rates.iterator();
        while (it.hasNext()) {
            final int iIntValue = it.next().intValue();
            RadioButton radioButtonRadio = this.page.radio("refresh_rate_hz_" + iIntValue, this.page.text.get("refresh_rate_hz", String.valueOf(iIntValue)));
            radioButtonRadio.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.RefreshRateRow$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m245lambda$0$apphushmessengerextensionRefreshRateRow(iIntValue, view);
                }
            });
            radioGroup.addView(radioButtonRadio, new RadioGroup.LayoutParams(-1, -2));
            this.choices.add(radioButtonRadio);
        }
        this.page.ui.add(linearLayout, radioGroup, 4);
        this.page.ui.add(linearLayout, this.page.ui.text(this.page.text.get("refresh_rate_help", new Object[0]), 13, this.page.ui.muted, false), 8);
        fill();
    }

    /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-RefreshRateRow, reason: not valid java name */
    /* synthetic */ void m245lambda$0$apphushmessengerextensionRefreshRateRow(int i, View view) {
        pick(i);
    }

    void fill() {
        if (this.rates.isEmpty()) {
            return;
        }
        String str = "refresh_rate_hz_" + shown(this.rates, RefreshRate.picked());
        for (RadioButton radioButton : this.choices) {
            radioButton.setChecked(radioButton.getTag().equals(str));
        }
    }

    static int shown(List<Integer> list, int i) {
        int iIntValue = list.get(list.size() - 1).intValue();
        if (i <= 0) {
            return iIntValue;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue2 = it.next().intValue();
            if (Math.abs(iIntValue2 - i) <= Math.abs(iIntValue - i)) {
                iIntValue = iIntValue2;
            }
        }
        return iIntValue;
    }

    private void pick(int i) {
        if (Settings.preferences != null) {
            Settings.preferences.edit().putInt("refresh_rate_hz", i).apply();
        }
        fill();
        this.page.feedback(this.page.text.get("refresh_rate_picked", String.valueOf(i)), 0);
    }
}
