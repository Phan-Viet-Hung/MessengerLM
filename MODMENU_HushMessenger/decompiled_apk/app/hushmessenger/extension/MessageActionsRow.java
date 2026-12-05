package app.hushmessenger.extension;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class MessageActionsRow {
    private static final String ARROW_DOWN = "↓";
    private static final String ARROW_UP = "↑";
    private LinearLayout list;
    private final SettingsActivity page;

    MessageActionsRow(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void addTo(LinearLayout linearLayout) {
        this.list = this.page.ui.column();
        this.list.setTag("message_actions_list");
        this.page.ui.add(linearLayout, this.list, 0);
        fill(null);
    }

    void fill(String str) {
        final View viewFindViewWithTag;
        if (this.list == null) {
            return;
        }
        this.list.removeAllViews();
        Iterator<String> it = MessageActions.SIDES.iterator();
        while (it.hasNext()) {
            addSide(it.next());
        }
        if (str != null && (viewFindViewWithTag = this.list.findViewWithTag(str)) != null && viewFindViewWithTag.isEnabled()) {
            viewFindViewWithTag.post(new Runnable() { // from class: app.hushmessenger.extension.MessageActionsRow$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    viewFindViewWithTag.performAccessibilityAction(64, null);
                }
            });
        }
    }

    private void addSide(final String str) {
        SettingsUi settingsUi = this.page.ui;
        final SettingsText settingsText = this.page.text;
        TextView textViewText = settingsUi.text(settingsText.get("message_actions_" + str, new Object[0]), 14, settingsUi.text, true);
        textViewText.setTag("message_actions_heading_" + str);
        textViewText.setAccessibilityHeading(true);
        settingsUi.add(this.list, textViewText, 12);
        List<String> listShown = MessageActions.shown(str);
        if (listShown.isEmpty()) {
            TextView textViewText2 = settingsUi.text(settingsText.get("message_actions_empty_" + str, new Object[0]), 13, settingsUi.muted, false);
            textViewText2.setTag("message_actions_empty_" + str);
            settingsUi.add(this.list, textViewText2, 8);
            return;
        }
        Set<String> setHidden = MessageActions.hidden(str);
        for (int i = 0; i < listShown.size(); i++) {
            addAction(str, listShown.get(i), i, listShown.size(), setHidden.contains(listShown.get(i)));
        }
        Button buttonDestructiveButton = settingsUi.destructiveButton(settingsText.get("message_actions_reset", new Object[0]));
        buttonDestructiveButton.setTag("message_actions_reset_" + str);
        buttonDestructiveButton.setContentDescription(settingsText.get("message_actions_reset", new Object[0]) + ", " + settingsText.get("message_actions_" + str, new Object[0]));
        buttonDestructiveButton.setEnabled(MessageActions.customized(str));
        buttonDestructiveButton.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageActionsRow$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m166lambda$1$apphushmessengerextensionMessageActionsRow(str, settingsText, view);
            }
        });
        settingsUi.add(this.list, buttonDestructiveButton, 8);
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-MessageActionsRow, reason: not valid java name */
    /* synthetic */ void m166lambda$1$apphushmessengerextensionMessageActionsRow(final String str, SettingsText settingsText, View view) {
        final String[] strArrSaved = MessageActions.saved(str);
        MessageActions.reset(str);
        fill(null);
        this.page.feedback(settingsText.get("message_actions_reset_done", new Object[0]), 0);
        this.page.offerUndo(settingsText.format("message_actions_reset", new Object[0]), new Runnable() { // from class: app.hushmessenger.extension.MessageActionsRow$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m167lambda$2$apphushmessengerextensionMessageActionsRow(str, strArrSaved);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-MessageActionsRow, reason: not valid java name */
    /* synthetic */ void m167lambda$2$apphushmessengerextensionMessageActionsRow(String str, String[] strArr) {
        MessageActions.restore(str, strArr);
        fill(null);
    }

    private void addAction(final String str, final String str2, int i, int i2, final boolean z) {
        SettingsUi settingsUi = this.page.ui;
        final SettingsText settingsText = this.page.text;
        String strLabel = MessageActions.label(str2);
        LinearLayout linearLayoutRow = settingsUi.row();
        linearLayoutRow.setTag("message_actions_row_" + str + "_" + str2);
        if (settingsUi.largeText) {
            linearLayoutRow.setOrientation(1);
        }
        linearLayoutRow.addView(settingsUi.text(z ? settingsText.get("message_actions_hidden_label", strLabel) : strLabel, 15, z ? settingsUi.muted : settingsUi.text, false), new LinearLayout.LayoutParams(settingsUi.largeText ? -1 : 0, -2, !settingsUi.largeText ? 1 : 0));
        LinearLayout linearLayoutRow2 = settingsUi.row();
        Button buttonArrow = arrow(ARROW_UP, settingsText.get("message_actions_move_up", strLabel), "message_actions_up_" + str + "_" + str2, i > 0);
        buttonArrow.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageActionsRow$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m168lambda$3$apphushmessengerextensionMessageActionsRow(str, str2, view);
            }
        });
        linearLayoutRow2.addView(buttonArrow);
        Button buttonArrow2 = arrow(ARROW_DOWN, settingsText.get("message_actions_move_down", strLabel), "message_actions_down_" + str + "_" + str2, i < i2 + (-1));
        buttonArrow2.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageActionsRow$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m169lambda$4$apphushmessengerextensionMessageActionsRow(str, str2, view);
            }
        });
        linearLayoutRow2.addView(buttonArrow2, margin(4));
        Button button = settingsUi.button(settingsText.get(z ? "message_actions_show" : "message_actions_hide", new Object[0]));
        button.setTag("message_actions_toggle_" + str + "_" + str2);
        button.setContentDescription(settingsText.get(z ? "message_actions_show" : "message_actions_hide", new Object[0]) + ", " + strLabel);
        button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.MessageActionsRow$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m170lambda$5$apphushmessengerextensionMessageActionsRow(str, str2, z, settingsText, view);
            }
        });
        linearLayoutRow2.addView(button, margin(4));
        linearLayoutRow.addView(linearLayoutRow2, new LinearLayout.LayoutParams(-2, -2));
        settingsUi.add(this.list, linearLayoutRow, 8);
    }

    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-MessageActionsRow, reason: not valid java name */
    /* synthetic */ void m168lambda$3$apphushmessengerextensionMessageActionsRow(String str, String str2, View view) {
        move(str, str2, -1, (String) view.getTag());
    }

    /* JADX INFO: renamed from: lambda$4$app-hushmessenger-extension-MessageActionsRow, reason: not valid java name */
    /* synthetic */ void m169lambda$4$apphushmessengerextensionMessageActionsRow(String str, String str2, View view) {
        move(str, str2, 1, (String) view.getTag());
    }

    /* JADX INFO: renamed from: lambda$5$app-hushmessenger-extension-MessageActionsRow, reason: not valid java name */
    /* synthetic */ void m170lambda$5$apphushmessengerextensionMessageActionsRow(String str, String str2, boolean z, SettingsText settingsText, View view) {
        MessageActions.setHidden(str, str2, !z);
        fill((String) view.getTag());
        this.page.feedback(settingsText.get(z ? "message_actions_shown" : "message_actions_hidden", new Object[0]), 0);
    }

    private void move(String str, String str2, int i, String str3) {
        if (MessageActions.move(str, str2, i)) {
            fill(str3);
            List<String> listShown = MessageActions.shown(str);
            this.list.announceForAccessibility(this.page.text.get("message_actions_moved", MessageActions.label(str2), Integer.valueOf(listShown.indexOf(str2) + 1), Integer.valueOf(listShown.size())));
        }
    }

    private Button arrow(String str, String str2, String str3, boolean z) {
        Button button = this.page.ui.button(str);
        button.setMinWidth(this.page.ui.dp(48));
        button.setMinimumWidth(this.page.ui.dp(48));
        button.setPadding(this.page.ui.dp(8), this.page.ui.dp(8), this.page.ui.dp(8), this.page.ui.dp(8));
        button.setContentDescription(str2);
        button.setTag(str3);
        button.setEnabled(z);
        return button;
    }

    private LinearLayout.LayoutParams margin(int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(this.page.ui.dp(i));
        return layoutParams;
    }
}
