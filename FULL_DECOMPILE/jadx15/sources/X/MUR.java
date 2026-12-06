package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MUR {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "CREATE_CUSTOM";
            case TonePalette.NEUTRAL /* 1 */:
                return "BATCH_CREATE";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "EDIT_SUBSCRIPTION";
            default:
                return "DELETE";
        }
    }
}
