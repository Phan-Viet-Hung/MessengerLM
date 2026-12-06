package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MQd {
    public static int A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return 500;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return 600;
            case 3:
                return 700;
            default:
                return 400;
        }
    }
}
