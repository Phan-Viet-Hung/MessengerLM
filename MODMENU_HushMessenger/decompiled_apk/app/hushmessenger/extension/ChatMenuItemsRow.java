package app.hushmessenger.extension;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class ChatMenuItemsRow {
    private LinearLayout list;
    private final SettingsActivity page;

    ChatMenuItemsRow(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void addTo(LinearLayout linearLayout) {
        this.list = this.page.ui.column();
        this.list.setTag("chat_menu_items_list");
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
        List<String> listSeen = ChatMenuItems.seen();
        if (listSeen.isEmpty()) {
            TextView textViewText = settingsUi.text(this.page.text.get("chat_menu_items_empty", new Object[0]), 13, settingsUi.muted, false);
            textViewText.setTag("chat_menu_items_empty");
            settingsUi.add(this.list, textViewText, 8);
            return;
        }
        Set<String> setHidden = ChatMenuItems.hidden();
        for (String str2 : listSeen) {
            addItem(str2, setHidden.contains(str2));
        }
        if (str != null && (viewFindViewWithTag = this.list.findViewWithTag(str)) != null && viewFindViewWithTag.isEnabled()) {
            viewFindViewWithTag.post(new Runnable() { // from class: app.hushmessenger.extension.ChatMenuItemsRow$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    viewFindViewWithTag.performAccessibilityAction(64, null);
                }
            });
        }
    }

    private void addItem(final String str, final boolean z) {
        SettingsUi settingsUi = this.page.ui;
        final SettingsText settingsText = this.page.text;
        String strLabel = ChatMenuItems.label(str);
        LinearLayout linearLayoutRow = settingsUi.row();
        linearLayoutRow.setTag("chat_menu_items_row_" + str);
        if (settingsUi.largeText) {
            linearLayoutRow.setOrientation(1);
        }
        linearLayoutRow.addView(settingsUi.text(z ? settingsText.get("message_actions_hidden_label", strLabel) : strLabel, 15, z ? settingsUi.muted : settingsUi.text, false), new LinearLayout.LayoutParams(settingsUi.largeText ? -1 : 0, -2, 1 ^ (settingsUi.largeText ? 1 : 0)));
        Button button = settingsUi.button(settingsText.get(z ? "message_actions_show" : "message_actions_hide", new Object[0]));
        button.setTag("chat_menu_items_toggle_" + str);
        button.setContentDescription(settingsText.get(z ? "message_actions_show" : "message_actions_hide", new Object[0]) + ", " + strLabel);
        button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ChatMenuItemsRow$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m72lambda$1$apphushmessengerextensionChatMenuItemsRow(str, z, settingsText, view);
            }
        });
        linearLayoutRow.addView(button, new LinearLayout.LayoutParams(-2, -2));
        settingsUi.add(this.list, linearLayoutRow, 8);
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-ChatMenuItemsRow, reason: not valid java name */
    /* synthetic */ void m72lambda$1$apphushmessengerextensionChatMenuItemsRow(String str, boolean z, SettingsText settingsText, View view) {
        ChatMenuItems.setHidden(str, !z);
        fill((String) view.getTag());
        this.page.feedback(settingsText.get(z ? "message_actions_shown" : "message_actions_hidden", new Object[0]), 0);
    }
}
