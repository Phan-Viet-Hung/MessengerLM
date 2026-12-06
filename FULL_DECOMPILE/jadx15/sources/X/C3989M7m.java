package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.M7m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3989M7m extends MJ9 {
    public Integer A00;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "IG_FEED";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "IG_REELS";
            case 3:
                return "FB_FEED";
            case 4:
                return "FB_PROFILE";
            case 5:
                return "FB_VDD";
            case 6:
                return "FB_VOWEL_SHARE";
            case 7:
                return "C50";
            case 8:
                return "MSGR_CALLING";
            default:
                return "IG_DIRECT";
        }
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C3989M7m) && this.A00 == ((C3989M7m) obj).A00);
    }

    public int hashCode() {
        Integer num = this.A00;
        return 4HX.A06(num, A00(num));
    }

    public String toString() {
        Integer num = this.A00;
        return 18k.A0x("AiVoiceFeedbackSurface(surface=", num != null ? A00(num) : "null");
    }
}
