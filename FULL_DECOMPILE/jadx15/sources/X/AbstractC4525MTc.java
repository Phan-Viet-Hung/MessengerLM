package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MTc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4525MTc {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "composer_moments_icon";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "deeplink";
            case 3:
                return "messages_list_edit_action";
            case 4:
                return "messages_list_compose";
            case 5:
                return "thread_banner";
            case 6:
                return "thread_details_row";
            case 7:
                return "thread_details_moments_row";
            case 8:
                return "upcoming_moments_suggestion";
            default:
                return "composer_send_button_long_press";
        }
    }
}
