package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MQu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4469MQu {
    public static int A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return 100;
            case 3:
            case 6:
                return 200;
            case 4:
                return 150;
            case 5:
                return 280;
            case 7:
                return 400;
            case 8:
            case 10:
                return 350;
            case 9:
                return 500;
            case 11:
            case 12:
                return 1000;
            default:
                return 0;
        }
    }
}
