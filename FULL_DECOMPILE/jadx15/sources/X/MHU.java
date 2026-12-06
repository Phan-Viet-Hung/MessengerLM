package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public enum MHU implements 07b {
    /* JADX INFO: Fake field, exist only in values array */
    STICKER_SEND("sticker_send"),
    ICEBREAKER_CLICK("icebreaker_click"),
    BEGIN_TYPING("begin_typing"),
    GENERATE_BUTTON_CLICK("generate_button_click"),
    REGENERATE_BUTTON_CLICK("regenerate_button_click"),
    /* JADX INFO: Fake field, exist only in values array */
    TAP_ON_SENT_STICKER("tap_on_sent_sticker"),
    /* JADX INFO: Fake field, exist only in values array */
    GENERATE_A_STICKER_CLICK("generate_a_sticker_click"),
    /* JADX INFO: Fake field, exist only in values array */
    LONG_PRESS_STICKER("long_press_sticker"),
    /* JADX INFO: Fake field, exist only in values array */
    LONG_PRESS_STICKER_MENU_SELECTED("long_press_sticker_menu_selected");

    public final String mValue;

    MHU(String str) {
        this.mValue = str;
    }

    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
