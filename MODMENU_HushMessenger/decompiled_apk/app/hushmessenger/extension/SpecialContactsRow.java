package app.hushmessenger.extension;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class SpecialContactsRow {
    static final int SHOWN_EVENTS = 100;
    private LinearLayout list;
    private final Set<String> open = new HashSet();
    private final SettingsActivity page;

    SpecialContactsRow(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void addTo(LinearLayout linearLayout) {
        this.list = this.page.ui.column();
        this.list.setTag("special_contacts_list");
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
        List<SpecialContactsStore.Person> list = SpecialContacts.list();
        if (list.isEmpty()) {
            TextView textViewText = settingsUi.text(this.page.text.get("special_contacts_empty", new Object[0]), 13, settingsUi.muted, false);
            textViewText.setTag("special_contacts_empty");
            settingsUi.add(this.list, textViewText, 8);
            return;
        }
        Iterator<SpecialContactsStore.Person> it = list.iterator();
        while (it.hasNext()) {
            addPerson(it.next());
        }
        if (str != null && (viewFindViewWithTag = this.list.findViewWithTag(str)) != null && viewFindViewWithTag.isEnabled()) {
            viewFindViewWithTag.post(new Runnable() { // from class: app.hushmessenger.extension.SpecialContactsRow$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    viewFindViewWithTag.performAccessibilityAction(64, null);
                }
            });
        }
    }

    private void addPerson(SpecialContactsStore.Person person) {
        SettingsUi settingsUi = this.page.ui;
        final SettingsText settingsText = this.page.text;
        final String str = person.id;
        String str2 = person.name.isEmpty() ? settingsText.get("special_contacts_unnamed", new Object[0]) : person.name;
        LinearLayout linearLayoutColumn = settingsUi.column();
        linearLayoutColumn.setTag("special_contacts_person_" + str);
        settingsUi.add(linearLayoutColumn, settingsUi.text(str2, 15, settingsUi.text, false), 0);
        TextView textViewText = settingsUi.text(person.latest == null ? settingsText.get("special_contacts_nothing", new Object[0]) : SpecialContacts.describe(this.page, settingsText, person.latest), 13, settingsUi.muted, false);
        textViewText.setTag("special_contacts_latest_" + str);
        settingsUi.add(linearLayoutColumn, textViewText, 2);
        boolean zContains = this.open.contains(str);
        LinearLayout linearLayoutRow = settingsUi.row();
        if (settingsUi.largeText) {
            linearLayoutRow.setOrientation(1);
        }
        String str3 = settingsText.get(zContains ? "special_contacts_hide_history" : "special_contacts_history", new Object[0]);
        Button button = settingsUi.button(str3);
        button.setTag("special_contacts_history_" + str);
        button.setContentDescription(str3 + ", " + str2);
        button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SpecialContactsRow$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m254lambda$1$apphushmessengerextensionSpecialContactsRow(str, view);
            }
        });
        Button button2 = settingsUi.button(settingsText.get("special_contacts_untrack", new Object[0]));
        button2.setTag("special_contacts_stop_" + str);
        button2.setContentDescription(settingsText.get("special_contacts_untrack", new Object[0]) + ", " + str2);
        button2.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SpecialContactsRow$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m255lambda$2$apphushmessengerextensionSpecialContactsRow(str, settingsText, view);
            }
        });
        linearLayoutRow.addView(button, new LinearLayout.LayoutParams(settingsUi.largeText ? -1 : -2, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(settingsUi.largeText ? -1 : -2, -2);
        if (settingsUi.largeText) {
            layoutParams.topMargin = settingsUi.dp(6);
        } else {
            layoutParams.setMarginStart(settingsUi.dp(8));
        }
        linearLayoutRow.addView(button2, layoutParams);
        settingsUi.add(linearLayoutColumn, linearLayoutRow, 6);
        if (zContains) {
            LinearLayout linearLayoutColumn2 = settingsUi.column();
            linearLayoutColumn2.setTag("special_contacts_events_" + str);
            List<SpecialContactsStore.Event> listHistory = SpecialContacts.history(str);
            if (listHistory.isEmpty()) {
                settingsUi.add(linearLayoutColumn2, settingsUi.text(settingsText.get("special_contacts_nothing", new Object[0]), 13, settingsUi.muted, false), 0);
            }
            int i = 0;
            while (i < listHistory.size() && i < 100) {
                settingsUi.add(linearLayoutColumn2, settingsUi.text(SpecialContacts.describe(this.page, settingsText, listHistory.get(i)), 13, settingsUi.text, false), i == 0 ? 0 : 4);
                i++;
            }
            Button button3 = settingsUi.button(settingsText.get("special_contacts_clear", new Object[0]));
            button3.setTag("special_contacts_clear_" + str);
            button3.setContentDescription(settingsText.get("special_contacts_clear", new Object[0]) + ", " + str2);
            button3.setEnabled(!listHistory.isEmpty());
            button3.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SpecialContactsRow$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m256lambda$3$apphushmessengerextensionSpecialContactsRow(str, settingsText, view);
                }
            });
            settingsUi.add(linearLayoutColumn2, button3, 8);
            settingsUi.add(linearLayoutColumn, linearLayoutColumn2, 8);
        }
        settingsUi.add(this.list, linearLayoutColumn, 12);
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-SpecialContactsRow, reason: not valid java name */
    /* synthetic */ void m254lambda$1$apphushmessengerextensionSpecialContactsRow(String str, View view) {
        if (!this.open.remove(str)) {
            this.open.add(str);
        }
        fill((String) view.getTag());
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-SpecialContactsRow, reason: not valid java name */
    /* synthetic */ void m255lambda$2$apphushmessengerextensionSpecialContactsRow(String str, SettingsText settingsText, View view) {
        boolean zStopTracking = SpecialContacts.stopTracking(str);
        this.open.remove(str);
        fill(null);
        this.page.feedback(settingsText.get(zStopTracking ? "special_contacts_untracked" : "special_contacts_failed", new Object[0]), 0);
    }

    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-SpecialContactsRow, reason: not valid java name */
    /* synthetic */ void m256lambda$3$apphushmessengerextensionSpecialContactsRow(String str, SettingsText settingsText, View view) {
        boolean zClearHistory = SpecialContacts.clearHistory(str);
        fill((String) view.getTag());
        this.page.feedback(settingsText.get(zClearHistory ? "special_contacts_cleared" : "special_contacts_failed", new Object[0]), 0);
    }
}
