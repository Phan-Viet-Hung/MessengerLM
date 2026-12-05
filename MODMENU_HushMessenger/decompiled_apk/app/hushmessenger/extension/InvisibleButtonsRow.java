package app.hushmessenger.extension;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class InvisibleButtonsRow {
    private LinearLayout list;
    private final SettingsActivity page;

    InvisibleButtonsRow(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void addTo(LinearLayout linearLayout) {
        this.list = this.page.ui.column();
        this.list.setTag("invisible_buttons_list");
        this.page.ui.add(linearLayout, this.list, 0);
        fill(null);
    }

    void fill(String str) {
        final View viewFindViewWithTag;
        if (this.list == null) {
            return;
        }
        this.list.removeAllViews();
        SettingsUi settingsUi = this.page.ui;
        List<String> listListed = InvisibleButtons.listed();
        if (listListed.isEmpty()) {
            TextView textViewText = settingsUi.text(this.page.text.get("invisible_buttons_empty", new Object[0]), 13, settingsUi.muted, false);
            textViewText.setTag("invisible_buttons_empty");
            settingsUi.add(this.list, textViewText, 8);
            return;
        }
        Map<String, Integer> mapLevels = InvisibleButtons.levels();
        for (String str2 : listListed) {
            Integer num = mapLevels.get(str2);
            addItem(str2, num == null ? 100 : num.intValue());
        }
        if (str != null && (viewFindViewWithTag = this.list.findViewWithTag(str)) != null && viewFindViewWithTag.isEnabled()) {
            viewFindViewWithTag.post(new Runnable() { // from class: app.hushmessenger.extension.InvisibleButtonsRow$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    viewFindViewWithTag.performAccessibilityAction(64, null);
                }
            });
        }
    }

    private void addItem(String str, int i) {
        InvisibleButtonsRow invisibleButtonsRow = this;
        final String str2 = str;
        final int i2 = i;
        SettingsUi settingsUi = invisibleButtonsRow.page.ui;
        final SettingsText settingsText = invisibleButtonsRow.page.text;
        LinearLayout linearLayoutColumn = settingsUi.column();
        linearLayoutColumn.setTag("invisible_buttons_row_" + str2);
        int i3 = -1;
        int i4 = -2;
        linearLayoutColumn.addView(settingsUi.text(str2, 15, i2 < 100 ? settingsUi.muted : settingsUi.text, false), new LinearLayout.LayoutParams(-1, -2));
        RadioGroup radioGroup = new RadioGroup(invisibleButtonsRow.page);
        radioGroup.setOrientation(0);
        radioGroup.setTag("invisible_buttons_levels_" + str2);
        int[] iArr = InvisibleButtons.LEVELS_OFFERED;
        int length = iArr.length;
        int i5 = 0;
        while (i5 < length) {
            final int i6 = iArr[i5];
            final String strPercent = settingsText.percent(i6);
            RadioButton radioButtonRadio = invisibleButtonsRow.page.radio("invisible_buttons_level_" + i6 + "_" + str2, settingsText.display(strPercent));
            radioButtonRadio.setButtonDrawable((Drawable) null);
            radioButtonRadio.setGravity(17);
            radioButtonRadio.setTextSize(14.0f);
            radioButtonRadio.setPadding(settingsUi.dp(2), settingsUi.dp(8), settingsUi.dp(2), settingsUi.dp(8));
            radioButtonRadio.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{settingsUi.accent, settingsUi.text}));
            radioButtonRadio.setContentDescription(settingsText.get("invisible_buttons_level_choice", strPercent, str2));
            radioButtonRadio.setChecked(i6 == i2);
            radioButtonRadio.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.InvisibleButtonsRow$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m142lambda$1$apphushmessengerextensionInvisibleButtonsRow(i6, i2, str2, settingsText, strPercent, view);
                }
            });
            radioGroup.addView(radioButtonRadio, new RadioGroup.LayoutParams(0, -2, 1.0f));
            i5++;
            invisibleButtonsRow = this;
            str2 = str;
            i2 = i;
            i4 = -2;
            i3 = -1;
        }
        linearLayoutColumn.addView(radioGroup, new LinearLayout.LayoutParams(i3, i4));
        settingsUi.add(invisibleButtonsRow.list, linearLayoutColumn, 8);
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-InvisibleButtonsRow, reason: not valid java name */
    /* synthetic */ void m142lambda$1$apphushmessengerextensionInvisibleButtonsRow(int i, int i2, String str, SettingsText settingsText, String str2, View view) {
        String str3;
        if (i == i2) {
            return;
        }
        InvisibleButtons.setLevel(str, i);
        fill((String) view.getTag());
        SettingsActivity settingsActivity = this.page;
        if (i == 0) {
            str3 = settingsText.get("invisible_buttons_invisible", new Object[0]);
        } else {
            str3 = i >= 100 ? settingsText.get("invisible_buttons_visible", new Object[0]) : settingsText.get("invisible_buttons_level", str2);
        }
        settingsActivity.feedback(str3, 0);
    }
}
