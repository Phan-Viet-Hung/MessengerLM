package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MTq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4539MTq {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "CANCEL_REASONING";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "GENERATE_IMAGE";
            case 3:
                return "UPGRADE_TO_SUBS";
            case 4:
                return "DOWNLOAD_MEDIA";
            case 5:
                return "COPY_LINK";
            case 6:
                return "REMIX_MEDIA";
            case 7:
                return "USE_TEMPLATE";
            default:
                return "OPEN_FULL_VIEW";
        }
    }
}
