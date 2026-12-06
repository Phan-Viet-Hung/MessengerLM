package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MTp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4538MTp {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "CONFIRM";
            case TonePalette.NEUTRAL /* 1 */:
                return "CANCEL";
            default:
                return "OTHER";
        }
    }
}
