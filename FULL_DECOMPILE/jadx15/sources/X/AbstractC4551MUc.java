package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MUc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4551MUc {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "INSTAGRAM_POST";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "THREADS_POST";
            case 3:
                return "THIRD_PARTY";
            case 4:
                return "CATALOG_PRODUCT";
            case 5:
                return "WEARABLES_ACS_JOURNAL";
            case 6:
                return "WEARABLES_ACS_ACTIVITY";
            case 7:
                return "WEARABLES_ACS_RECOMMENDATION";
            case 8:
                return "WEARABLES_ACS_SPACE";
            case 9:
                return "HEALTH_PROVIDER";
            case 10:
                return "WEB_REFERENCE_IMAGE";
            default:
                return "FACEBOOK_POST";
        }
    }
}
