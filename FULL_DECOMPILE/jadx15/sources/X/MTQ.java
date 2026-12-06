package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MTQ {
    public static final Integer A00(String str) {
        String str2;
        for (Integer num : 0Rv.A00(3)) {
            switch (num.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str2 = "MEMU_FACE_CT_CHANGE";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str2 = "MEMU_DETECTION_RESULT";
                    break;
                default:
                    str2 = "MEMU_EFFECT_READY";
                    break;
            }
            if (str2.equals(Dhg.A0i(str))) {
                return num;
            }
        }
        return null;
    }
}
