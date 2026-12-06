package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MSi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4507MSi {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "OPTIONS";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "KEYBOARD";
            case 3:
                return "DELETE";
            case 4:
                return "CHECK";
            case 5:
                return "SELECTED";
            case 6:
                return "UNSELECTED";
            default:
                return "BACK";
        }
    }
}
