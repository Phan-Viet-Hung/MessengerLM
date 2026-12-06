package app.hushmessenger.extension;

import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import java.util.List;

/**
 * MessengerLM Studio-native rendering of the existing ChatVault store.
 *
 * Chat Vault used to live only in a separate dialog reached from the chat
 * long-press menu. This class renders it as a first-class Studio section using
 * SettingsUi panels, buttons, toggles and Studio-styled rows.
 */
public final class ChatVaultStudio {
    private ChatVaultStudio() {
    }

    public static void addSection(SettingsActivity activity, LinearLayout parent) {
        if (activity == null || parent == null) {
            return;
        }
        try {
            SettingsUi ui = activity.ui;
            Context context = activity;
            boolean vietnamese = activity.text != null && activity.text.isVietnamese();

            final LinearLayout section = section(ui, parent,
                    vietnamese ? "Kho chat" : "Chat Vault",
                    vietnamese ? "Giữ chat riêng tư trong MessengerLM Studio."
                            : "Keep chats private inside MessengerLM Studio.");

            // Status + unlock/lock, matching Studio toggle/button styling.
            TextView status = ui.text(statusText(vietnamese), 13, ui.muted, false);
            ui.add(section, status, 6);

            LinearLayout actions = ui.row();
            actions.addView(ui.button(vietnamese ? "Mở kho" : "Open vault"), rowParams(ui));
            actions.addView(ui.button(vietnamese ? "Khóa ngay" : "Lock now"), rowParams(ui));
            ui.add(section, actions, 8);

            View open = actions.getChildAt(0);
            View lock = actions.getChildAt(1);
            open.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        ChatVault.open();
                    } catch (Throwable ignored) {
                ErrorLog.record("ChatVaultStudio", ignored);
                    }
                }
            });
            lock.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        ChatVault.lock();
                        status.setText(statusText(vietnamese));
                    } catch (Throwable ignored) {
                ErrorLog.record("ChatVaultStudio", ignored);
                    }
                }
            });

            // Panic hide native toggle.
            LinearLayout panicRow = ui.row();
            TextView panicLabel = ui.text(vietnamese ? "Ẩn khẩn cấp khi úp điện thoại" : "Panic hide on face down",
                    15, ui.text, false);
            panicRow.addView(panicLabel, new LinearLayout.LayoutParams(0, -2, 1.0f));
            final Switch panicSwitch = ui.toggle("hush_vault_panic",
                    vietnamese ? "Ẩn khẩn cấp khi úp điện thoại" : "Panic hide on face down",
                    "", ChatVault.panicEnabled());
            panicRow.addView(panicSwitch);
            panicLabel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    panicSwitch.toggle();
                }
            });
            panicSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    try {
                        ChatVault.setPanic(isChecked);
                    } catch (Throwable ignored) {
                ErrorLog.record("ChatVaultStudio", ignored);
                    }
                }
            });
            ui.add(section, panicRow, 8);

            // Vaulted chats list with native remove buttons.
            LinearLayout listHeader = ui.row();
            listHeader.addView(ui.text(vietnamese ? "Chat trong kho" : "Vaulted chats",
                    15, ui.heading, true), new LinearLayout.LayoutParams(0, -2, 1.0f));
            ui.add(section, listHeader, 10);

            List<String> keys = ChatVault.vaultedKeys();
            if (keys.isEmpty()) {
                ui.add(section, ui.text(vietnamese
                        ? "Chưa có chat. Nhấn giữ một chat → chọn Chuyển vào kho."
                        : "No vaulted chats. Long-press a chat → Move to vault.",
                        13, ui.muted, false), 4);
            } else {
                for (int i = 0; i < keys.size(); i++) {
                    final String key = keys.get(i);
                    String name = ChatVault.vaultName(key);
                    final LinearLayout row = ui.row();
                    row.setBackground(ui.shape(ui.card, 0, ui.CARD_RADIUS));
                    row.setPadding(ui.dp(12), ui.dp(10), ui.dp(10), ui.dp(10));
                    TextView label = ui.text(name, 14, ui.text, false);
                    label.setSingleLine(true);
                    row.addView(label, new LinearLayout.LayoutParams(0, -2, 1.0f));
                    android.widget.Button remove = ui.button(vietnamese ? "Bỏ" : "Remove");
                    remove.setMinWidth(0);
                    remove.setMinimumWidth(0);
                    remove.setPadding(ui.dp(10), ui.dp(6), ui.dp(10), ui.dp(6));
                    row.addView(remove);
                    remove.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            try {
                                ChatVault.removeFromVault(key);
                            } catch (Throwable ignored) {
                ErrorLog.record("ChatVaultStudio", ignored);
                            }
                            section.removeView(row);
                        }
                    });
                    ui.add(section, row, 6);
                }
            }

            // Long-press menu remains available; this section is in addition, not a separate app.
            ui.add(section, ui.notice(vietnamese
                    ? "Nhấn giữ một chat để chuyển vào/ra khỏi kho hoặc bật ẩn khẩn cấp."
                    : "Long-press a chat to move it in/out of the vault or toggle panic hide.", false), 10);
        } catch (Throwable ignored) {
                ErrorLog.record("ChatVaultStudio", ignored);
            // Never break MessengerLM Studio if the vault store cannot be read.
        }
    }

    private static String statusText(boolean vietnamese) {
        try {
            if (ChatVault.isUnlocked()) {
                return vietnamese ? "Đang mở. Chat trong kho hiện lại tạm thời." : "Unlocked for a short while. Vaulted chats are visible temporarily.";
            }
            return vietnamese ? "Đã khóa. Chat trong kho bị ẩn khỏi danh sách, tìm kiếm và thông báo."
                    : "Locked. Vaulted chats are hidden from list, search and notifications.";
        } catch (Throwable ignored) {
                ErrorLog.record("ChatVaultStudio", ignored);
            return vietnamese ? "Không đọc được trạng thái kho." : "Couldn't read vault status.";
        }
    }

    private static LinearLayout.LayoutParams rowParams(SettingsUi ui) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, -2, 1.0f);
        params.leftMargin = ui.dp(4);
        params.rightMargin = ui.dp(4);
        return params;
    }

    private static LinearLayout section(SettingsUi ui, LinearLayout parent, String title, String subtitle) {
        LinearLayout panel = ui.panel();
        panel.setClipChildren(false);
        panel.setClipToPadding(false);
        ui.add(panel, ui.text(title, 17, ui.text, true), 0);
        if (subtitle != null && !subtitle.isEmpty()) {
            ui.add(panel, ui.text(subtitle, 12, ui.muted, false), 3);
        }
        ui.add(parent, panel, 14);
        return panel;
    }
}
